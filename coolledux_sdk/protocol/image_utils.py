"""
Image utilities for CoolLEDux protocol.

Handles image transformations, bit-packing, and encoding.
"""

from typing import List, Tuple
from PIL import Image
import numpy as np
from ..core.logger import SdkLogger
from ..core.exceptions import DataError
from ..models.display_items import DrawItem
from ..utils.base_utils import BaseUtils


class ImageUtils:
    """Utilities for image processing."""

    @staticmethod
    def rotate_image_data(image: Image.Image, degree: int) -> Image.Image:
        """
        Rotate image by specified degrees.

        Args:
            image: PIL Image object
            degree: Rotation angle (0, 90, 180, 270)

        Returns:
            Rotated image
        """
        if degree % 90 != 0:
            raise DataError(f"Rotation must be multiple of 90 degrees: {degree}")

        degree = degree % 360

        if degree == 0:
            return image
        elif degree == 90:
            return image.rotate(90, expand=True)
        elif degree == 180:
            return image.rotate(180)
        elif degree == 270:
            return image.rotate(270, expand=True)
        else:
            return image

    @staticmethod
    def mirror_image_data(image: Image.Image, horizontal: bool = True, vertical: bool = False) -> Image.Image:
        """
        Mirror image horizontally or vertically.

        Args:
            image: PIL Image object
            horizontal: Mirror horizontally
            vertical: Mirror vertically

        Returns:
            Mirrored image
        """
        if horizontal:
            image = image.transpose(Image.FLIP_LEFT_RIGHT)
        if vertical:
            image = image.transpose(Image.FLIP_TOP_BOTTOM)
        return image

    @staticmethod
    def add_column_spacing(image: Image.Image, spacing: int, position: str = "left") -> Image.Image:
        """
        Add empty columns to image.

        Args:
            image: PIL Image object
            spacing: Number of empty columns
            position: "left" or "right"

        Returns:
            Image with spacing
        """
        if spacing <= 0:
            return image

        width, height = image.size
        new_width = width + spacing

        if position == "left":
            new_image = Image.new("RGB", (new_width, height), color=(0, 0, 0))
            new_image.paste(image, (spacing, 0))
        else:  # right
            new_image = Image.new("RGB", (new_width, height), color=(0, 0, 0))
            new_image.paste(image, (0, 0))

        return new_image

    @staticmethod
    def pack_image_to_bytes(image: Image.Image, bits_per_pixel: int = 8) -> bytes:
        """
        Pack image data into bytes.

        Args:
            image: PIL Image object
            bits_per_pixel: Bits per pixel (1, 4, or 8)

        Returns:
            Packed image data
        """
        if image.mode != "RGB":
            image = image.convert("RGB")

        width, height = image.size
        pixels = image.load()

        # Convert to grayscale for bit-packing
        if bits_per_pixel == 1:
            # Convert to 1-bit (black and white)
            data = bytearray()
            for y in range(height):
                for x in range(0, width, 8):
                    byte = 0
                    for bit in range(8):
                        if x + bit < width:
                            r, g, b = pixels[x + bit, y]
                            # Simple threshold
                            if (r + g + b) > 384:  # > 128 average
                                byte |= (1 << (7 - bit))
                    data.append(byte)
            return bytes(data)

        elif bits_per_pixel == 4:
            # Convert to 4-bit (16 colors)
            data = bytearray()
            for y in range(height):
                for x in range(0, width, 2):
                    # First pixel
                    r, g, b = pixels[x, y]
                    gray1 = (r + g + b) // 3 // 16  # 0-15
                    
                    # Second pixel
                    if x + 1 < width:
                        r, g, b = pixels[x + 1, y]
                        gray2 = (r + g + b) // 3 // 16  # 0-15
                    else:
                        gray2 = 0
                    
                    byte = (gray1 << 4) | gray2
                    data.append(byte)
            return bytes(data)

        else:  # 8-bit
            # Convert to 8-bit grayscale
            data = bytearray()
            for y in range(height):
                for x in range(width):
                    r, g, b = pixels[x, y]
                    gray = (r + g + b) // 3
                    data.append(gray)
            return bytes(data)

    @staticmethod
    def unpack_bytes_to_image(data: bytes, width: int, height: int, bits_per_pixel: int = 8) -> Image.Image:
        """
        Unpack bytes back to image.

        Args:
            data: Packed image data
            width: Image width
            height: Image height
            bits_per_pixel: Bits per pixel (1, 4, or 8)

        Returns:
            PIL Image object
        """
        image = Image.new("RGB", (width, height), color=(0, 0, 0))
        pixels = image.load()

        if bits_per_pixel == 1:
            # Unpack 1-bit data
            byte_idx = 0
            for y in range(height):
                for x in range(0, width, 8):
                    if byte_idx < len(data):
                        byte = data[byte_idx]
                        for bit in range(8):
                            if x + bit < width:
                                value = 255 if (byte & (1 << (7 - bit))) else 0
                                pixels[x + bit, y] = (value, value, value)
                        byte_idx += 1

        elif bits_per_pixel == 4:
            # Unpack 4-bit data
            byte_idx = 0
            for y in range(height):
                for x in range(0, width, 2):
                    if byte_idx < len(data):
                        byte = data[byte_idx]
                        gray1 = (byte >> 4) * 16
                        gray2 = (byte & 0x0F) * 16
                        
                        pixels[x, y] = (gray1, gray1, gray1)
                        if x + 1 < width:
                            pixels[x + 1, y] = (gray2, gray2, gray2)
                        byte_idx += 1

        else:  # 8-bit
            # Unpack 8-bit data
            byte_idx = 0
            for y in range(height):
                for x in range(width):
                    if byte_idx < len(data):
                        gray = data[byte_idx]
                        pixels[x, y] = (gray, gray, gray)
                        byte_idx += 1

        return image

    @staticmethod
    def get_image_data(draw_items: List[DrawItem], column: int, row: int) -> List[str]:
        """
        Convert DrawItems to bit-packed image data in column-major order.
        
        Equivalent to Java's ImageUtils.getImageData(List<BaseUtils.DrawItem>, int, int).
        
        This function packs pixels vertically (column-major) with 8 pixels per byte.
        Each pixel is represented as 1 bit (on/off based on RGB components).
        
        Algorithm:
        - Iterate column by column (i from 0 to column-1)
        - For each column, process rows in groups of 8 pixels
        - Pack 8 vertical pixels into one byte (MSB first: bit 7 = top pixel)
        - Pixel is "on" if any RGB component is non-zero
        
        Args:
            draw_items: List of DrawItem objects (must be in row-major order: y*column+x)
            column: Number of columns (width)
            row: Number of rows (height)
            
        Returns:
            List of hex strings representing bit-packed image data
            
        Example:
            For a 16x16 image, this returns column*ceil(row/8) hex strings.
            Column 0: [byte0, byte1] (16 pixels = 2 bytes)
            Column 1: [byte0, byte1]
            ...
        """
        result = []
        
        # Calculate number of row groups (8 pixels per byte)
        new_row = row // 8 + (1 if row % 8 > 0 else 0)
        
        # Iterate column by column (column-major order)
        for i in range(column):
            # Process each row group (8 pixels per group)
            for j in range(new_row):
                result_int = 0
                
                # Determine how many pixels in this group
                if j < new_row - 1:
                    target = 8
                elif j == new_row - 1:
                    target = row % 8 if row % 8 > 0 else 8
                else:
                    target = 8
                
                # Pack 8 pixels vertically into one byte
                for k in range(target):
                    # Calculate index: (j * 8 + k) * column + i
                    # This accesses pixels vertically down column i
                    index = (j * 8 + k) * column + i
                    
                    if index < len(draw_items):
                        color = draw_items[index].color
                        # Extract RGB components
                        red = (color >> 16) & 0xFF
                        green = (color >> 8) & 0xFF
                        blue = color & 0xFF
                        
                        # Pixel is "on" if any RGB component is non-zero
                        temp = (red != 0) or (green != 0) or (blue != 0)
                        
                        # Set bit position: MSB first (bit 7 = top pixel)
                        # Java: Math.pow(2.0, 7 - k) converts boolean to bit value
                        temp_value = (1 if temp else 0) * (2 ** (7 - k))
                        result_int += temp_value
                
                # Convert byte to hex string (lowercase to match Java Integer.toHexString)
                result.append(BaseUtils.get_hex_string_for_int(result_int))
        
        return result


class LZSSCompressor:
    """LZSS compression/decompression compatible with the Android reference implementation."""

    WINDOW_SIZE = 512
    LOOKAHEAD_SIZE = 18
    THRESHOLD = 2

    @classmethod
    def compress(cls, data: bytes) -> Tuple[bytes, bool]:
        """Compress data using the CoolLEDux-specific LZSS bitstream."""
        if not data:
            return b"", False

        try:
            encoded = cls._encode(data)
            if len(encoded) < len(data):
                SdkLogger.debug(f"Compressed {len(data)} -> {len(encoded)} bytes")
                return encoded, True
            return data, False
        except Exception as exc:
            SdkLogger.warning(f"Compression failed: {exc}, falling back to raw data")
            return data, False

    @classmethod
    def compress_hex_list(cls, data_hex: List[str]) -> Tuple[List[str], bool]:
        """
        Compress hex string list using LZSS compression.
        
        Equivalent to Android's LzssCompress.getLzssCompressData(List<String>).
        
        Args:
            data_hex: Data as List[str] (hex strings)
            
        Returns:
            Tuple of (compressed_data_hex, was_compressed)
        """
        from ..utils.base_utils import BaseUtils
        
        if not data_hex:
            return [], False
        
        # Convert hex list to bytes
        data_bytes = BaseUtils.from_list_string_to_byte_array(data_hex)
        
        # Compress
        compressed_bytes, was_compressed = cls.compress(data_bytes)
        
        # Convert back to hex list
        compressed_hex = [f"{b:02X}" for b in compressed_bytes]
        
        return compressed_hex, was_compressed

    @classmethod
    def decompress(cls, data: bytes) -> bytes:
        """Decompress data that was encoded with :meth:`compress`."""
        if not data:
            return b""
        try:
            return cls._decode(data)
        except Exception as exc:
            SdkLogger.warning(f"Decompression failed: {exc}")
            return data

    @classmethod
    def _encode(cls, data: bytes) -> bytes:
        buffer = bytearray(cls.WINDOW_SIZE)
        history_len = 0
        r = cls.WINDOW_SIZE - cls.LOOKAHEAD_SIZE

        result = bytearray()
        code_buf = bytearray(17)
        code_buf_ptr = 1
        flags = 0
        flag_mask = 1

        pos = 0
        while pos < len(data):
            max_match = min(cls.LOOKAHEAD_SIZE, len(data) - pos)
            match_len = 0
            match_pos = 0

            if history_len:
                max_search = min(history_len, cls.WINDOW_SIZE)
                for dist in range(1, max_search + 1):
                    idx = (r - dist) & (cls.WINDOW_SIZE - 1)
                    length = 0
                    while length < max_match:
                        buf_byte = buffer[(idx + length) & (cls.WINDOW_SIZE - 1)]
                        cur_byte = data[pos + length]
                        if buf_byte != cur_byte:
                            break
                        length += 1
                    if length > match_len:
                        match_len = length
                        match_pos = idx
                        if match_len == max_match:
                            break

            if match_len > cls.THRESHOLD:
                code_buf[code_buf_ptr] = match_pos & 0xFF
                code_buf[code_buf_ptr + 1] = ((match_pos >> 4) & 0xF0) | (match_len - 3)
                code_buf_ptr += 2
            else:
                match_len = 1
                flags |= flag_mask
                code_buf[code_buf_ptr] = data[pos]
                code_buf_ptr += 1

            flag_mask <<= 1
            if flag_mask == 0x100:
                code_buf[0] = flags & 0xFF
                result.extend(code_buf[:code_buf_ptr])
                code_buf = bytearray(17)
                code_buf_ptr = 1
                flags = 0
                flag_mask = 1

            for i in range(match_len):
                byte = data[pos + i]
                buffer[r] = byte
                r = (r + 1) & (cls.WINDOW_SIZE - 1)
            history_len = min(history_len + match_len, cls.WINDOW_SIZE)
            pos += match_len

        if code_buf_ptr > 1:
            code_buf[0] = flags & 0xFF
            result.extend(code_buf[:code_buf_ptr])

        return bytes(result)

    @classmethod
    def _decode(cls, data: bytes) -> bytes:
        buffer = bytearray(cls.WINDOW_SIZE)
        r = cls.WINDOW_SIZE - cls.LOOKAHEAD_SIZE
        out = bytearray()

        idx = 0
        flags = 0
        while idx < len(data):
            flags >>= 1
            if flags & 0x100 == 0:
                if idx >= len(data):
                    break
                flags = data[idx] | 0xFF00
                idx += 1
            if flags & 1:
                if idx >= len(data):
                    break
                byte = data[idx]
                idx += 1
                out.append(byte)
                buffer[r] = byte
                r = (r + 1) & (cls.WINDOW_SIZE - 1)
            else:
                if idx + 1 > len(data):
                    break
                low = data[idx]
                high = data[idx + 1]
                idx += 2
                match_pos = (low | ((high & 0xF0) << 4)) & (cls.WINDOW_SIZE - 1)
                match_len = (high & 0x0F) + 3
                for _ in range(match_len):
                    byte = buffer[match_pos]
                    match_pos = (match_pos + 1) & (cls.WINDOW_SIZE - 1)
                    out.append(byte)
                    buffer[r] = byte
                    r = (r + 1) & (cls.WINDOW_SIZE - 1)

        return bytes(out)
