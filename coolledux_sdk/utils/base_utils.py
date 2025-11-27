"""
Base utilities for CoolLEDux SDK.

Equivalent to BaseUtils.java - Core data conversion utilities.
"""

from typing import List, Optional
from .hex_utils import HexUtils
from ..core.logger import SdkLogger


class BaseUtils:
    """Core data conversion utilities."""

    @staticmethod
    def from_list_string_to_byte_array(hex_list: List[str]) -> bytes:
        """
        Convert list of hex strings to byte array.

        Equivalent to Java's fromListStringToByteArray(List<String>)

        Args:
            hex_list: List of hex strings (e.g., ["FF", "00", "AA"])

        Returns:
            Byte array

        Note:
            Java version would throw NumberFormatException on invalid hex strings.
            This Python version returns empty bytes on error for robustness.
            Java version would throw NPE if hex_list is null (bug in original code).
        """
        # Java creates array first, then checks if list is not null and size > 0
        # Note: Java will throw NPE if hex_list is null when accessing size()
        # Python handles null safely
        if hex_list is None:
            return b""
        
        result = bytearray(len(hex_list))
        if hex_list and len(hex_list) > 0:
            for i, hex_str in enumerate(hex_list):
                try:
                    int_val = int(hex_str, 16)
                    result[i] = int_val & 0xFF
                except ValueError:
                    # Java would throw NumberFormatException here
                    # Python returns empty bytes for robustness
                    SdkLogger.error(f"Failed to parse hex string: {hex_str}")
                    return b""
        return bytes(result)

    @staticmethod
    def byte_array_to_hex_string(data: bytes) -> str:
        """
        Convert byte array to hex string.

        Equivalent to Java's byteArrayToHexString(byte[])

        Args:
            data: Byte array

        Returns:
            Hex string representation
        """
        return HexUtils.encode_hex(data)

    @staticmethod
    def bytes_to_hex_string(data: bytes) -> Optional[str]:
        """
        Convert bytes to hex string.

        Equivalent to Java's bytesToHexString(byte[])

        Args:
            data: Byte data

        Returns:
            Hex string or None if invalid
        """
        if data is None or len(data) == 0:
            return None
        # Java uses Integer.toHexString which returns lowercase
        return data.hex().lower()

    @staticmethod
    def hex_string_to_bytes(hex_string: str) -> Optional[bytes]:
        """
        Convert hex string to bytes.

        Equivalent to Java's hexStringToBytes(String)

        Args:
            hex_string: Hex string

        Returns:
            Bytes or None if invalid
        """
        if hex_string is None or hex_string == "":
            return None
        try:
            return HexUtils.decode_hex(hex_string)
        except ValueError:
            return None

    @staticmethod
    def get_hex_string_for_int(value: int) -> str:
        """
        Convert integer to hex string.

        Equivalent to Java's getHexStringForInt(int)

        Args:
            value: Integer value

        Returns:
            Hex string (e.g., "ff" for 255) - lowercase to match Integer.toHexString
        """
        # Java uses Integer.toHexString which returns lowercase
        hex_str = f"{value:x}"
        if len(hex_str) == 1:
            return "0" + hex_str
        elif len(hex_str) == 2:
            return hex_str
        # Java returns hex string as-is if length > 2 (no padding)
        return hex_str

    @staticmethod
    def get_hex_list_string_for_int(value: int) -> List[str]:
        """
        Convert integer to list with single hex string.

        Equivalent to Java's getHexListStringForInt(int)

        Args:
            value: Integer value

        Returns:
            List with single hex string (only handles 1-2 char hex strings)
        """
        # Java uses Integer.toHexString which returns lowercase
        hex_str = f"{value:x}"
        if len(hex_str) == 1:
            return ["0" + hex_str]
        elif len(hex_str) == 2:
            return [hex_str]
        # Java only handles 1-2 char hex strings, longer strings are not added
        return []

    @staticmethod
    def get_hex_list_string_for_int_with_one_byte(value: int) -> List[str]:
        """
        Convert integer to list with single hex string (one byte).

        Equivalent to Java's getHexListStringForWithOneByte(int)

        Args:
            value: Integer value (0-255)

        Returns:
            List with single hex string (e.g., ["ff"] for 255) - lowercase to match Integer.toHexString
        """
        # Java uses Integer.toHexString which returns lowercase
        hex_str = f"{value:x}"
        if len(hex_str) == 1:
            return ["0" + hex_str]
        elif len(hex_str) == 2:
            return [hex_str]
        # Java only handles 1-2 char hex strings, longer strings are not added
        return []

    @staticmethod
    def get_hex_list_string_for_int_with_two_byte(value: int) -> List[str]:
        """
        Convert integer to list of two hex strings (16-bit).

        Equivalent to Java's getHexListStringForIntWithTwoByte(int)

        Args:
            value: Integer value

        Returns:
            List of two hex strings [high, low]
        """
        # Java converts to hex string first using Integer.toHexString (lowercase)
        # Java only handles 1-4 char strings, no handling for >4 chars
        hex_str = f"{value:x}"  # lowercase to match Integer.toHexString
        if len(hex_str) == 1:
            return ["00", "0" + hex_str]
        elif len(hex_str) == 2:
            return ["00", hex_str]
        elif len(hex_str) == 3:
            return ["0" + hex_str[0], hex_str[1:]]
        elif len(hex_str) == 4:
            return [hex_str[0:2], hex_str[2:]]
        else:
            # Java doesn't handle >4 chars - returns empty list (falls through)
            return []

    @staticmethod
    def get_hex_list_string_for_int_with_four_byte(value: int) -> List[str]:
        """
        Convert integer to list of four hex strings (32-bit).

        Equivalent to Java's getHexListStringForIntWithFourByte(int)

        Args:
            value: Integer value

        Returns:
            List of four hex strings [b3, b2, b1, b0]
        """
        # Java converts to hex string first using Integer.toHexString (lowercase)
        # Java only handles 1-8 char strings, no handling for >8 chars
        hex_str = f"{value:x}"  # lowercase to match Integer.toHexString
        if len(hex_str) == 1:
            return ["00", "00", "00", "0" + hex_str]
        elif len(hex_str) == 2:
            return ["00", "00", "00", hex_str]
        elif len(hex_str) == 3:
            return ["00", "00", "0" + hex_str[0], hex_str[1:]]
        elif len(hex_str) == 4:
            return ["00", "00", hex_str[0:2], hex_str[2:]]
        elif len(hex_str) == 5:
            return ["00", "0" + hex_str[0], hex_str[1:3], hex_str[3:]]
        elif len(hex_str) == 6:
            return ["00", hex_str[0:2], hex_str[2:4], hex_str[4:]]
        elif len(hex_str) == 7:
            return ["0" + hex_str[0], hex_str[1:3], hex_str[3:5], hex_str[5:]]
        elif len(hex_str) == 8:
            return [hex_str[0:2], hex_str[2:4], hex_str[4:6], hex_str[6:]]
        else:
            # Java doesn't handle >8 chars - returns empty list (falls through)
            return []

    @staticmethod
    def get_data_string_length(data_list: List[str]) -> List[str]:
        """
        Get length of data as hex string list.

        Equivalent to Java's getDataStringLength(List<String>)

        Args:
            data_list: List of hex strings

        Returns:
            Length as two-byte hex list
        """
        # Java checks for null first and returns ["00", "00"] if null
        if data_list is None:
            return ["00", "00"]
        
        length = len(data_list)
        # Java uses Integer.toHexString which returns lowercase
        hex_str = f"{length:x}"
        if len(hex_str) == 1:
            return ["00", "0" + hex_str]
        elif len(hex_str) == 2:
            return ["00", hex_str]
        elif len(hex_str) == 3:
            return ["0" + hex_str[0], hex_str[1:]]
        elif len(hex_str) == 4:
            return [hex_str[0:2], hex_str[2:]]
        else:
            # Java doesn't handle >4 chars - but this shouldn't happen for list size
            # Fall back to two-byte representation
            return BaseUtils.get_hex_list_string_for_int_with_two_byte(length)

    @staticmethod
    def recover_data(data_list: List[str]) -> List[str]:
        """
        Recover/reconstruct data from list.

        Equivalent to Java's recoverData(List<String>)

        Args:
            data_list: List of hex strings

        Returns:
            Recovered data list
        """
        # Java initializes targetData as empty list first
        target_data = []
        
        # Java checks: data.size() > 2 && first == 1 && last == 3
        if data_list and len(data_list) > 2:
            try:
                first_val = int(data_list[0], 16)
                last_val = int(data_list[-1], 16)
                if first_val == 1 and last_val == 3:
                    target_data = data_list[1:-1]
            except (ValueError, IndexError):
                pass  # target_data remains empty
        
        result = []
        i = 0
        while i < len(target_data):
            try:
                val = int(target_data[i], 16)
                if val != 2:
                    result.append(target_data[i])
                    i += 1  # Move to next element
                    continue
                # val == 2 (escape sequence)
                # Java: if (i + 1 >= targetData.size()) continue;
                if i + 1 >= len(target_data):
                    i += 1  # Skip this element, move to next
                    continue
                # Process escape sequence: XOR next value with 4
                temp_val = int(target_data[i + 1], 16) ^ 4
                result.append(BaseUtils.get_hex_string_for_int(temp_val))
                i += 2  # Skip both 0x02 and the escaped value
            except (ValueError, IndexError):
                result.append(target_data[i])
                i += 1

        # Java: returns result from index 2 onwards
        final_result = []
        for i in range(2, len(result)):
            final_result.append(result[i])
        return final_result

    @staticmethod
    def hex_list_to_bytes(hex_list: List[str]) -> bytes:
        """
        Convert list of hex strings to bytes.

        Args:
            hex_list: List of hex strings

        Returns:
            Byte array
        """
        return BaseUtils.from_list_string_to_byte_array(hex_list)

    @staticmethod
    def bytes_to_hex_list(data: bytes) -> List[str]:
        """
        Convert bytes to list of hex strings.

        Args:
            data: Byte array

        Returns:
            List of hex strings
        """
        return HexUtils.bytes_to_hex_list(data)

    @staticmethod
    def int_to_bytes(value: int, num_bytes: int = 1) -> bytes:
        """
        Convert integer to bytes.

        Args:
            value: Integer value
            num_bytes: Number of bytes (1, 2, or 4)

        Returns:
            Byte representation
        """
        if num_bytes == 1:
            return bytes([value & 0xFF])
        elif num_bytes == 2:
            return bytes([(value >> 8) & 0xFF, value & 0xFF])
        elif num_bytes == 4:
            return bytes([
                (value >> 24) & 0xFF,
                (value >> 16) & 0xFF,
                (value >> 8) & 0xFF,
                value & 0xFF,
            ])
        else:
            raise ValueError(f"Unsupported number of bytes: {num_bytes}")

    @staticmethod
    def bytes_to_int(data: bytes, big_endian: bool = True) -> int:
        """
        Convert bytes to integer.

        Args:
            data: Byte data
            big_endian: Whether to use big-endian byte order

        Returns:
            Integer value
        """
        if not data:
            return 0
        return int.from_bytes(data, byteorder="big" if big_endian else "little")
