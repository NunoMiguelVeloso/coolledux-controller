"""
Data creation utilities for CoolLEDux protocol.

Equivalent to CreateDataUtils.java - Creates protocol data for images, text, and animations.
"""

from typing import List, Optional, Tuple
from dataclasses import dataclass
from PIL import Image, ImageDraw, ImageFont
from ..models.display_items import DrawItem
from ..utils.base_utils import BaseUtils
from ..utils.color_utils import ColorUtils
from ..core.logger import SdkLogger
from ..core.exceptions import DataError, ImageProcessingError
from .constants import ProtocolConstants
from .image_utils import ImageUtils, LZSSCompressor
from .text_formatter import TextFormatter


@dataclass
class DataResult:
    """Result of data creation."""

    data: List[str]  # Hex string data
    size: int  # Data size in bytes
    compressed: bool = False  # Whether data is compressed
    compression_type: int = ProtocolConstants.COMPRESSION_NONE


class DataCreator:
    """Utilities for creating protocol data."""

    @staticmethod
    def create_graffiti_program_content_data(
        program, columns: int, rows: int
    ) -> List[str]:
        """
        Create complete graffiti program content data matching Android structure.
        
        Equivalent to Android's getDataWithGraffitiCombineProgram().
        
        Structure:
        [Length(4)][0x02][7×0x00][layerType][startColumn(2)][startRow(2)]
        [showWidth(2)][showHeight(2)][mode][speed][stayTime][dataLength(4)][data...]
        
        Args:
            program: GraffitiProgram instance
            columns: Display width
            rows: Display height
            
        Returns:
            Complete graffiti program content data as List[str] (hex strings)
        """
        from ..models.programs import GraffitiProgram
        
        if not isinstance(program, GraffitiProgram):
            raise DataError("Invalid GraffitiProgram instance")
            
        if not program.draw_items:
            raise DataError("No draw items provided")
        
        try:
            temp_result: List[str] = []
            temp_result.append("02")  # Content type: graffiti/image
            temp_result.extend(["00"] * 7)  # 7 reserved bytes
            
            def clamp_byte(value: int) -> int:
                return max(0, min(0xFF, int(value)))
            
            def clamp_short(value: int) -> int:
                return max(0, min(0xFFFF, int(value)))
            
            # Default values based on Android implementation
            layer_type = clamp_byte(getattr(program, "layer_type", 1))
            start_column = clamp_short(getattr(program, "start_column", 0))
            start_row = clamp_short(getattr(program, "start_row", 0))
            show_width = clamp_short(getattr(program, "show_width", None) or columns)
            show_height = clamp_short(getattr(program, "show_height", None) or rows)
            mode = clamp_byte(getattr(program, "show_mode", 1))
            speed = clamp_byte(getattr(program, "speed", 1))
            stay_time = clamp_byte(getattr(program, "stay_time", 0))
            
            temp_result.append(BaseUtils.get_hex_string_for_int(layer_type))
            temp_result.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(start_column))
            temp_result.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(start_row))
            temp_result.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(show_width))
            temp_result.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(show_height))
            temp_result.append(BaseUtils.get_hex_string_for_int(mode))
            temp_result.append(BaseUtils.get_hex_string_for_int(speed))
            temp_result.append(BaseUtils.get_hex_string_for_int(stay_time))
            
            # Get raw graffiti data
            # Note: create_graffiti_data returns DataResult, we need the data list
            graffiti_result = DataCreator.create_graffiti_data(
                program.draw_items, show_width, show_height
            )
            graffiti_data = graffiti_result.data
            
            # Add data length and data
            temp_result.extend(BaseUtils.get_hex_list_string_for_int_with_four_byte(len(graffiti_data)))
            temp_result.extend(graffiti_data)
            
            # Build final result with total length prefix
            # Length = 4 (length field itself) + temp_result.size()
            length = 4 + len(temp_result)
            result: List[str] = []
            result.extend(BaseUtils.get_hex_list_string_for_int_with_four_byte(length))
            result.extend(temp_result)
            
            return result
            
        except Exception as e:
            SdkLogger.error(f"Failed to create graffiti program content data: {e}")
            raise DataError(f"Failed to create graffiti program content data: {e}") from e
    @staticmethod
    def create_animation_program_content_data(
        program, columns: int, rows: int
    ) -> List[str]:
        """
        Create complete animation program content data matching Android structure.
        
        Equivalent to Android's getDataWithAnimationCombineProgram().
        
        Structure:
        [Length(4)][0x03][0x01][6×0x00][layerType][startColumn(2)][startRow(2)]
        [showWidth(2)][showHeight(2)][0x00][frameCount(2)][delays(2*frameCount)][data...]
        
        Args:
            program: AnimationProgram instance
            columns: Display width
            rows: Display height
            
        Returns:
            Complete animation program content data as List[str] (hex strings)
        """
        from ..models.programs import AnimationProgram
        
        if not isinstance(program, AnimationProgram):
            raise DataError("Invalid AnimationProgram instance")
            
        if not program.frames:
            raise DataError("No animation frames provided")
        
        try:
            temp_result: List[str] = []
            temp_result.append("03")  # Content type: animation
            temp_result.append("01")  # Unknown flag (maybe loop/mode?)
            temp_result.extend(["00"] * 6)  # 6 reserved bytes
            
            def clamp_byte(value: int) -> int:
                return max(0, min(0xFF, int(value)))
            
            def clamp_short(value: int) -> int:
                return max(0, min(0xFFFF, int(value)))
            
            # Default values based on Android implementation
            layer_type = clamp_byte(getattr(program, "layer_type", 1))
            start_column = clamp_short(getattr(program, "start_column", 0))
            start_row = clamp_short(getattr(program, "start_row", 0))
            show_width = clamp_short(getattr(program, "show_width", None) or columns)
            show_height = clamp_short(getattr(program, "show_height", None) or rows)
            
            # Animation specific fields
            frame_duration = getattr(program, "frame_duration", 100) # ms
            
            temp_result.append(BaseUtils.get_hex_string_for_int(layer_type))
            temp_result.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(start_column))
            temp_result.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(start_row))
            temp_result.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(show_width))
            temp_result.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(show_height))
            temp_result.append("00") # Reserved?
            
            # Get raw animation data
            animation_result = DataCreator.create_animation_data(
                program.frames, show_width, show_height
            )
            animation_data = animation_result.data
            
            # Frame count
            frame_count = len(program.frames)
            temp_result.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(frame_count))
            
            # Delays (2 bytes per frame)
            # Android supports individual delays, but we'll use uniform frame_duration for now
            for _ in range(frame_count):
                temp_result.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(frame_duration))
            
            # Append animation data
            temp_result.extend(animation_data)
            
            # Build final result with total length prefix
            # Length = 4 (length field itself) + temp_result.size()
            length = 4 + len(temp_result)
            result: List[str] = []
            result.extend(BaseUtils.get_hex_list_string_for_int_with_four_byte(length))
            result.extend(temp_result)
            
            return result
            
        except Exception as e:
            SdkLogger.error(f"Failed to create animation program content data: {e}")
            raise DataError(f"Failed to create animation program content data: {e}") from e
    @staticmethod
    def create_graffiti_data(
        draw_items: List[DrawItem], columns: int, rows: int
    ) -> DataResult:
        """
        Create graffiti (static image) data.

        Equivalent to Java's SendDataUtils.getDrawListDataFColor(List<DrawItem>, int, int)
        which is called by SendDataUtils.getGraffitiData().

        Java implementation:
        for (int i = 0; i < column; ++i) {
            for (int j = 0; j < row; ++j) {
                int index = j * column + i;
                BaseUtils.DrawItem drawItem = drawItems.get(index);
                result.addAll(ColorUtils.getColorDataWithColorWithRGB444Transfer(drawItem.color));
            }
        }

        Args:
            draw_items: List of draw items (must be in row-major order: index = y*columns+x)
            columns: Display width
            rows: Display height

        Returns:
            DataResult with encoded image data
        """
        if not draw_items:
            raise DataError("No draw items provided")

        if columns <= 0 or rows <= 0:
            raise DataError("Invalid display dimensions")

        try:
            # Match Java implementation exactly: iterate column-major order
            # Java: for (int i = 0; i < column; ++i) {
            #   for (int j = 0; j < row; ++j) {
            #       int index = j * column + i;
            hex_data = []
            
            for i in range(columns):
                for j in range(rows):
                    index = j * columns + i
                    if index < len(draw_items):
                        draw_item = draw_items[index]
                        # Use color directly from drawItem (Java uses drawItem.color)
                        color = draw_item.color
                        hex_data.extend(ColorUtils.get_color_data_with_rgb444_transfer(color))

            return DataResult(data=hex_data, size=len(hex_data))

        except Exception as e:
            SdkLogger.error(f"Failed to create graffiti data: {e}")
            raise DataError(f"Failed to create graffiti data: {e}") from e

    @staticmethod
    def create_animation_data(
        frames: List[List[DrawItem]], columns: int, rows: int
    ) -> DataResult:
        """
        Create animation data from frames.

        Equivalent to Java's SendDataUtils.getAnimationDataColor(List<List<DrawItem>>, int, int)
        which is called by SendDataUtils.getAnimationData().

        Java implementation:
        for (List<BaseUtils.DrawItem> listDrawItem : listDrawItems) {
            for (int i = 0; i < column; ++i) {
                for (int j = 0; j < row; ++j) {
                    int index = j * column + i;
                    BaseUtils.DrawItem drawItem = listDrawItem.get(index);
                    result.addAll(ColorUtils.getColorDataWithColorWithRGB444Transfer(drawItem.color));
                }
            }
        }

        Args:
            frames: List of frame draw items (each frame is a List[DrawItem])
            columns: Display width
            rows: Display height

        Returns:
            DataResult with encoded animation data
        """
        if not frames:
            raise DataError("No animation frames provided")

        if len(frames) > ProtocolConstants.MAX_ANIMATION_FRAMES:
            raise DataError(
                f"Too many frames: {len(frames)} > {ProtocolConstants.MAX_ANIMATION_FRAMES}"
            )

        try:
            hex_data = []

            # Process each frame directly (no frame count prefix in getAnimationDataColor)
            # Frame count is added by getDataWithAnimationCombineProgram
            for frame_items in frames:
                # Match Java: iterate column-major order for each frame
                for i in range(columns):
                    for j in range(rows):
                        index = j * columns + i
                        if index < len(frame_items):
                            draw_item = frame_items[index]
                            color = draw_item.color
                            hex_data.extend(ColorUtils.get_color_data_with_rgb444_transfer(color))

            return DataResult(data=hex_data, size=len(hex_data))

        except Exception as e:
            SdkLogger.error(f"Failed to create animation data: {e}")
            raise DataError(f"Failed to create animation data: {e}") from e

    @staticmethod
    def create_text_data(
        text: str, font_size: int = 16, bold: bool = False, color: int = 0xFFFFFF
    ) -> bytes:
        """
        Create text bitmap data.

        Equivalent to Java's createTextData(String, int, boolean)

        Args:
            text: Text to render
            font_size: Font size
            bold: Whether to use bold font
            color: Text color (0xRRGGBB)

        Returns:
            Bitmap data as bytes
        """
        if not text:
            raise DataError("Empty text")

        if not 8 <= font_size <= 64:
            raise DataError(f"Invalid font size: {font_size}")

        try:
            # Create image for text
            # Estimate size based on text length and font size
            width = len(text) * font_size
            height = font_size + 4

            image = Image.new("RGB", (width, height), color=(0, 0, 0))
            draw = ImageDraw.Draw(image)

            # Try to load a font, fall back to default if not available
            try:
                font = ImageFont.truetype(
                    "/usr/share/fonts/truetype/dejavu/DejaVuSans-Bold.ttf"
                    if bold
                    else "/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf",
                    font_size,
                )
            except (OSError, IOError):
                font = ImageFont.load_default()

            # Draw text
            r = (color >> 16) & 0xFF
            g = (color >> 8) & 0xFF
            b = color & 0xFF
            draw.text((2, 2), text, font=font, fill=(r, g, b))

            # Convert to bytes
            return image.tobytes()

        except Exception as e:
            SdkLogger.error(f"Failed to create text data: {e}")
            raise DataError(f"Failed to create text data: {e}") from e

    @staticmethod
    def create_text_program_content_data(
        text_program, columns: int, rows: int
    ) -> List[str]:
        """
        Create complete text program content data matching Android structure.
        
        Equivalent to Android's getDataWithTextContentProgramContent().
        
        Structure:
        [Length(4)][0x01][7×0x00][layerType][startColumn(2)][startRow(2)]
        [showWidth(2)][showHeight(2)][mode][speed][stayTime][moveSpace(2)]
        [textData...]
        
        IMPORTANT: Returns List[str] (hex strings) to match Android behavior.
        The length is calculated as the number of hex strings, not bytes.
        
        Args:
            text_program: TextProgram instance
            columns: Display width
            rows: Display height
            
        Returns:
            Complete text program content data as List[str] (hex strings)
        """
        from ..models.programs import TextProgram
        
        if not isinstance(text_program, TextProgram):
            raise DataError("Invalid TextProgram instance")
        
        has_text = bool(getattr(text_program, "text", ""))
        has_items = (
            text_program.text_emoji_items is not None
            and bool(text_program.text_emoji_items.text_emoji_items)
        )
        if not (has_text or has_items):
            raise DataError("TextProgram must contain text or text_emoji_items")
        
        try:
            temp_result: List[str] = []
            temp_result.append("01")  # Content type: text
            temp_result.extend(["00"] * 7)  # 7 reserved bytes
            
            def clamp_byte(value: int) -> int:
                return max(0, min(0xFF, int(value)))
            
            def clamp_short(value: int) -> int:
                return max(0, min(0xFFFF, int(value)))
            
            layer_type = clamp_byte(getattr(text_program, "layer_type", 1))
            start_column = clamp_short(getattr(text_program, "start_column", 0))
            start_row = clamp_short(getattr(text_program, "start_row", 0))
            show_width = clamp_short(getattr(text_program, "show_width", None) or columns)
            show_height = clamp_short(getattr(text_program, "show_height", None) or rows)
            mode = clamp_byte(getattr(text_program, "show_mode", 1))
            speed = clamp_byte(getattr(text_program, "speed", 1))
            stay_time = clamp_byte(getattr(text_program, "stay_time", 3))
            move_space = clamp_short(getattr(text_program, "move_space", 0))
            
            temp_result.append(BaseUtils.get_hex_string_for_int(layer_type))
            temp_result.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(start_column))
            temp_result.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(start_row))
            temp_result.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(show_width))
            temp_result.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(show_height))
            temp_result.append(BaseUtils.get_hex_string_for_int(mode))
            temp_result.append(BaseUtils.get_hex_string_for_int(speed))
            temp_result.append(BaseUtils.get_hex_string_for_int(stay_time))
            temp_result.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(move_space))
            
            # Get text data as hex strings (already in correct format)
            text_data_hex = TextFormatter.build_payload(text_program, show_width, show_height)
            temp_result.extend(text_data_hex)
            
            # Build final result with length prefix
            # Length = 4 (length field itself) + temp_result.size()
            # Android: result.addAll(SendDataUtils.getHexListStringForIntWithFourByte(4 + tempResult.size()));
            # where size() is the number of elements in the list (hex strings)
            length = 4 + len(temp_result)
            result: List[str] = []
            result.extend(BaseUtils.get_hex_list_string_for_int_with_four_byte(length))
            result.extend(temp_result)
            
            return result
            
        except Exception as e:
            SdkLogger.error(f"Failed to create text program content data: {e}")
            raise DataError(f"Failed to create text program content data: {e}") from e

    @staticmethod
    def create_text_data_compressed(
        text: str, font_size: int = 16, bold: bool = False, color: int = 0xFFFFFF
    ) -> bytes:
        """
        Create text bitmap data with LZSS compression.
        
        Equivalent to Android's LzssCompress.getLzssCompressData().
        
        Args:
            text: Text to render
            font_size: Font size (8-64)
            bold: Whether to use bold font
            color: Text color (0xRRGGBB)
            
        Returns:
            LZSS-compressed bitmap data as bytes
        """
        # 1. Generate raw bitmap data
        bitmap_data = DataCreator.create_text_data(text, font_size, bold, color)
        
        # 2. Apply LZSS compression using the correct implementation
        # Use LZSSCompressor which matches Java's LzssCompress.lazssCompress()
        compressed_data, was_compressed = LZSSCompressor.compress(bitmap_data)
        
        return compressed_data

    @staticmethod
    def build_program_payload(content_data: List[str], content_count: int = 1) -> List[str]:
        """
        Wrap content data with the CoolLEDux program header.

        Mirrors SendDataUtils.getDataWithProgram by prepending eight reserved 0x00 bytes,
        the content count, and a separator byte before the actual payload.
        
        Equivalent to Android's getDataWithProgram():
        - result.addAll(reservedDataOne);  // 8×0x00
        - result.addAll(SendDataUtils.getHexListStringForWithOneByte(program.getContentNumber()));
        - result.add("00");
        - result.addAll(SendDataUtils.getDataForProgram(program));
        
        Args:
            content_data: Content data as List[str] (hex strings)
            content_count: Number of content items (default: 1)
            
        Returns:
            Complete program payload as List[str] (hex strings)
        """
        from ..core.logger import SdkLogger
        
        if content_count < 0 or content_count > 0xFF:
            raise DataError("content_count must fit in a single byte")

        result: List[str] = []
        result.extend(["00"] * 8)  # 8 reserved bytes
        result.extend(BaseUtils.get_hex_list_string_for_int_with_one_byte(content_count))
        result.append("00")  # Separator
        result.extend(content_data)
        
        SdkLogger.debug(f"build_program_payload: content_count={content_count}, content_data_len={len(content_data)}, result_len={len(result)}")
        SdkLogger.debug(f"build_program_payload result (first 30): {' '.join(result[:30])}")
        
        return result





    @staticmethod
    def rotate(degree: int, input_data: bytes, width: int = 0, height: int = 0) -> bytes:
        """
        Rotate image data.

        Equivalent to Java's rotate(int, byte[])

        Args:
            degree: Rotation angle (0, 90, 180, 270)
            input_data: Input image data
            width: Image width (required for rotation)
            height: Image height (required for rotation)

        Returns:
            Rotated image data
        """
        if degree % 90 != 0:
            raise DataError(f"Rotation must be multiple of 90 degrees: {degree}")

        # Normalize degree
        degree = degree % 360

        if degree == 0:
            return input_data

        try:
            if width <= 0 or height <= 0:
                SdkLogger.warning("Image dimensions required for rotation, returning original data")
                return input_data

            # Convert bytes to image
            image = ImageUtils.unpack_bytes_to_image(input_data, width, height)
            
            # Rotate image
            rotated = ImageUtils.rotate_image_data(image, degree)
            
            # Convert back to bytes
            rotated_data = ImageUtils.pack_image_to_bytes(rotated)
            
            SdkLogger.debug(f"Rotated data by {degree} degrees")
            return rotated_data

        except Exception as e:
            SdkLogger.error(f"Failed to rotate data: {e}")
            raise DataError(f"Failed to rotate data: {e}") from e

    @staticmethod
    def mirror(input_data: bytes, width: int = 0, height: int = 0, horizontal: bool = True, vertical: bool = False) -> bytes:
        """
        Mirror image data.

        Equivalent to Java's mirror(byte[])

        Args:
            input_data: Input image data
            width: Image width
            height: Image height
            horizontal: Mirror horizontally
            vertical: Mirror vertically

        Returns:
            Mirrored image data
        """
        try:
            if width <= 0 or height <= 0:
                SdkLogger.warning("Image dimensions required for mirroring, returning original data")
                return input_data

            # Convert bytes to image
            image = ImageUtils.unpack_bytes_to_image(input_data, width, height)
            
            # Mirror image
            mirrored = ImageUtils.mirror_image_data(image, horizontal, vertical)
            
            # Convert back to bytes
            mirrored_data = ImageUtils.pack_image_to_bytes(mirrored)
            
            SdkLogger.debug(f"Mirrored data (H={horizontal}, V={vertical})")
            return mirrored_data

        except Exception as e:
            SdkLogger.error(f"Failed to mirror data: {e}")
            raise DataError(f"Failed to mirror data: {e}") from e

    @staticmethod
    def add_empty_column_for_data_to_left(data: bytes, spacing: int, width: int = 0, height: int = 0) -> bytes:
        """
        Add empty columns to left of image data.

        Equivalent to Java's addEmptyColumnForDataToLeft(byte[], int)

        Args:
            data: Input image data
            spacing: Number of empty columns to add
            width: Image width
            height: Image height

        Returns:
            Image data with left spacing
        """
        if spacing <= 0:
            return data

        try:
            if width <= 0 or height <= 0:
                SdkLogger.warning("Image dimensions required for spacing, returning original data")
                return data

            # Convert bytes to image
            image = ImageUtils.unpack_bytes_to_image(data, width, height)
            
            # Add spacing
            spaced = ImageUtils.add_column_spacing(image, spacing, "left")
            
            # Convert back to bytes
            spaced_data = ImageUtils.pack_image_to_bytes(spaced)
            
            SdkLogger.debug(f"Added {spacing} empty columns to left")
            return spaced_data

        except Exception as e:
            SdkLogger.error(f"Failed to add left spacing: {e}")
            raise DataError(f"Failed to add left spacing: {e}") from e

    @staticmethod
    def add_empty_column_for_data_to_right(data: bytes, spacing: int, width: int = 0, height: int = 0) -> bytes:
        """
        Add empty columns to right of image data.

        Equivalent to Java's addEmptyColumnForDataToRight(byte[], int)

        Args:
            data: Input image data
            spacing: Number of empty columns to add
            width: Image width
            height: Image height

        Returns:
            Image data with right spacing
        """
        if spacing <= 0:
            return data

        try:
            if width <= 0 or height <= 0:
                SdkLogger.warning("Image dimensions required for spacing, returning original data")
                return data

            # Convert bytes to image
            image = ImageUtils.unpack_bytes_to_image(data, width, height)
            
            # Add spacing
            spaced = ImageUtils.add_column_spacing(image, spacing, "right")
            
            # Convert back to bytes
            spaced_data = ImageUtils.pack_image_to_bytes(spaced)
            
            SdkLogger.debug(f"Added {spacing} empty columns to right")
            return spaced_data

        except Exception as e:
            SdkLogger.error(f"Failed to add right spacing: {e}")
            raise DataError(f"Failed to add right spacing: {e}") from e

    @staticmethod
    def _image_to_hex_data(image: Image.Image) -> List[str]:
        """
        Convert PIL Image to hex data.

        Args:
            image: PIL Image object

        Returns:
            List of hex strings
        """
        if image.mode != "RGB":
            image = image.convert("RGB")

        hex_data = []
        pixels = image.load()
        width, height = image.size

        for y in range(height):
            for x in range(width):
                r, g, b = pixels[x, y][:3]
                color = (r << 16) | (g << 8) | b
                hex_data.append(f"{color:06X}")

        return hex_data

    @staticmethod
    def compress_lzss(data: List[str]) -> Tuple[List[str], bool]:
        """
        Compress data using LZSS algorithm.

        Args:
            data: Data to compress as hex strings

        Returns:
            Tuple of (compressed_data, was_compressed)
        """
        try:
            # Convert hex strings to bytes
            byte_data = bytearray()
            for hex_str in data:
                byte_data.append(int(hex_str, 16))
            
            # Compress
            compressed_bytes, was_compressed = LZSSCompressor.compress(bytes(byte_data))
            
            # Convert back to hex strings
            compressed_hex = [f"{b:02X}" for b in compressed_bytes]
            
            return compressed_hex, was_compressed

        except Exception as e:
            SdkLogger.warning(f"LZSS compression failed: {e}, returning original data")
            return data, False

    @staticmethod
    def decompress_lzss(data: List[str]) -> List[str]:
        """
        Decompress LZSS compressed data.

        Args:
            data: Compressed data as hex strings

        Returns:
            Decompressed data
        """
        try:
            # Convert hex strings to bytes
            byte_data = bytearray()
            for hex_str in data:
                byte_data.append(int(hex_str, 16))
            
            # Decompress
            decompressed_bytes = LZSSCompressor.decompress(bytes(byte_data))
            
            # Convert back to hex strings
            decompressed_hex = [f"{b:02X}" for b in decompressed_bytes]
            
            return decompressed_hex

        except Exception as e:
            SdkLogger.warning(f"LZSS decompression failed: {e}, returning original data")
            return data

    @staticmethod
    def convert_font_24_to_32(font_data: bytes) -> bytes:
        """
        Convert 24-pixel font to 32-pixel font.

        Args:
            font_data: 24-pixel font data

        Returns:
            32-pixel font data
        """
        try:
            # Convert 24-pixel font to image
            # Assuming 24x24 pixel font
            image = ImageUtils.unpack_bytes_to_image(font_data, 24, 24)
            
            # Resize to 32x32
            resized = image.resize((32, 32), Image.LANCZOS)
            
            # Convert back to bytes
            converted_data = ImageUtils.pack_image_to_bytes(resized)
            
            SdkLogger.debug("Converted font from 24x24 to 32x32")
            return converted_data

        except Exception as e:
            SdkLogger.warning(f"Font conversion 24->32 failed: {e}, returning original data")
            return font_data

    @staticmethod
    def convert_font_20_to_32(font_data: bytes) -> bytes:
        """
        Convert 20-pixel font to 32-pixel font.

        Args:
            font_data: 20-pixel font data

        Returns:
            32-pixel font data
        """
        try:
            # Convert 20-pixel font to image
            # Assuming 20x20 pixel font
            image = ImageUtils.unpack_bytes_to_image(font_data, 20, 20)
            
            # Resize to 32x32
            resized = image.resize((32, 32), Image.LANCZOS)
            
            # Convert back to bytes
            converted_data = ImageUtils.pack_image_to_bytes(resized)
            
            SdkLogger.debug("Converted font from 20x20 to 32x32")
            return converted_data

        except Exception as e:
            SdkLogger.warning(f"Font conversion 20->32 failed: {e}, returning original data")
            return font_data
