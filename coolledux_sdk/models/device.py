"""
Device models for CoolLEDux SDK.

Represents device information and state.
"""

from dataclasses import dataclass, field
from typing import Optional
from datetime import datetime


@dataclass
class DeviceInfo:
    """
    Device information and state.

    Matches Jotus.DeviceInfo in Android SDK exactly:
    switchState, brightNess, flip, localMicSupported, localMicOnOff,
    localMicMode, showDeviceId, remoteEnable, maxProgramNumber
    """

    switch_state: int = 0  # Power switch state (matches Android switchState)
    brightness: int = 0  # Brightness level (matches Android brightNess)
    flip: int = 0  # Rotation/flip setting
    local_mic_supported: int = 0  # Whether local mic is supported
    local_mic_on_off: int = 0  # Local mic on/off state
    local_mic_mode: int = 0  # Local mic mode
    show_device_id: int = 0  # Show device ID flag
    remote_enable: int = 0  # Remote enable flag
    max_program_number: int = 0  # Maximum program number
    
    # Additional fields for Python SDK convenience (not in Android)
    address: Optional[str] = None  # Bluetooth address
    name: Optional[str] = None  # Device name
    model: Optional[str] = None  # Device model
    firmware_version: Optional[str] = None  # Firmware version
    hardware_version: Optional[str] = None  # Hardware version
    serial_number: Optional[str] = None  # Serial number
    columns: int = 0  # Display width in pixels
    rows: int = 0  # Display height in pixels
    is_connected: bool = False  # Connection status
    signal_strength: int = 0  # Signal strength (0-100)
    battery_level: int = 0  # Battery level (0-100)
    temperature: int = 0  # Device temperature in Celsius
    last_seen: Optional[datetime] = None  # Last connection time
    supported_features: list = field(default_factory=list)  # List of supported features

    @property
    def power_on(self) -> bool:
        """Get power state from switch_state."""
        return self.switch_state != 0

    @property
    def display_size(self) -> tuple:
        """Get display size as (columns, rows) tuple."""
        return (self.columns, self.rows)

    @property
    def is_available(self) -> bool:
        """Check if device is available for connection."""
        return self.signal_strength > 0

    def __str__(self) -> str:
        """String representation matching Android toString format."""
        return (f"DeviceInfo{{switchState={self.switch_state}, brightNess={self.brightness}, "
                f"flip={self.flip}, localMicSupported={self.local_mic_supported}, "
                f"localMicOnOff={self.local_mic_on_off}, localMicMode={self.local_mic_mode}, "
                f"showDeviceId={self.show_device_id}, remoteEnable={self.remote_enable}, "
                f"maxProgramNumber={self.max_program_number}}}")
