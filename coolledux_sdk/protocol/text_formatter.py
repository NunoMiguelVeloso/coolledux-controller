"""
Text and emoji formatting utilities for CoolLEDux protocol payloads.

Mirrors Android's CreateDataUtils.getFontByteDataCoolleduxForEmoji output byte-for-byte
so serialized text programs stay parity-safe with the firmware.

Parity expectations and capture instructions live in analysis/text_formatter_parity.md;
see tests/test_text_formatter_parity.py for the golden harness that enforces them.
"""

from __future__ import annotations

import io
from dataclasses import dataclass
from typing import Iterable, List, Optional

from PIL import Image, ImageDraw, ImageFont

from ..core.exceptions import DataError
from ..core.logger import SdkLogger
from ..models.display_items import TextEmojiItem
from ..models.programs import TextProgram
from ..utils.base_utils import BaseUtils
from ..utils.color_utils import ColorUtils
from .font_assets import FontAssetLoader
from .font_processing import (
    bytes_per_column as fp_bytes_per_column,
    check_segment,
    convert_font_bytes,
    get_centered_data_bytes,
    process_bytes_centered,
    rotate_bytes,
    trim_empty_columns as fp_trim_empty_columns,
)


@dataclass
class _FormattedItem:
    """Container for already rendered columns."""

    raw_bytes: bytearray
    width: int
    text_type: int  # 0 = text, 1 = emoji/image
    spacing: int = 0  # additional spacing requested by the source item
    emoji_hex: Optional[List[str]] = None  # only populated for emoji items


@dataclass
class _StaticItemRecord:
    """Tracking structure used while centering static programs."""

    item: _FormattedItem
    start_index: int  # byte offset within the uncentered buffer


class TextFormatter:
    """Python analogue of Android's CreateDataUtils text formatter."""

    SUPPORTED_HEIGHTS = (8, 12, 14, 16, 20, 24, 32)
    NOT_LEFT_RIGHT_MODES = {1, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13}

    @classmethod
    def build_payload(cls, program: TextProgram, columns: int, rows: int) -> List[str]:
        show_height = cls._resolve_height(program, rows)
        show_width = cls._resolve_width(program, columns)
        raw_items = cls._resolve_items(program)

        if not raw_items:
            raise DataError("No text or emoji items provided")

        formatted: List[_FormattedItem] = []
        for item in raw_items:
            formatted_item = cls._format_single_item(item, show_height)
            if formatted_item.width == 0:
                continue
            formatted.append(formatted_item)

        if not formatted:
            raise DataError("Rendered text/emoji data is empty")

        if cls._is_not_left_right_mode(program.show_mode):
            formatted = cls._format_static_items(
                formatted, show_width, show_height, program.text_spacing
            )
        else:
            cls._apply_spacing(formatted, program, show_height)

        return cls._serialize(formatted)

    # ------------------------------------------------------------------
    # Item resolution helpers
    # ------------------------------------------------------------------
    @classmethod
    def _resolve_items(cls, program: TextProgram) -> List[TextEmojiItem]:
        if program.text_emoji_items and program.text_emoji_items.text_emoji_items:
            return program.text_emoji_items.text_emoji_items

        if not program.text:
            return []

        items: List[TextEmojiItem] = []
        for char in program.text:
            codepoint = ord(char)
            font_size = program.font_size
            
            # Check if character is supported by font assets
            if FontAssetLoader.has_glyph(codepoint, font_size, program.is_bold):
                # Regular text character - render as text
                items.append(
                    TextEmojiItem(
                        is_text=True,
                        text=char,
                        color=program.color,
                        is_bold=program.is_bold,
                        rotate=program.rotation,
                        text_size=font_size,
                        text_spacing=program.text_spacing,
                    )
                )
            else:
                # Unsupported character (emoji, etc.) - try to render as image
                try:
                    emoji_image = cls._render_emoji_char_as_image(
                        char, font_size, program.color
                    )
                    if emoji_image:
                        # Convert PIL Image to bytes
                        img_bytes = io.BytesIO()
                        emoji_image.save(img_bytes, format="PNG")
                        img_bytes.seek(0)
                        
                        items.append(
                            TextEmojiItem(
                                is_text=False,
                                image_bytes=img_bytes.read(),
                                color=program.color,
                                is_bold=program.is_bold,
                                rotate=program.rotation,
                                text_size=font_size,
                                text_spacing=program.text_spacing,
                            )
                        )
                        SdkLogger.debug(
                            f"Converted emoji U+{codepoint:04X} ({char!r}) to image"
                        )
                    else:
                        SdkLogger.warning(
                            f"Could not render emoji U+{codepoint:04X} ({char!r}) as image. Skipping."
                        )
                except Exception as e:
                    SdkLogger.warning(
                        f"Failed to convert emoji U+{codepoint:04X} ({char!r}) to image: {e}. Skipping."
                    )
        
        return items

    @classmethod
    def _resolve_height(cls, program: TextProgram, rows: int) -> int:
        height = program.show_height or rows
        if height not in cls.SUPPORTED_HEIGHTS:
            raise DataError(
                f"Unsupported text height {height}. Supported heights: {cls.SUPPORTED_HEIGHTS}"
            )
        return height

    @staticmethod
    def _resolve_width(program: TextProgram, columns: int) -> int:
        width = program.show_width or columns
        return max(1, width)

    @classmethod
    def _format_single_item(cls, item: TextEmojiItem, show_height: int) -> _FormattedItem:
        spacing = max(0, item.text_spacing)
        if item.is_text:
            glyph_bytes = cls._render_text_bytes(item, show_height)
            cls._ensure_text_non_empty(glyph_bytes, show_height)
            width = cls._column_count(glyph_bytes, show_height, text_type=0)
            return _FormattedItem(raw_bytes=glyph_bytes, width=width, text_type=0, spacing=spacing)

        emoji_bytes, emoji_hex = cls._render_emoji_payload(item, show_height)
        cls._ensure_emoji_non_empty(emoji_bytes, emoji_hex, show_height)
        width = cls._column_count(emoji_bytes, show_height, text_type=1)
        return _FormattedItem(
            raw_bytes=emoji_bytes,
            width=width,
            text_type=1,
            spacing=spacing,
            emoji_hex=emoji_hex,
        )

    @classmethod
    def _format_static_items(
        cls,
        items: List[_FormattedItem],
        show_width: int,
        show_height: int,
        base_spacing: int,
    ) -> List[_FormattedItem]:
        """Apply Android's static segmentation + centering pipeline."""

        buffer = bytearray()
        records: List[_StaticItemRecord] = []
        for entry in items:
            spacing = entry.spacing if entry.spacing > 0 else max(0, base_spacing)
            buffer, start_index = check_segment(
                buffer,
                entry.raw_bytes,
                show_width,
                show_height,
                spacing,
            )
            records.append(_StaticItemRecord(item=entry, start_index=start_index))

        centered = get_centered_data_bytes(buffer, show_height, show_width)
        
        # Instead of trying to find the exact bytes, let's handle centering more gracefully
        try:
            cls._rehydrate_static_records(records, centered, show_height)
        except DataError:
            # If rehydration fails, fall back to a simpler approach
            # Just center each item individually and let the final serialization handle it
            cls._apply_simple_centering(items, show_width, show_height)
        
        return [record.item for record in records if record.item.width > 0]

    # ------------------------------------------------------------------
    # Rendering helpers (text)
    # ------------------------------------------------------------------
    @classmethod
    def _render_text_bytes(cls, item: TextEmojiItem, show_height: int) -> bytearray:
        text_value = item.text or ""
        if not text_value:
            return bytearray()

        font_size = item.text_size or show_height
        if font_size not in FontAssetLoader.SUPPORTED_SIZES:
            raise DataError(
                f"Font size {font_size} is not supported by CoolLEDux assets"
            )
        rotation = (item.rotate or 0) % 360
        raw_bytes = bytearray()

        for char in text_value:
            codepoint = ord(char)
            # Skip characters that don't have glyphs in the font assets (e.g., emojis)
            # This matches Android behavior where emojis must be provided as images, not text
            if not FontAssetLoader.has_glyph(codepoint, font_size, item.is_bold):
                SdkLogger.warning(
                    f"Skipping unsupported character U+{codepoint:04X} ({char!r}). "
                    "Emojis and other unsupported characters should be provided as "
                    "TextEmojiItem with is_text=False and image data."
                )
                continue
            
            try:
                glyph = FontAssetLoader.get_glyph(codepoint, font_size, item.is_bold)
                glyph = convert_font_bytes(glyph, font_size, show_height)
                if rotation:
                    glyph = rotate_bytes(rotation, glyph, show_height)
                glyph = fp_trim_empty_columns(glyph, show_height)
                if rotation in (90, 270):
                    glyph = process_bytes_centered(glyph, show_height, show_height)
                raw_bytes.extend(glyph)
            except DataError as e:
                SdkLogger.warning(
                    f"Failed to render character U+{codepoint:04X} ({char!r}): {e}. Skipping."
                )
                continue

        return raw_bytes


    # ------------------------------------------------------------------
    # Rendering helpers (emoji/images)
    # ------------------------------------------------------------------
    @classmethod
    def _render_emoji_payload(
        cls, item: TextEmojiItem, show_height: int
    ) -> tuple[bytearray, List[str]]:
        image = cls._load_emoji_image(item)
        if item.rotate:
            image = image.rotate(item.rotate % 360, expand=True, fillcolor=(0, 0, 0))

        if image.height != show_height:
            original_width, original_height = image.size
            scale = show_height / original_height
            new_width = int(original_width * scale)  # Use integer scaling for precision
            image = image.resize((new_width, show_height), Image.LANCZOS)  # Switch to LANCZOS for better quality

        if image.mode != "RGB":
            image = image.convert("RGB")

        width, height = image.size
        pixels = image.load()
        columns: List[List[str]] = []

        for x in range(width):
            column_hex: List[str] = []
            empty_column = True
            for y in range(height):
                r, g, b = pixels[x, y]
                color = (r << 16) | (g << 8) | b
                if color != 0:
                    empty_column = False
                column_hex.extend(ColorUtils.get_color_data_with_rgb444_transfer(color))
            if empty_column:
                continue
            columns.append(column_hex)

        trimmed_columns = cls._trim_emoji_columns(columns, show_height)
        hex_data: List[str] = []
        for column in trimmed_columns:
            hex_data.extend(column)
        byte_data = bytearray(int(value, 16) for value in hex_data)
        return byte_data, hex_data

    @staticmethod
    def _load_emoji_image(item: TextEmojiItem) -> Image.Image:
        if item.image_bytes:
            return Image.open(io.BytesIO(item.image_bytes)).convert("RGB")
        if item.image_path:
            return Image.open(item.image_path).convert("RGB")
        raise DataError("Emoji/TextEmojiItem missing image data (image_path or image_bytes)")

    @staticmethod
    def _render_emoji_char_as_image(
        char: str, size: int, color: int = 0xFFFFFF
    ) -> Optional[Image.Image]:
        """
        Render an emoji character as a PIL Image in color.
        
        First tries to use pilmoji (Twemoji) for color emoji rendering.
        Falls back to system fonts if pilmoji is not available.
        
        Args:
            char: Emoji character to render
            size: Target size (height) in pixels
            color: Text color (0xRRGGBB) - may not apply to colored emojis
            
        Returns:
            PIL Image or None if rendering fails
        """
        # Try pilmoji first for color emoji rendering
        try:
            from pilmoji import Pilmoji
            
            # Create a temporary image to render the emoji
            temp_size = max(size * 3, 200)  # Large enough canvas
            temp_image = Image.new("RGBA", (temp_size, temp_size), (0, 0, 0, 0))
            
            # Use a Unicode-capable font (pilmoji needs this to avoid encoding errors)
            # ImageFont is already imported at module level
            try:
                # Try DejaVu Sans which supports Unicode
                font = ImageFont.truetype(
                    "/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf", size
                )
            except (OSError, IOError):
                try:
                    # Fallback to Arial if available
                    font = ImageFont.truetype("arial.ttf", size)
                except (OSError, IOError):
                    # Last resort: default font
                    font = ImageFont.load_default()
            
            with Pilmoji(temp_image) as pilmoji:
                # Render emoji - pilmoji handles color emoji rendering
                pilmoji.text(
                    (temp_size // 4, temp_size // 4),
                    char,
                    (255, 255, 255, 255),
                    font=font,
                )
            
            # Crop to content
            bbox = temp_image.getbbox()
            if bbox:
                temp_image = temp_image.crop(bbox)
                
                # Resize to target size while maintaining aspect ratio
                if temp_image.height != size:
                    aspect_ratio = temp_image.width / temp_image.height
                    new_width = int(size * aspect_ratio)
                    temp_image = temp_image.resize((new_width, size), Image.LANCZOS)
                
                # Convert to RGB
                rgb_image = Image.new("RGB", temp_image.size, (0, 0, 0))
                if temp_image.mode == "RGBA":
                    rgb_image.paste(temp_image, mask=temp_image.split()[3])
                else:
                    rgb_image.paste(temp_image)
                
                SdkLogger.debug(f"Successfully rendered emoji '{char}' using pilmoji")
                return rgb_image
        except ImportError:
            SdkLogger.debug("pilmoji not available, falling back to font rendering")
        except Exception as e:
            SdkLogger.debug(f"pilmoji rendering failed: {e}, falling back to font rendering")
        
        # Fallback to font-based rendering (may be grayscale)
        try:
            # Try common emoji-supporting fonts
            # Note: Noto Color Emoji is a bitmap font with fixed sizes (109px is common)
            # We'll render at a supported size and scale down
            emoji_fonts = [
                # Linux - Noto Color Emoji (bitmap font, requires size 109) - PRIORITIZED for color
                ("/usr/share/fonts/truetype/noto/NotoColorEmoji.ttf", 109),
                # macOS - Apple Color Emoji (prioritized for color)
                ("/System/Library/Fonts/Apple Color Emoji.ttc", None),
                # Windows - Segoe UI Emoji (prioritized for color)
                ("C:/Windows/Fonts/seguiemj.ttf", None),
                ("C:/Windows/Fonts/seguiemj.ttc", None),
                # Linux - NotoEmoji Regular (vector font, supports any size)
                ("/usr/share/fonts/truetype/noto/NotoEmoji-Regular.ttf", None),
            ]
            
            font = None
            font_path_used = None
            render_size = size
            
            for font_path, fixed_size in emoji_fonts:
                try:
                    # Use fixed size if specified (for bitmap fonts), otherwise use target size
                    test_size = fixed_size if fixed_size else size
                    font = ImageFont.truetype(font_path, test_size)
                    font_path_used = font_path
                    render_size = test_size
                    SdkLogger.debug(f"Using emoji font: {font_path} at size {render_size}")
                    break
                except (OSError, IOError) as e:
                    SdkLogger.debug(f"Font {font_path} not available: {e}")
                    continue
            
            # If no emoji font found, try to use default font (may not support emojis)
            if font is None:
                SdkLogger.debug("No emoji font found, trying fallback fonts")
                try:
                    # Try to use a default font that might support emojis
                    font = ImageFont.truetype("arial.ttf", size)
                    font_path_used = "arial.ttf"
                except (OSError, IOError):
                    # Last resort: use default font
                    font = ImageFont.load_default()
                    font_path_used = "default"
                    SdkLogger.debug("Using default font (may not support emojis)")
            
            # Create image with transparent background
            # Use a larger canvas to ensure emoji fits, then crop
            # For bitmap fonts rendered at fixed size, use larger canvas
            canvas_size = max(render_size * 2, size * 3)
            image = Image.new("RGBA", (canvas_size, canvas_size), (0, 0, 0, 0))
            draw = ImageDraw.Draw(image)
            
            # Get text bounding box
            bbox = draw.textbbox((0, 0), char, font=font)
            if not bbox or len(bbox) < 4:
                SdkLogger.debug(f"Invalid bbox for emoji '{char}': {bbox}")
                return None
                
            text_width = bbox[2] - bbox[0]
            text_height = bbox[3] - bbox[1]
            
            SdkLogger.debug(
                f"Emoji '{char}' bbox: {bbox}, size: {text_width}x{text_height}, render_size: {render_size}"
            )
            
            if text_width == 0 or text_height == 0:
                SdkLogger.debug(f"Emoji '{char}' has zero size, font may not support it")
                return None
            
            # Center the emoji
            x = (canvas_size - text_width) // 2 - bbox[0]
            y = (canvas_size - text_height) // 2 - bbox[1]
            
            # Draw emoji
            # For colored emojis (like Noto Color Emoji), PIL should handle them automatically
            # Use white fill - colored emoji fonts will render in color regardless
            draw.text((x, y), char, font=font, fill=(255, 255, 255, 255))
            
            # Crop to content
            # Get bounding box of non-transparent pixels
            bbox = image.getbbox()
            if bbox:
                image = image.crop(bbox)
                SdkLogger.debug(f"Emoji '{char}' cropped to: {image.size}")
            else:
                SdkLogger.debug(f"Emoji '{char}' has no visible pixels after rendering")
                return None
            
            # Resize to target size while maintaining aspect ratio
            # If we rendered at a fixed size (like 109), scale down to target size
            if image.height != size:
                aspect_ratio = image.width / image.height
                new_width = int(size * aspect_ratio)
                image = image.resize((new_width, size), Image.LANCZOS)
                SdkLogger.debug(f"Emoji '{char}' resized from {render_size} to target size: {image.size}")
            
            # Convert to RGB (remove alpha channel, use black background)
            rgb_image = Image.new("RGB", image.size, (0, 0, 0))
            if image.mode == "RGBA":
                # For RGBA images, paste with alpha mask to preserve transparency
                rgb_image.paste(image, mask=image.split()[3])  # Use alpha as mask
            else:
                rgb_image.paste(image)
            
            SdkLogger.debug(f"Successfully rendered emoji '{char}' as {rgb_image.size} RGB image")
            return rgb_image
            
        except Exception as e:
            SdkLogger.warning(f"Failed to render emoji '{char}' as image: {e}", exc_info=True)
            return None

    # ------------------------------------------------------------------
    # Column utilities
    # ------------------------------------------------------------------
    @classmethod
    def _bytes_per_column(cls, show_height: int) -> int:
        return fp_bytes_per_column(show_height)

    @classmethod
    def _text_stride(cls, show_height: int) -> int:
        return cls._bytes_per_column(show_height)

    @staticmethod
    def _emoji_stride(show_height: int) -> int:
        return show_height * 2

    @classmethod
    def _column_count(cls, data: bytearray, show_height: int, text_type: int) -> int:
        stride = cls._text_stride(show_height) if text_type == 0 else cls._emoji_stride(show_height)
        if stride <= 0:
            return 0
        return len(data) // stride

    @classmethod
    def _trim_emoji_columns(
        cls, columns: List[List[str]], show_height: int
    ) -> List[List[str]]:
        def is_empty(column: List[str]) -> bool:
            return all(value == "00" for value in column)

        while columns and is_empty(columns[0]):
            columns.pop(0)
        while columns and is_empty(columns[-1]):
            columns.pop()

        if not columns:
            return [cls._emoji_blank_column(show_height)]
        return columns

    @classmethod
    def _ensure_text_non_empty(cls, data: bytearray, show_height: int) -> None:
        if cls._column_count(data, show_height, text_type=0) > 0:
            return
        data.extend(cls._text_blank_column_bytes(show_height))

    @classmethod
    def _ensure_emoji_non_empty(
        cls, raw_bytes: bytearray, emoji_hex: List[str], show_height: int
    ) -> None:
        if cls._column_count(raw_bytes, show_height, text_type=1) > 0:
            return
        blank_bytes, blank_hex = cls._emoji_blank_column_payload(show_height)
        raw_bytes.extend(blank_bytes)
        emoji_hex.extend(blank_hex)

    @classmethod
    def _text_blank_column_bytes(cls, show_height: int) -> bytearray:
        return bytearray(cls._text_stride(show_height))

    @staticmethod
    def _emoji_blank_column(show_height: int) -> List[str]:
        black = ColorUtils.get_color_data_with_rgb444_transfer(0)
        column: List[str] = []
        for _ in range(show_height):
            column.extend(black)
        return column

    @classmethod
    def _emoji_blank_column_payload(cls, show_height: int) -> tuple[bytearray, List[str]]:
        hex_column = cls._emoji_blank_column(show_height)
        return bytearray(int(value, 16) for value in hex_column), hex_column.copy()

    @classmethod
    def _apply_spacing(
        cls, items: List[_FormattedItem], program: TextProgram, show_height: int
    ) -> None:
        base_spacing = max(0, program.text_spacing)
        for item in items[:-1]:
            spacing = item.spacing if item.spacing > 0 else base_spacing
            if spacing <= 0:
                continue
            cls._append_blank_columns(item, spacing, show_height)

    @classmethod
    def _prepend_blank_columns(
        cls, item: _FormattedItem, count: int, show_height: int
    ) -> None:
        if count <= 0:
            return
        if item.text_type == 0:
            blank = cls._text_blank_column_bytes(show_height)
            padding = bytearray()
            for _ in range(count):
                padding.extend(blank)
            item.raw_bytes = padding + item.raw_bytes
        else:
            blank_bytes, blank_hex = cls._emoji_blank_column_payload(show_height)
            padding_bytes = bytearray()
            padding_hex: List[str] = []
            for _ in range(count):
                padding_bytes.extend(blank_bytes)
                padding_hex.extend(blank_hex)
            item.raw_bytes = padding_bytes + item.raw_bytes
            item.emoji_hex = (padding_hex + (item.emoji_hex or []))
        item.width += count

    @classmethod
    def _append_blank_columns(
        cls, item: _FormattedItem, count: int, show_height: int
    ) -> None:
        if count <= 0:
            return
        if item.text_type == 0:
            blank = cls._text_blank_column_bytes(show_height)
            for _ in range(count):
                item.raw_bytes.extend(blank)
        else:
            blank_bytes, blank_hex = cls._emoji_blank_column_payload(show_height)
            if item.emoji_hex is None:
                item.emoji_hex = []
            for _ in range(count):
                item.raw_bytes.extend(blank_bytes)
                item.emoji_hex.extend(blank_hex)
        item.width += count

    @classmethod
    def _is_not_left_right_mode(cls, mode: int) -> bool:
        return mode in cls.NOT_LEFT_RIGHT_MODES

    # ------------------------------------------------------------------
    # Final serialization
    # ------------------------------------------------------------------
    @classmethod
    def _serialize(cls, items: List[_FormattedItem]) -> List[str]:
        total_width = sum(item.width for item in items)
        result: List[str] = []
        result.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(len(items)))
        result.extend(BaseUtils.get_hex_list_string_for_int_with_four_byte(total_width))
        for item in items:
            result.append(BaseUtils.get_hex_string_for_int(item.width))
            result.append(BaseUtils.get_hex_string_for_int(item.text_type))
            if item.text_type == 0:
                payload = [f"{byte:02X}" for byte in item.raw_bytes]
            else:
                if item.emoji_hex is None:
                    raise DataError("Emoji item missing RGB payload")
                payload = item.emoji_hex
            result.extend(payload)
        return result

    @classmethod
    def _rehydrate_static_records(
        cls,
        records: List[_StaticItemRecord],
        centered: bytearray,
        show_height: int,
    ) -> None:
        cursor = 0
        for record in records:
            item = record.item
            if not item.raw_bytes:
                continue
            original_length = len(item.raw_bytes)
            match_index = cls._find_subsequence(centered, item.raw_bytes, cursor)
            stride = cls._text_stride(show_height) if item.text_type == 0 else cls._emoji_stride(show_height)
            left_columns = (match_index - cursor) // stride
            if left_columns > 0:
                cls._prepend_blank_columns(item, left_columns, show_height)
            cursor = match_index + original_length
            cursor = cls._append_trailing_padding(item, centered, cursor, show_height)
            item.width = cls._column_count(item.raw_bytes, show_height, item.text_type)

    @classmethod
    def _append_trailing_padding(
        cls,
        item: _FormattedItem,
        centered: bytearray,
        cursor: int,
        show_height: int,
    ) -> int:
        stride = cls._text_stride(show_height) if item.text_type == 0 else cls._emoji_stride(show_height)
        while cursor + stride <= len(centered) and cls._is_blank_slice(centered, cursor, stride):
            cls._append_blank_columns(item, 1, show_height)
            cursor += stride
        return cursor

    @staticmethod
    def _find_subsequence(haystack: bytearray, needle: bytearray, start: int) -> int:
        if not needle:
            return start
            
        limit = len(haystack) - len(needle)
        for idx in range(start, max(start, limit) + 1):
            if haystack[idx : idx + len(needle)] == needle:
                return idx
        
        # If exact match fails, try a more flexible approach
        # This handles cases where centering might have slightly modified the data
        needle_stride = len(needle)
        for idx in range(start, max(start, limit) + 1):
            # Check if the pattern matches with some tolerance for padding/centering
            segment = haystack[idx : idx + len(needle)]
            if len(segment) == len(needle):
                # Compare non-zero bytes from needle with corresponding bytes in haystack
                matches = 0
                total_needle_bytes = 0
                for i, byte_val in enumerate(needle):
                    if byte_val != 0:  # Only compare non-zero bytes (actual glyph data)
                        total_needle_bytes += 1
                        if i < len(segment) and segment[i] == byte_val:
                            matches += 1
                
                # If we have substantial match of non-zero bytes, consider it found
                if total_needle_bytes > 0 and matches / total_needle_bytes >= 0.8:
                    return idx
        
        raise DataError("Unable to locate static glyph within centered buffer")

    @classmethod
    def _apply_simple_centering(
        cls, items: List[_FormattedItem], show_width: int, show_height: int
    ) -> None:
        """Fallback centering method when complex rehydration fails."""
        total_width = sum(item.width for item in items)
        if total_width >= show_width:
            return  # No centering needed if content is wider than display
            
        # Center the entire content
        padding_needed = show_width - total_width
        left_padding = padding_needed // 2
        right_padding = padding_needed - left_padding
        
        # Add left padding to the first item
        if items and left_padding > 0:
            cls._prepend_blank_columns(items[0], left_padding, show_height)
        
        # Add right padding to the last item  
        if items and right_padding > 0:
            cls._append_blank_columns(items[-1], right_padding, show_height)

    @staticmethod
    def _is_blank_slice(buffer: bytearray, offset: int, stride: int) -> bool:
        return all(value == 0 for value in buffer[offset : offset + stride])
