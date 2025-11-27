"""
Hexadecimal utilities for CoolLEDux SDK.

Equivalent to HexUtil.java - Provides hex string and byte conversions.
"""

from typing import Optional
from ..core.logger import SdkLogger


class HexUtils:
    """Utilities for hexadecimal operations."""

    @staticmethod
    def encode_hex(data: bytes) -> str:
        """
        Convert bytes to hex string.

        Equivalent to Java's encodeHex(byte[])

        Args:
            data: Byte data to encode

        Returns:
            Hex string representation (uppercase)
        """
        if not data:
            return ""
        return data.hex().upper()

    @staticmethod
    def decode_hex(hex_string: str) -> Optional[bytes]:
        """
        Convert hex string to bytes.

        Equivalent to Java's decodeHex(char[])

        Args:
            hex_string: Hex string to decode

        Returns:
            Decoded bytes or None if invalid
        """
        if not hex_string:
            return None

        # Remove spaces and convert to uppercase
        hex_string = hex_string.replace(" ", "").upper()

        # Check if valid hex string
        if not all(c in "0123456789ABCDEF" for c in hex_string):
            raise ValueError(f"Invalid hex string: {hex_string}")

        # Must have even number of characters
        if len(hex_string) % 2 != 0:
            raise ValueError(f"Hex string has odd length: {hex_string}")

        return bytes.fromhex(hex_string)

    @staticmethod
    def format_hex_string(data: bytes, add_space: bool = False) -> Optional[str]:
        """
        Format bytes as hex string with optional separator.

        Equivalent to Java's formatHexString(byte[], boolean)

        Args:
            data: Byte data to format
            add_space: Whether to add spaces between hex pairs (default: False)

        Returns:
            Formatted hex string or None if data is null/empty
        """
        if data is None or len(data) == 0:
            return None

        # Java uses Integer.toHexString which is lowercase, but BaseUtils uses uppercase
        # Match Java's formatHexString behavior: lowercase hex, optional spaces
        hex_str = data.hex().lower()
        if add_space:
            return " ".join(hex_str[i : i + 2] for i in range(0, len(hex_str), 2))
        return hex_str

    @staticmethod
    def hex_string_to_bytes(hex_string: str) -> Optional[bytes]:
        """
        Parse hex string to bytes.

        Equivalent to Java's hexStringToBytes(String)

        Args:
            hex_string: Hex string to parse

        Returns:
            Parsed bytes or None if invalid
        """
        if hex_string is None or hex_string == "":
            return None
        try:
            return HexUtils.decode_hex(hex_string)
        except ValueError:
            return None

    @staticmethod
    def char_to_byte(char: str) -> Optional[int]:
        """
        Convert single hex character to byte value.

        Equivalent to Java's charToByte(char)

        Args:
            char: Single hex character

        Returns:
            Byte value (0-15) or None if invalid
        """
        if not char or len(char) != 1:
            return None

        char = char.upper()
        if char in "0123456789":
            return int(char)
        elif char in "ABCDEF":
            return ord(char) - ord("A") + 10
        else:
            return None

    @staticmethod
    def bytes_to_hex_list(data: bytes) -> list:
        """
        Convert bytes to list of hex strings.

        Args:
            data: Byte data to convert

        Returns:
            List of hex strings (e.g., ["FF", "00", "AA"])
        """
        if not data:
            return []
        return [f"{byte:02X}" for byte in data]

    @staticmethod
    def hex_list_to_bytes(hex_list: list) -> Optional[bytes]:
        """
        Convert list of hex strings to bytes.

        Args:
            hex_list: List of hex strings

        Returns:
            Bytes or None if invalid
        """
        if not hex_list:
            return b""

        try:
            hex_string = "".join(hex_list)
            return HexUtils.decode_hex(hex_string)
        except Exception as e:
            SdkLogger.error(f"Failed to convert hex list to bytes: {e}")
            return None

    @staticmethod
    def is_valid_hex_string(hex_string: str) -> bool:
        """
        Check if string is valid hex.

        Args:
            hex_string: String to validate

        Returns:
            True if valid hex string, False otherwise
        """
        if not hex_string:
            return True  # Empty string is valid

        hex_string = hex_string.replace(" ", "").upper()

        # Check length is even
        if len(hex_string) % 2 != 0:
            return False

        # Check all characters are hex
        return all(c in "0123456789ABCDEF" for c in hex_string)
