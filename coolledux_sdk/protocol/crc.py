"""
CRC32 checksum implementation for CoolLEDux protocol.

Provides CRC32 calculation for data integrity verification using the CoolLEDux polynomial.
"""

from typing import List, Union
from .constants import ProtocolConstants
from ..core.logger import SdkLogger


class CRC32:
    """CRC32 checksum calculator using CoolLEDux polynomial."""

    @staticmethod
    def calculate(data: bytes) -> int:
        """
        Calculate CRC32 checksum using CoolLEDux algorithm.
        
        This implementation matches the Java reference implementation exactly.
        Uses MSB-first bit processing with the CoolLEDux polynomial.
        
        Args:
            data: Input bytes to calculate CRC32 for
            
        Returns:
            CRC32 checksum as 32-bit integer
        """
        CRC32_POLYNOMIAL = ProtocolConstants.CRC32_POLYNOMIAL
        crc32_code = ProtocolConstants.CRC32_INITIAL
        
        for byte in data:
            xbit = 0x80000000  # Start with MSB
            tmp = byte & 0xFF
            
            for _ in range(32):
                # Process CRC
                if (crc32_code & 0x80000000) != 0:
                    crc32_code = (crc32_code << 1) & 0xFFFFFFFF
                    crc32_code ^= CRC32_POLYNOMIAL
                else:
                    crc32_code = (crc32_code << 1) & 0xFFFFFFFF
                
                # Process input bit
                if (tmp & xbit) != 0:
                    crc32_code ^= CRC32_POLYNOMIAL
                
                xbit >>= 1
        
        return crc32_code & 0xFFFFFFFF  # ✅ No final XOR
    
    @staticmethod
    def to_bytes(crc32_value: int) -> bytes:
        """
        Convert CRC32 value to little-endian bytes.
        
        Args:
            crc32_value: CRC32 value as 32-bit integer
            
        Returns:
            4 bytes in little-endian format
        """
        return bytes([
            crc32_value & 0xFF,
            (crc32_value >> 8) & 0xFF,
            (crc32_value >> 16) & 0xFF,
            (crc32_value >> 24) & 0xFF
        ])

    @classmethod
    def calculate_hex_string(cls, data: Union[bytes, List[str]]) -> str:
        """
        Calculate CRC32 and return as hex string.

        Args:
            data: Bytes or list of hex strings

        Returns:
            CRC32 as 8-character hex string
        """
        # Convert hex list to bytes if necessary
        if isinstance(data, list):
            byte_data = bytearray()
            for hex_str in data:
                hex_str = hex_str.strip().upper()
                if len(hex_str) == 2:
                    byte_data.append(int(hex_str, 16))
            data = bytes(byte_data)
        
        crc = cls.calculate(data)
        return f"{crc:08X}"

    @classmethod
    def calculate_hex_list(cls, data: Union[bytes, List[str]]) -> List[str]:
        """
        Calculate CRC32 and return as list of hex strings.

        Args:
            data: Bytes or list of hex strings

        Returns:
            CRC32 as list of 4 hex strings [b0, b1, b2, b3] (little-endian)
        """
        # Convert hex list to bytes if necessary
        if isinstance(data, list):
            byte_data = bytearray()
            for hex_str in data:
                hex_str = hex_str.strip().upper()
                if len(hex_str) == 2:
                    byte_data.append(int(hex_str, 16))
            data = bytes(byte_data)
        
        crc = cls.calculate(data)
        return [
            f"{crc & 0xFF:02X}",
            f"{(crc >> 8) & 0xFF:02X}",
            f"{(crc >> 16) & 0xFF:02X}",
            f"{(crc >> 24) & 0xFF:02X}",
        ]

    @classmethod
    def verify(cls, data: Union[bytes, List[str]], expected_crc: int) -> bool:
        """
        Verify CRC32 checksum.

        Args:
            data: Bytes or list of hex strings
            expected_crc: Expected CRC32 value

        Returns:
            True if CRC matches, False otherwise
        """
        # Convert hex list to bytes if necessary
        if isinstance(data, list):
            byte_data = bytearray()
            for hex_str in data:
                hex_str = hex_str.strip().upper()
                if len(hex_str) == 2:
                    byte_data.append(int(hex_str, 16))
            data = bytes(byte_data)
        
        calculated = cls.calculate(data)
        return calculated == expected_crc

    @classmethod
    def verify_hex_string(cls, data: Union[bytes, List[str]], expected_crc: str) -> bool:
        """
        Verify CRC32 checksum from hex string.

        Args:
            data: Bytes or list of hex strings
            expected_crc: Expected CRC32 as hex string

        Returns:
            True if CRC matches, False otherwise
        """
        try:
            expected = int(expected_crc, 16)
            return cls.verify(data, expected)
        except ValueError:
            SdkLogger.error(f"Invalid CRC hex string: {expected_crc}")
            return False

    @classmethod
    def append_to_data(cls, data: List[str]) -> List[str]:
        """
        Calculate CRC32 and append to data.

        Args:
            data: List of hex strings

        Returns:
            Data with CRC32 appended
        """
        crc_list = cls.calculate_hex_list(data)
        return data + crc_list

    @classmethod
    def extract_and_verify(cls, data: List[str]) -> tuple:
        """
        Extract CRC32 from end of data and verify.

        Args:
            data: List of hex strings with CRC32 at end

        Returns:
            Tuple of (data_without_crc, is_valid)
        """
        if len(data) < 4:
            return data, False

        data_part = data[:-4]
        crc_part = data[-4:]

        # Reconstruct CRC value (little-endian)
        crc_value = (
            int(crc_part[0], 16)
            | (int(crc_part[1], 16) << 8)
            | (int(crc_part[2], 16) << 16)
            | (int(crc_part[3], 16) << 24)
        )

        is_valid = cls.verify(data_part, crc_value)
        return data_part, is_valid
