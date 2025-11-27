"""
Color utilities for CoolLEDux SDK.

Equivalent to ColorUtils.java - Color manipulation and conversion.
"""

from typing import List, Tuple
from .base_utils import BaseUtils
from ..core.logger import SdkLogger


class ColorUtils:
    """Utilities for color operations."""

    @staticmethod
    def rgb_to_rgb444(color_value: int) -> Tuple[int, int, int]:
        """
        Convert RGB888 to RGB444.

        Equivalent to Java's rgbToRgb444(int)

        Args:
            color_value: 32-bit color value (0xRRGGBB)

        Returns:
            Tuple of (r4, g4, b4) where each is 4-bit value (0-15)
        """
        # Extract 8-bit components
        r8 = (color_value >> 16) & 0xFF
        g8 = (color_value >> 8) & 0xFF
        b8 = color_value & 0xFF

        # Convert to 4-bit by dividing by 17 (255/15 ≈ 17)
        r4 = ColorUtils.rgb444_transfer(r8)
        g4 = ColorUtils.rgb444_transfer(g8)
        b4 = ColorUtils.rgb444_transfer(b8)

        return (r4, g4, b4)

    @staticmethod
    def rgb444_transfer(value: int) -> int:
        """
        Transfer 8-bit color to 4-bit.

        Equivalent to Java's rgb444Transfer(int)

        Args:
            value: 8-bit color value (0-255)

        Returns:
            4-bit color value (0-15)
        """
        # Match Java implementation
        if value >= 238:
            return 15
        elif value <= 30:
            return 0
        else:
            return (value - 30) // 15 + 1

    @staticmethod
    def get_color_data_with_rgb444_transfer(color_value: int) -> List[str]:
        """
        Get color data with RGB444 transfer.

        Equivalent to Java's getColorDataWithRgb444Transfer(int)

        Args:
            color_value: 32-bit color value (0xRRGGBB)

        Returns:
            List of hex strings representing color data
        """
        r4, g4, b4 = ColorUtils.rgb_to_rgb444(color_value)

        # Java: result.add(Integer.toHexString(0) + Integer.toHexString(red));
        # Java: result.add(Integer.toHexString(green) + Integer.toHexString(blue));
        # Integer.toHexString returns lowercase and doesn't pad
        r_hex = f"{r4:x}"
        g_hex = f"{g4:x}"
        b_hex = f"{b4:x}"
        
        return [f"0{r_hex}", f"{g_hex}{b_hex}"]

    @staticmethod
    def get_color_data(color_value: int) -> List[str]:
        """
        Get color data without RGB444 transfer.

        Equivalent to Java's getColorData(int)

        Args:
            color_value: 32-bit color value (0xRRGGBB)

        Returns:
            List of hex strings representing color data
        """
        # Extract and convert to 4-bit components (divide by 16)
        r = ((color_value >> 16) & 0xFF) // 16
        g = ((color_value >> 8) & 0xFF) // 16
        b = (color_value & 0xFF) // 16

        # Java: result.add(Integer.toHexString(0) + Integer.toHexString(red));
        # Java: result.add(Integer.toHexString(green) + Integer.toHexString(blue));
        # Integer.toHexString returns lowercase and doesn't pad
        r_hex = f"{r:x}"
        g_hex = f"{g:x}"
        b_hex = f"{b:x}"
        
        return [f"0{r_hex}", f"{g_hex}{b_hex}"]

    @staticmethod
    def adjust_power(color: int, column: int) -> int:
        """
        Adjust color power based on column count.

        Prevents LED burnout on high-column displays.

        Equivalent to Java's adjustPower(int, int)

        Args:
            color: Color value (0xRRGGBB)
            column: Number of columns in display

        Returns:
            Adjusted color value
        """
        if column <= 0:
            return color

        # Extract components
        r = (color >> 16) & 0xFF
        g = (color >> 8) & 0xFF
        b = color & 0xFF

        # Apply power adjustment based on column count
        # Higher column count = more LEDs = reduce power
        if column > 256:
            factor = 0.5
        elif column > 128:
            factor = 0.75
        else:
            factor = 1.0

        # Adjust components
        r = int(r * factor) & 0xFF
        g = int(g * factor) & 0xFF
        b = int(b * factor) & 0xFF

        # Reconstruct color
        return (r << 16) | (g << 8) | b

    @staticmethod
    def blend_colors(color1: int, color2: int, alpha: float) -> int:
        """
        Blend two colors with alpha blending.

        Args:
            color1: First color (0xRRGGBB)
            color2: Second color (0xRRGGBB)
            alpha: Blend factor (0.0 = color1, 1.0 = color2)

        Returns:
            Blended color value
        """
        if not 0.0 <= alpha <= 1.0:
            raise ValueError("Alpha must be between 0.0 and 1.0")

        # Extract components
        r1 = (color1 >> 16) & 0xFF
        g1 = (color1 >> 8) & 0xFF
        b1 = color1 & 0xFF

        r2 = (color2 >> 16) & 0xFF
        g2 = (color2 >> 8) & 0xFF
        b2 = color2 & 0xFF

        # Blend
        r = int(r1 * (1 - alpha) + r2 * alpha) & 0xFF
        g = int(g1 * (1 - alpha) + g2 * alpha) & 0xFF
        b = int(b1 * (1 - alpha) + b2 * alpha) & 0xFF

        return (r << 16) | (g << 8) | b

    @staticmethod
    def invert_color(color: int) -> int:
        """
        Invert a color (create negative).

        Args:
            color: Color value (0xRRGGBB)

        Returns:
            Inverted color value
        """
        r = ((color >> 16) & 0xFF) ^ 0xFF
        g = ((color >> 8) & 0xFF) ^ 0xFF
        b = (color & 0xFF) ^ 0xFF

        return (r << 16) | (g << 8) | b

    @staticmethod
    def grayscale(color: int) -> int:
        """
        Convert color to grayscale.

        Uses standard luminosity formula.

        Args:
            color: Color value (0xRRGGBB)

        Returns:
            Grayscale color value
        """
        r = (color >> 16) & 0xFF
        g = (color >> 8) & 0xFF
        b = color & 0xFF

        # Standard luminosity formula
        gray = int(0.299 * r + 0.587 * g + 0.114 * b) & 0xFF

        return (gray << 16) | (gray << 8) | gray

    @staticmethod
    def color_to_hex_string(color: int) -> str:
        """
        Convert color value to hex string.

        Args:
            color: Color value (0xRRGGBB)

        Returns:
            Hex string (e.g., "FF00AA")
        """
        return f"{color & 0xFFFFFF:06X}"

    @staticmethod
    def hex_string_to_color(hex_string: str) -> int:
        """
        Convert hex string to color value.

        Args:
            hex_string: Hex string (e.g., "FF00AA")

        Returns:
            Color value (0xRRGGBB)
        """
        try:
            hex_string = hex_string.strip().lstrip("#").upper()
            return int(hex_string, 16) & 0xFFFFFF
        except ValueError:
            SdkLogger.warning(f"Invalid hex color string: {hex_string}")
            return 0
