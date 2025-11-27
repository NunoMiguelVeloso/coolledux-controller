"""
Protocol constants for CoolLEDux SDK.

Defines all protocol-level constants, command codes, and configuration values.
"""


class ProtocolConstants:
    """Protocol-level constants."""

    # Protocol version
    PROTOCOL_VERSION = 0x01

    # Command codes (action bytes)
    CMD_POWER = 0x05  # Power on/off
    CMD_BRIGHTNESS = 0x06  # Set brightness
    CMD_FLIP = 0x07  # Set flip/mirror
    CMD_PROGRAM = 0x08  # Send program
    CMD_PASSWORD = 0x09  # Password operations
    CMD_TIME = 0x0A  # Time synchronization
    CMD_TIMER = 0x0B  # Timer/schedule
    CMD_OTA = 0x0C  # OTA update
    CMD_INFO = 0x0D  # Device information
    CMD_RESET = 0x0E  # Device reset

    # Response type codes (from device)
    RESPONSE_TYPE_PROGRAM_START = 0x02  # Program start response
    RESPONSE_TYPE_PROGRAM_DATA = 0x03  # Program data response
    RESPONSE_TYPE_BRIGHTNESS = 0x04  # Brightness response
    RESPONSE_TYPE_POWER = 0x05  # Power on/off response
    RESPONSE_TYPE_FLIP = 0x0C  # Flip response
    RESPONSE_TYPE_PASSWORD_VERIFY = 0x0D  # Password verify response
    RESPONSE_TYPE_PASSWORD_SET = 0x0E  # Password set response
    RESPONSE_TYPE_DEVICE_INFO = 0x1F  # Device info response

    # Response status codes
    RESPONSE_SUCCESS = 0x00
    RESPONSE_ERROR = 0x01
    RESPONSE_TIMEOUT = 0x02
    RESPONSE_INVALID = 0x03

    # Data packet structure
    PACKET_HEADER = bytes([0x52, 0x52])  # ✅ CORRECT: 2-byte header
    # PACKET_FOOTER removed - not used in protocol
    PACKET_ESCAPE = 0xCC  # Escape character
    
    # Command types
    COMMAND_TYPE_PROGRAM = 0x00
    COMMAND_TYPE_CONTROL = 0x02
    
    # Command subtypes
    COMMAND_SUBTYPE_DATA_TRANSMISSION = 0x01
    COMMAND_SUBTYPE_DATA_PACKET = 0x03
    COMMAND_SUBTYPE_CONTROL = 0x02

    # Packet size limits
    MAX_PACKET_SIZE = 4096
    MIN_PACKET_SIZE = 8
    HEADER_SIZE = 4  # Header + length (2 bytes)
    FOOTER_SIZE = 2  # CRC (2 bytes) + footer

    # Data limits
    MAX_PROGRAM_SIZE = 65536
    MAX_TEXT_LENGTH = 256
    MAX_ANIMATION_FRAMES = 100
    MAX_BRIGHTNESS = 255
    MIN_BRIGHTNESS = 0

    # Display limits
    MAX_COLUMNS = 512
    MAX_ROWS = 512
    MIN_COLUMNS = 8
    MIN_ROWS = 8

    # Timing
    COMMAND_TIMEOUT_MS = 5000
    RESPONSE_TIMEOUT_MS = 3000
    RETRY_COUNT = 3
    RETRY_DELAY_MS = 100

    # Font sizes
    FONT_SIZE_16 = 16
    FONT_SIZE_20 = 20
    FONT_SIZE_24 = 24
    FONT_SIZE_32 = 32

    # Color modes
    COLOR_MODE_RGB = 0
    COLOR_MODE_RGB444 = 1
    COLOR_MODE_GRAYSCALE = 2

    # Animation modes
    ANIMATION_MODE_LOOP = 0
    ANIMATION_MODE_ONCE = 1
    ANIMATION_MODE_REVERSE = 2

    # Text display modes
    TEXT_MODE_STATIC = 0
    TEXT_MODE_SCROLL_LEFT = 1
    TEXT_MODE_SCROLL_RIGHT = 2
    TEXT_MODE_SCROLL_UP = 3
    TEXT_MODE_SCROLL_DOWN = 4
    TEXT_MODE_BLINK = 5

    # Compression types
    COMPRESSION_NONE = 0
    COMPRESSION_LZSS = 1
    COMPRESSION_RLE = 2

    # Default values
    DEFAULT_BRIGHTNESS = 128
    DEFAULT_SPEED = 1
    DEFAULT_DURATION = 0  # Infinite
    DEFAULT_FRAME_DURATION_MS = 100
    DEFAULT_TEXT_SIZE = 16
    DEFAULT_COLOR = 0xFFFFFF  # White

    # Bluetooth MTU (Maximum Transmission Unit)
    BLE_MTU_DEFAULT = 20
    BLE_MTU_MAX = 512

    # CRC polynomial for CRC32
    CRC32_POLYNOMIAL = 0x4C11DB7  # ✅ CORRECT: CoolLEDux polynomial
    CRC32_INITIAL = 0xFFFFFFFF
    # CRC32_FINAL_XOR removed - not used in CoolLEDux protocol

    # Password constraints
    PASSWORD_MIN_LENGTH = 4
    PASSWORD_MAX_LENGTH = 16
    PASSWORD_ATTEMPTS_MAX = 3

    # OTA update
    OTA_CHUNK_SIZE = 256
    OTA_TIMEOUT_MS = 30000

    # Device info
    DEVICE_NAME_MAX_LENGTH = 32
    DEVICE_MODEL_MAX_LENGTH = 32
    DEVICE_SERIAL_MAX_LENGTH = 32

    # Status flags
    STATUS_POWER_ON = 0x01
    STATUS_CONNECTED = 0x02
    STATUS_UPDATING = 0x04
    STATUS_ERROR = 0x08
    STATUS_LOCKED = 0x10

    # Error codes
    ERROR_NONE = 0x00
    ERROR_INVALID_COMMAND = 0x01
    ERROR_INVALID_DATA = 0x02
    ERROR_CHECKSUM_FAILED = 0x03
    ERROR_DEVICE_BUSY = 0x04
    ERROR_MEMORY_FULL = 0x05
    ERROR_TIMEOUT = 0x06
    ERROR_PASSWORD_INCORRECT = 0x07
    ERROR_DEVICE_LOCKED = 0x08
    ERROR_UNSUPPORTED = 0x09
    ERROR_UNKNOWN = 0xFF

    # Rotation angles
    ROTATION_0 = 0
    ROTATION_90 = 1
    ROTATION_180 = 2
    ROTATION_270 = 3

    # Mirror modes
    MIRROR_NONE = 0
    MIRROR_HORIZONTAL = 1
    MIRROR_VERTICAL = 2
    MIRROR_BOTH = 3

    # Border modes
    BORDER_NONE = 0
    BORDER_STATIC = 1
    BORDER_DYNAMIC = 2
    BORDER_CUSTOM = 3

    # Speed levels (1-10)
    SPEED_MIN = 1
    SPEED_MAX = 10
    SPEED_DEFAULT = 5

    # Brightness levels
    BRIGHTNESS_MIN = 0
    BRIGHTNESS_MAX = 255
    BRIGHTNESS_DEFAULT = 128

    # Day of week bitmask for timers
    TIMER_MONDAY = 0x01
    TIMER_TUESDAY = 0x02
    TIMER_WEDNESDAY = 0x04
    TIMER_THURSDAY = 0x08
    TIMER_FRIDAY = 0x10
    TIMER_SATURDAY = 0x20
    TIMER_SUNDAY = 0x40
    TIMER_DAILY = 0x7F
    TIMER_WEEKDAYS = 0x1F
    TIMER_WEEKENDS = 0x60

    @classmethod
    def get_error_message(cls, error_code: int) -> str:
        """Get human-readable error message for error code."""
        error_messages = {
            cls.ERROR_NONE: "No error",
            cls.ERROR_INVALID_COMMAND: "Invalid command",
            cls.ERROR_INVALID_DATA: "Invalid data",
            cls.ERROR_CHECKSUM_FAILED: "Checksum failed",
            cls.ERROR_DEVICE_BUSY: "Device busy",
            cls.ERROR_MEMORY_FULL: "Memory full",
            cls.ERROR_TIMEOUT: "Timeout",
            cls.ERROR_PASSWORD_INCORRECT: "Password incorrect",
            cls.ERROR_DEVICE_LOCKED: "Device locked",
            cls.ERROR_UNSUPPORTED: "Unsupported operation",
            cls.ERROR_UNKNOWN: "Unknown error",
        }
        return error_messages.get(error_code, f"Unknown error code: {error_code}")

    @classmethod
    def get_response_message(cls, response_code: int) -> str:
        """Get human-readable message for response code."""
        response_messages = {
            cls.RESPONSE_SUCCESS: "Success",
            cls.RESPONSE_ERROR: "Error",
            cls.RESPONSE_TIMEOUT: "Timeout",
            cls.RESPONSE_INVALID: "Invalid response",
        }
        return response_messages.get(response_code, f"Unknown response code: {response_code}")
