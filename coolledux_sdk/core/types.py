"""
Type definitions and type aliases for the CoolLEDux SDK.

Provides common type hints used throughout the SDK.
"""

from typing import Callable, List, Optional, Union
from dataclasses import dataclass


# Type aliases
HexString = str  # Hex string representation (e.g., "FF00AA")
HexList = List[str]  # List of hex strings
ByteData = bytes  # Raw byte data
ColorValue = int  # 32-bit color value (0xRRGGBB)
DeviceAddress = str  # Bluetooth device address


# Callback types
DataCallback = Callable[[bytes], None]  # Callback for data transmission
ResponseCallback = Callable[["ActionResponse"], None]  # Callback for responses


@dataclass
class ActionResponse:
    """Response from device action."""

    action_id: int
    is_success: bool
    data: Optional[bytes] = None
    error_message: Optional[str] = None


@dataclass
class DeviceInfo:
    """Device information."""

    address: str
    name: str
    model: Optional[str] = None
    firmware_version: Optional[str] = None
    hardware_version: Optional[str] = None
    columns: int = 0
    rows: int = 0
    is_connected: bool = False
    signal_strength: int = 0


@dataclass
class AnimationFrame:
    """Single frame of an animation."""

    image_data: bytes
    duration_ms: int = 100  # Frame duration in milliseconds


@dataclass
class TimerSwitchItem:
    """Timer/schedule item for device."""

    hour: int
    minute: int
    is_on: bool
    repeat_days: int = 0  # Bitmask for days of week


@dataclass
class ProgramMetadata:
    """Metadata for a program."""

    program_id: int
    name: str
    description: Optional[str] = None
    created_at: Optional[str] = None
    modified_at: Optional[str] = None
