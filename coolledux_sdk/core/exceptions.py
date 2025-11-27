"""
Custom exceptions for the CoolLEDux SDK.

Maps Java exceptions to Python equivalents:
- IllegalArgumentException -> ValueError
- IOException -> IOError
- NullPointerException -> AttributeError
- RuntimeException -> RuntimeError
- Custom -> CoolLEDuxException
"""


class CoolLEDuxException(Exception):
    """Base exception for all CoolLEDux SDK errors."""

    pass


class ConnectionError(CoolLEDuxException):
    """Raised when connection-related errors occur."""

    pass


class ProtocolError(CoolLEDuxException):
    """Raised when protocol-related errors occur."""

    pass


class DeviceError(CoolLEDuxException):
    """Raised when device-related errors occur."""

    pass


class DataError(CoolLEDuxException):
    """Raised when data processing errors occur."""

    pass


class CompressionError(CoolLEDuxException):
    """Raised when compression/decompression errors occur."""

    pass


class ImageProcessingError(CoolLEDuxException):
    """Raised when image processing errors occur."""

    pass


class AuthenticationError(CoolLEDuxException):
    """Raised when authentication/password errors occur."""

    pass


class TimeoutError(CoolLEDuxException):
    """Raised when operation times out."""

    pass
