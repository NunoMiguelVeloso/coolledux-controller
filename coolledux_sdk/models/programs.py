"""
Program models for CoolLEDux SDK.

Represents different types of programs that can be sent to devices.
"""

from dataclasses import dataclass, field
from enum import IntEnum
from typing import List, Optional
from .display_items import DrawItem, TextEmojiItems


class ProgramType(IntEnum):
    """Program types."""

    GRAFFITI = 0  # Static image
    ANIMATION = 1  # Animated sequence
    TEXT = 2  # Text display (supports emoji)
    MIXED = 3  # Mixed content


@dataclass
class Program:
    """
    Base program class.

    Represents a program that can be sent to a CoolLEDux device.
    """

    program_id: int
    program_type: ProgramType
    name: str = ""
    description: str = ""
    speed: int = 1  # Animation speed (1-10)
    duration: int = 0  # Display duration in seconds (0 = infinite)
    repeat_count: int = 1  # Number of times to repeat


@dataclass
class GraffitiProgram(Program):
    """
    Graffiti (static image) program.

    Displays a static image on the device.
    """

    draw_items: List[DrawItem] = field(default_factory=list)
    rotation: int = 0  # Rotation angle (0, 90, 180, 270)
    mirror_horizontal: bool = False
    mirror_vertical: bool = False
    show_mode: int = 1  # Display mode (1=static, 2=left, 3=right, 4=up, 5=down)
    speed: int = 1  # Animation speed (1-255)
    stay_time: int = 0  # Stay time in seconds
    keep_aspect_ratio: bool = False  # Preserve aspect ratio when resizing image

    def __post_init__(self):
        """Initialize with correct program type."""
        self.program_type = ProgramType.GRAFFITI


@dataclass
class AnimationProgram(Program):
    """
    Animation program.

    Displays an animated sequence of frames.
    """

    frames: List[List[DrawItem]] = field(default_factory=list)
    frame_duration: int = 100  # Duration per frame in milliseconds
    loop: bool = True  # Whether to loop animation
    keep_aspect_ratio: bool = False  # Preserve aspect ratio when resizing frames

    def __post_init__(self):
        """Initialize with correct program type."""
        self.program_type = ProgramType.ANIMATION


@dataclass
class TextProgram(Program):
    """
    Text display program.

    Displays scrolling or static text.
    Matches Android's CoolleduxTextContentProgramContent structure.
    """

    text: str = ""
    font_size: int = 16
    is_bold: bool = False
    color: int = 0xFFFFFF  # White by default
    show_mode: int = 1  # Display mode (1=static, 2=left scroll, 3=right scroll, etc.)
    rotation: int = 0  # Rotation angle
    text_spacing: int = 0  # Column spacing between characters/items
    text_emoji_items: Optional[TextEmojiItems] = None  # Optional explicit item list
    
    # Additional fields to match Android structure
    layer_type: int = 1  # Layer type (default: 1)
    start_column: int = 0  # Start column position
    start_row: int = 0  # Start row position
    show_width: Optional[int] = None  # Display width (uses device width if None)
    show_height: Optional[int] = None  # Display height (uses device height if None)
    stay_time: int = 3  # Stay time in seconds
    move_space: int = 0  # Moving spacing

    def __post_init__(self):
        """Initialize with correct program type."""
        self.program_type = ProgramType.TEXT





@dataclass
class MixedProgram(Program):
    """
    Mixed content program.

    Combines multiple types of content (images, text, emoji).
    """

    content_items: List[object] = field(default_factory=list)

    def __post_init__(self):
        """Initialize with correct program type."""
        self.program_type = ProgramType.MIXED
