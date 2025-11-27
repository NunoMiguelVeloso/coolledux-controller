"""
Packet builder for CoolLEDux protocol.

Constructs protocol packets with proper headers, footers, and checksums.
"""

from typing import List, Optional
from dataclasses import dataclass
from .constants import ProtocolConstants
from .crc import CRC32
from ..utils.base_utils import BaseUtils
from ..core.logger import SdkLogger
from ..core.exceptions import ProtocolError


@dataclass
class Packet:
    """Protocol packet structure."""

    command: int  # Command code
    data: List[str]  # Payload data as hex strings
    crc: Optional[List[str]] = None  # CRC32 checksum
    raw: Optional[bytes] = None  # Raw packet bytes

    def to_bytes(self) -> bytes:
        """Convert packet to bytes."""
        if self.raw:
            return self.raw
        # Build packet: header + command + length + data + crc + footer
        packet_data = [f"{self.command:02X}"] + self.data
        if self.crc:
            packet_data.extend(self.crc)
        return BaseUtils.from_list_string_to_byte_array(packet_data)

    def to_hex_list(self) -> List[str]:
        """Convert packet to hex list."""
        packet_data = [f"{self.command:02X}"] + self.data
        if self.crc:
            packet_data.extend(self.crc)
        return packet_data


class PacketBuilder:
    """Builder for CoolLEDux protocol packets."""

    @staticmethod
    def build_command_packet(
        command: int, data: Optional[List[str]] = None, include_crc: bool = True
    ) -> Packet:
        """
        Build a command packet.

        Args:
            command: Command code
            data: Optional payload data as hex strings
            include_crc: Whether to include CRC32 checksum

        Returns:
            Packet object
        """
        if data is None:
            data = []

        # Validate command
        if not 0 <= command <= 0xFF:
            raise ProtocolError(f"Invalid command code: {command}")

        # Validate data
        if len(data) > ProtocolConstants.MAX_PACKET_SIZE:
            raise ProtocolError(f"Data too large: {len(data)} bytes")

        # Calculate CRC if requested
        crc = None
        if include_crc:
            crc_data = [f"{command:02X}"] + data
            crc = CRC32.calculate_hex_list(crc_data)

        packet = Packet(command=command, data=data, crc=crc)
        SdkLogger.debug(f"Built command packet: cmd=0x{command:02X}, data_len={len(data)}")
        return packet

    @staticmethod
    def build_power_packet(is_on: bool) -> Packet:
        """
        Build power on/off packet.

        Args:
            is_on: True for power on, False for power off

        Returns:
            Packet object
        """
        data = ["01" if is_on else "00"]
        return PacketBuilder.build_command_packet(ProtocolConstants.CMD_POWER, data)

    @staticmethod
    def build_brightness_packet(brightness: int) -> Packet:
        """
        Build brightness control packet.

        Args:
            brightness: Brightness level (0-255)

        Returns:
            Packet object
        """
        if not 0 <= brightness <= 255:
            raise ProtocolError(f"Invalid brightness: {brightness}")

        data = [f"{brightness:02X}"]
        return PacketBuilder.build_command_packet(ProtocolConstants.CMD_BRIGHTNESS, data)

    @staticmethod
    def build_flip_packet(flip_mode: int) -> Packet:
        """
        Build flip/mirror packet.

        Args:
            flip_mode: Flip mode (0=none, 1=horizontal, 2=vertical, 3=both)

        Returns:
            Packet object
        """
        if not 0 <= flip_mode <= 3:
            raise ProtocolError(f"Invalid flip mode: {flip_mode}")

        data = [f"{flip_mode:02X}"]
        return PacketBuilder.build_command_packet(ProtocolConstants.CMD_FLIP, data)

    @staticmethod
    def build_program_packet(program_data: List[str], program_id: int = 0) -> Packet:
        """
        Build program data packet.

        Args:
            program_data: Program data as hex strings
            program_id: Program ID

        Returns:
            Packet object
        """
        # Add program ID to data
        data = [f"{program_id:02X}"] + program_data
        return PacketBuilder.build_command_packet(ProtocolConstants.CMD_PROGRAM, data)

    @staticmethod
    def build_password_packet(password: str, is_verify: bool = True) -> Packet:
        """
        Build password packet.

        Args:
            password: Password string
            is_verify: True for verify, False for set

        Returns:
            Packet object
        """
        if not ProtocolConstants.PASSWORD_MIN_LENGTH <= len(password) <= ProtocolConstants.PASSWORD_MAX_LENGTH:
            raise ProtocolError(
                f"Password length must be {ProtocolConstants.PASSWORD_MIN_LENGTH}-{ProtocolConstants.PASSWORD_MAX_LENGTH}"
            )

        # Convert password to hex
        password_hex = password.encode("utf-8").hex().upper()
        password_data = [password_hex[i : i + 2] for i in range(0, len(password_hex), 2)]

        # Add operation type
        data = ["01" if is_verify else "00"] + password_data
        return PacketBuilder.build_command_packet(ProtocolConstants.CMD_PASSWORD, data)

    @staticmethod
    def build_time_packet(hour: int, minute: int, second: int) -> Packet:
        """
        Build time synchronization packet.

        Args:
            hour: Hour (0-23)
            minute: Minute (0-59)
            second: Second (0-59)

        Returns:
            Packet object
        """
        if not (0 <= hour <= 23 and 0 <= minute <= 59 and 0 <= second <= 59):
            raise ProtocolError(f"Invalid time: {hour}:{minute}:{second}")

        data = [f"{hour:02X}", f"{minute:02X}", f"{second:02X}"]
        return PacketBuilder.build_command_packet(ProtocolConstants.CMD_TIME, data)

    @staticmethod
    def build_timer_packet(
        hour: int, minute: int, is_on: bool, repeat_days: int = 0
    ) -> Packet:
        """
        Build timer/schedule packet.

        Args:
            hour: Hour (0-23)
            minute: Minute (0-59)
            is_on: True for power on, False for power off
            repeat_days: Bitmask for repeat days

        Returns:
            Packet object
        """
        if not (0 <= hour <= 23 and 0 <= minute <= 59):
            raise ProtocolError(f"Invalid time: {hour}:{minute}")

        data = [
            f"{hour:02X}",
            f"{minute:02X}",
            "01" if is_on else "00",
            f"{repeat_days:02X}",
        ]
        return PacketBuilder.build_command_packet(ProtocolConstants.CMD_TIMER, data)

    @staticmethod
    def build_info_request_packet() -> Packet:
        """
        Build device info request packet.

        Returns:
            Packet object
        """
        return PacketBuilder.build_command_packet(ProtocolConstants.CMD_INFO, [])

    @staticmethod
    def build_reset_packet() -> Packet:
        """
        Build device reset packet.

        Returns:
            Packet object
        """
        return PacketBuilder.build_command_packet(ProtocolConstants.CMD_RESET, [])

    @staticmethod
    def parse_packet(data: bytes) -> Optional[Packet]:
        """
        Parse received packet.

        Args:
            data: Raw packet bytes

        Returns:
            Packet object or None if invalid
        """
        if len(data) < ProtocolConstants.MIN_PACKET_SIZE:
            SdkLogger.warning(f"Packet too short: {len(data)} bytes")
            return None

        try:
            # Extract command
            command = data[0]

            # Extract length (2 bytes, big-endian)
            length = (data[1] << 8) | data[2]

            # Extract payload
            payload_start = 3
            payload_end = payload_start + length
            payload = data[payload_start:payload_end]

            # Extract CRC (last 4 bytes)
            crc_start = payload_end
            crc_end = crc_start + 4
            crc_data = data[crc_start:crc_end]

            # Convert to hex lists
            payload_hex = [f"{b:02X}" for b in payload]
            crc_hex = [f"{b:02X}" for b in crc_data]

            # Verify CRC
            expected_crc = (
                (crc_data[0] << 24)
                | (crc_data[1] << 16)
                | (crc_data[2] << 8)
                | crc_data[3]
            )
            calculated_crc = CRC32.calculate([f"{command:02X}"] + payload_hex)

            if calculated_crc != expected_crc:
                SdkLogger.warning(
                    f"CRC mismatch: expected {expected_crc:08X}, got {calculated_crc:08X}"
                )

            packet = Packet(command=command, data=payload_hex, crc=crc_hex, raw=data)
            SdkLogger.debug(f"Parsed packet: cmd=0x{command:02X}, data_len={len(payload_hex)}")
            return packet

        except Exception as e:
            SdkLogger.error(f"Failed to parse packet: {e}")
            return None

    @staticmethod
    def add_packet_framing(data: bytes,
                          command_type: int = None,
                          command_subtype: int = None) -> bytes:
        """
        Add packet framing with correct header format.
        
        Packet structure:
        [0x52][0x52][Type][Subtype][Length_L][Length_H][Data...]
        
        Args:
            data: Payload data as bytes
            command_type: Command type (default: 0x00 for program)
            command_subtype: Command subtype (default: 0x01 for data transmission)
            
        Returns:
            Complete packet with framing as bytes
        """
        # Use defaults if not provided
        if command_type is None:
            command_type = ProtocolConstants.COMMAND_TYPE_PROGRAM
        if command_subtype is None:
            command_subtype = ProtocolConstants.COMMAND_SUBTYPE_DATA_TRANSMISSION
        
        # ✅ 2-byte header
        header = ProtocolConstants.PACKET_HEADER  # bytes([0x52, 0x52])
        
        # ✅ Command type and subtype
        cmd_type = bytes([command_type])
        cmd_subtype = bytes([command_subtype])
        
        # ✅ Little-endian length (LSB first, MSB second)
        length = len(data)
        length_bytes = bytes([
            length & 0xFF,           # LSB
            (length >> 8) & 0xFF     # MSB
        ])
        
        # ✅ No footer byte
        return header + cmd_type + cmd_subtype + length_bytes + data
        # Result: [0x52][0x52][Type][Subtype][Length_L][Length_H][Data...]

    @staticmethod
    def add_packet_framing_hex(data: List[str]) -> List[str]:
        """
        Add packet framing (header and footer) - legacy hex list version.

        Args:
            data: Packet data as hex strings

        Returns:
            Framed packet data
        """
        # Add length
        length = len(data)
        length_high = (length >> 8) & 0xFF
        length_low = length & 0xFF

        # Build framed packet
        framed = [
            f"{ProtocolConstants.PACKET_HEADER:02X}",
            f"{length_high:02X}",
            f"{length_low:02X}",
        ] + data

        return framed

    @staticmethod
    def remove_packet_framing(data: List[str]) -> Optional[List[str]]:
        """
        Remove packet framing.

        Args:
            data: Framed packet data as hex strings

        Returns:
            Unframed packet data or None if invalid
        """
        if len(data) < 3:
            return None

        # Check header
        if data[0] != f"{ProtocolConstants.PACKET_HEADER:02X}":
            return None

        # Extract length
        try:
            length_high = int(data[1], 16)
            length_low = int(data[2], 16)
            length = (length_high << 8) | length_low

            # Extract payload
            payload = data[3 : 3 + length]

            if len(payload) != length:
                return None

            return payload
        except (ValueError, IndexError):
            return None
