"""
Enumeration types for CoolLEDux SDK.

Equivalent to BorderMode.java, BorderType.java, TextShowMode.java, FullColorType.java
"""

from enum import IntEnum


class BorderMode(IntEnum):
    """Border display modes (4 types)."""

    NONE = 0
    STATIC = 1
    DYNAMIC = 2
    CUSTOM = 3


class BorderType(IntEnum):
    """Border types (20 types)."""

    SOLID = 1
    DOTTED = 2
    DASHED = 3
    DOUBLE = 4
    GROOVE = 5
    RIDGE = 6
    INSET = 7
    OUTSET = 8
    WAVE = 9
    ZIGZAG = 10
    SAWTOOTH = 11
    DIAMOND = 12
    CIRCLE = 13
    SQUARE = 14
    TRIANGLE = 15
    STAR = 16
    HEART = 17
    FLOWER = 18
    CUSTOM = 20


class TextShowMode(IntEnum):
    """Text display modes (13 modes)."""

    STATIC = 1
    SCROLL_LEFT = 2
    SCROLL_RIGHT = 3
    SCROLL_UP = 4
    SCROLL_DOWN = 5
    BLINK = 6
    FADE_IN = 7
    FADE_OUT = 8
    ZOOM_IN = 9
    ZOOM_OUT = 10
    ROTATE = 11
    WAVE = 12
    CUSTOM = 13


class FullColorType(IntEnum):
    """Color types (14 types)."""

    RGB = 1
    RED = 2
    GREEN = 3
    BLUE = 4
    YELLOW = 5
    CYAN = 6
    MAGENTA = 7
    WHITE = 8
    BLACK = 9
    ORANGE = 10
    PURPLE = 11
    PINK = 12
    BROWN = 13
    CUSTOM = 14
