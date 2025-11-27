"""
Response models for CoolLEDux SDK.

Represents responses received from devices.
"""

from dataclasses import dataclass
from typing import Optional


@dataclass
class ActionResponse:
    """
    Response from a device action.

    Matches Jotus.ActionResponse in Android SDK exactly:
    type (int), isSuccess (boolean)
    
    Action types:
    VERIFY_PASSWORD=0, SET_PASSWORD=1, TURN_ON_DEVICE=2, TURN_OFF_DEVICE=3,
    SET_BRIGHTNESS=4, SET_FLIP=5, SEND_PROGRAM=6
    """

    type: int  # Action type (matches Android)
    is_success: bool  # Whether the action was successful (matches Android isSuccess)
    
    # Additional fields for Python SDK convenience (not in Android)
    action_id: Optional[int] = None  # Alias for type
    data: Optional[bytes] = None  # Optional response data
    error_message: Optional[str] = None  # Error message if failed
    status_code: int = 0  # Device status code
    
    # Action type constants matching Android
    VERIFY_PASSWORD = 0
    SET_PASSWORD = 1
    TURN_ON_DEVICE = 2
    TURN_OFF_DEVICE = 3
    SET_BRIGHTNESS = 4
    SET_FLIP = 5
    SEND_PROGRAM = 6
    
    def get_type(self) -> int:
        """Get action type (matches Android getType method)."""
        return self.type


@dataclass
class DeviceStatusResponse(ActionResponse):
    """Response containing device status information."""

    power_on: bool = False
    brightness: int = 0
    temperature: int = 0
    error_code: int = 0


@dataclass
class PasswordResponse(ActionResponse):
    """Response to password verification/setting."""

    password_correct: bool = False
    attempts_remaining: int = 0


@dataclass
class InfoResponse(ActionResponse):
    """Response containing device information."""

    model: Optional[str] = None
    firmware_version: Optional[str] = None
    hardware_version: Optional[str] = None
    serial_number: Optional[str] = None
    columns: int = 0
    rows: int = 0
