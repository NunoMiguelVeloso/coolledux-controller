"""
CoolLEDux SDK - Python port of the Java CoolLEDux SDK
A Bluetooth-based communication library for LED display devices.
"""

__version__ = "1.0.0"
__author__ = "CoolLEDux Team"
__license__ = "MIT"

from .core.controller import CoolLEDuxController
from .core.exceptions import (
    CoolLEDuxException,
    ConnectionError,
    ProtocolError,
    DeviceError,
)
from .models.enums import (
    BorderMode,
    BorderType,
    TextShowMode,
    FullColorType,
)

__all__ = [
    "CoolLEDuxController",
    "CoolLEDuxException",
    "ConnectionError",
    "ProtocolError",
    "DeviceError",
    "BorderMode",
    "BorderType",
    "TextShowMode",
    "FullColorType",
]
