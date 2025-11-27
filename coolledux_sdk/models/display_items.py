"""
Display item models for CoolLEDux SDK.

Equivalent to inner classes in BaseUtils.java
"""

from dataclasses import dataclass, field
from typing import List, Optional


@dataclass
class DrawItem:
    """
    Represents a drawable item (pixel data).

    Equivalent to BaseUtils.DrawItem in Java.
    """

    data: str  # Hex string representation of pixel data
    colors: Optional[List[str]] = None  # Optional color data
    color: int = 0  # Color value (0xRRGGBB)
    index: int = 0  # Index in sequence


@dataclass
class TextEmojiItem:
    """
    Represents a text or emoji item.

    Equivalent to BaseUtils.TextEmojiItem in Java.
    Matches: isText, imageId, text, color=-65536 (red), isBold=false, rotate=0, textSize=16
    """

    is_text: bool  # True if text, False if emoji
    image_id: int = 0  # Legacy image identifier (optional)
    text: str = ""  # Text content (ignored for emoji)
    color: int = -65536  # Color value (default -65536 = red, matches Android)
    is_bold: bool = False  # Bold text flag
    rotate: int = 0  # Rotation angle (0, 90, 180, 270)
    text_size: int = 16  # Font size
    text_spacing: int = 0  # Column spacing after this item (not in Android, added for convenience)
    image_path: Optional[str] = None  # Optional filesystem path for emoji bitmap (not in Android)
    image_bytes: Optional[bytes] = None  # Optional raw image payload for emoji (not in Android)


@dataclass
class TextEmojiItems:
    """
    Container for multiple text/emoji items.

    Equivalent to BaseUtils.TextEmojiItems in Java.
    Matches: textEmojiItems, mode=1, isBold=false, rotate=0, speed=255, autoColorType=-1
    """

    text_emoji_items: List[TextEmojiItem] = field(default_factory=list)
    mode: int = 1  # Display mode (default 1, matches Android)
    is_bold: bool = False  # Bold flag
    rotate: int = 0  # Rotation angle
    speed: int = 255  # Animation speed (default 255, matches Android)
    auto_color_type: int = -1  # Auto color type (default -1, matches Android)


@dataclass
class TextColorData:
    """
    Color data for text rendering.

    Equivalent to BaseUtils.TextColorData in Java.
    """

    red: int = 0  # Red component (0-255)
    green: int = 0  # Green component (0-255)
    blue: int = 0  # Blue component (0-255)

    def to_color_value(self) -> int:
        """Convert to 32-bit color value (0xRRGGBB)."""
        return (self.red << 16) | (self.green << 8) | self.blue

    @classmethod
    def from_color_value(cls, color: int) -> "TextColorData":
        """Create from 32-bit color value."""
        red = (color >> 16) & 0xFF
        green = (color >> 8) & 0xFF
        blue = color & 0xFF
        return cls(red=red, green=green, blue=blue)
