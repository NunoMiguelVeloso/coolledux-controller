"""
Data sender for CoolLEDux protocol.

Equivalent to SendDataUtils.java - Creates protocol commands for device control.
"""

from typing import List, Optional
from dataclasses import dataclass
from datetime import datetime
from ..utils.base_utils import BaseUtils
from ..core.logger import SdkLogger
from ..core.exceptions import ProtocolError
from .constants import ProtocolConstants
from .packet_builder import PacketBuilder, Packet
from .crc import CRC32
from .send_data_utils import SendDataUtils


@dataclass
class TimerSwitchItem:
    """Timer/schedule item."""

    hour: int
    minute: int
    is_on: bool
    repeat_days: int = 0


class DataSender:
    """Utilities for creating protocol commands."""

    # Device control commands

    @staticmethod
    def get_switch_data(is_on: bool) -> List[str]:
        """
        Create power on/off command.

        Equivalent to Java's getSwitchData(boolean)

        Args:
            is_on: True for power on, False for power off

        Returns:
            Command data as hex strings
        """
        packet = PacketBuilder.build_power_packet(is_on)
        return packet.to_hex_list()

    @staticmethod
    def get_set_brightness(brightness: int) -> List[str]:
        """
        Create brightness control command.

        Equivalent to Java's getSetBrightness(int)

        Args:
            brightness: Brightness level (0-255)

        Returns:
            Command data as hex strings
        """
        if not 0 <= brightness <= 255:
            raise ProtocolError(f"Invalid brightness: {brightness}")

        packet = PacketBuilder.build_brightness_packet(brightness)
        return packet.to_hex_list()

    @staticmethod
    def get_set_mirror(is_on: bool) -> List[str]:
        """
        Create mirror/flip command.

        Equivalent to Java's getSetMirror(boolean)

        Args:
            is_on: True to enable mirror, False to disable

        Returns:
            Command data as hex strings
        """
        flip_mode = ProtocolConstants.MIRROR_HORIZONTAL if is_on else ProtocolConstants.MIRROR_NONE
        packet = PacketBuilder.build_flip_packet(flip_mode)
        return packet.to_hex_list()

    @staticmethod
    def get_set_flip(flip_mode: int) -> List[str]:
        """
        Create flip mode command.

        Args:
            flip_mode: Flip mode (0=none, 1=horizontal, 2=vertical, 3=both)

        Returns:
            Command data as hex strings
        """
        packet = PacketBuilder.build_flip_packet(flip_mode)
        return packet.to_hex_list()

    # Password management

    @staticmethod
    def get_check_password_data(password: str) -> List[str]:
        """
        Create password verification command.

        Equivalent to Java's getCheckPasswordData(String)

        Args:
            password: Password to verify

        Returns:
            Command data as hex strings
        """
        packet = PacketBuilder.build_password_packet(password, is_verify=True)
        return packet.to_hex_list()

    @staticmethod
    def get_set_password_data(password: str) -> List[str]:
        """
        Create password set command.

        Equivalent to Java's getSetPasswordData(String)

        Args:
            password: New password to set

        Returns:
            Command data as hex strings
        """
        packet = PacketBuilder.build_password_packet(password, is_verify=False)
        return packet.to_hex_list()

    # Program management

    @staticmethod
    def get_data_result(program_data: List[str], program_id: int = 0) -> List[str]:
        """
        Create program data command.

        Equivalent to Java's getDataResult(Program, int, int)

        Args:
            program_data: Program data as hex strings
            program_id: Program ID

        Returns:
            Command data as hex strings
        """
        packet = PacketBuilder.build_program_packet(program_data, program_id)
        return packet.to_hex_list()

    @staticmethod
    def get_data_result_from_hex_list(program_data_hex: List[str], index: int = 0, count: int = 1, show_count: int = 1) -> List[str]:
        """
        Build the program start metadata packet from hex string list.
        
        Equivalent to Android's getStartDataForProgram(List<String>, int, int, int).
        
        Payload structure:
        [0x02][CRC32(4)][Length(4)][Index(1)][Count(1)][ShowCount(1)]
        
        IMPORTANT: CRC and Length are calculated over the hex string list representation,
        exactly as Android does.
        
        Args:
            program_data_hex: Original (uncompressed) program payload as List[str] (hex strings)
            index: Program index (default: 0)
            count: Program count (default: 1)
            show_count: Show count (default: 1)
            
        Returns:
            Start packet metadata as List[str] (hex strings)
        """
        from ..utils.base_utils import BaseUtils
        
        result: List[str] = []
        result.append("02")
        
        # Calculate CRC over the hex list (converted to bytes)
        # Android: result.addAll(CrcCode.getCrcCode(programData));
        # where CrcCode.getCrcCode() does:
        # byte[] data = BaseUtils.fromListStringToByteArray(inputData);
        # int crc32Code = CrcCode.getCrc32CheckCode2(data);
        program_data_bytes = BaseUtils.from_list_string_to_byte_array(program_data_hex)
        crc32_value = CRC32.calculate(program_data_bytes)
        result.extend(BaseUtils.get_hex_list_string_for_int_with_four_byte(crc32_value))
        
        # Length is the size of the hex list (number of hex strings), not bytes!
        # Android: result.addAll(SendDataUtils.getHexListStringForIntWithFourByte(programData));
        # where programData is List<String> and size() is the number of elements
        hex_list_length = len(program_data_hex)
        result.extend(BaseUtils.get_hex_list_string_for_int_with_four_byte(hex_list_length))
        
        # Add index, count, and show_count as single bytes
        # Android: result.add(SendDataUtils.getHexStringForIntWithOneByte(index));
        result.extend(BaseUtils.get_hex_list_string_for_int_with_one_byte(index))
        result.extend(BaseUtils.get_hex_list_string_for_int_with_one_byte(count))
        result.extend(BaseUtils.get_hex_list_string_for_int_with_one_byte(show_count))
        
        return result

    @staticmethod
    def get_data_result_bytes(program_data: bytes, index: int = 0, count: int = 1, show_count: int = 1) -> bytes:
        """
        Build the program start metadata packet (legacy method for bytes).
        
        DEPRECATED: Use get_data_result_from_hex_list() instead.
        
        Args:
            program_data: Original (uncompressed) program payload as bytes
            index: Program index (default: 0)
            count: Program count (default: 1)
            show_count: Show count (default: 1)
            
        Returns:
            Start packet metadata as bytes
        """
        # Convert bytes to hex string list and use the new method
        program_data_hex = [f"{b:02X}" for b in program_data]
        hex_result = DataSender.get_data_result_from_hex_list(program_data_hex, index, count, show_count)
        return BaseUtils.from_list_string_to_byte_array(hex_result)
    
    @staticmethod
    def get_data_packet_from_hex_list(compressed_data_hex: List[str], chunk_index: int, total_length: int) -> List[str]:
        """
        Get data packet for continuation transmission from hex string list.
        
        Equivalent to Android's getDataPacket(List<String>, String).
        
        Payload structure:
        [0x03][0x00][TotalLength(4)][ChunkIndex(2)][ChunkLength(2)][ChunkData...][Checksum]
        
        IMPORTANT: TotalLength and ChunkLength are the sizes of the hex string list,
        not raw bytes, to match Android implementation.
        
        Args:
            compressed_data_hex: LZSS-compressed program data as List[str] (hex strings)
            chunk_index: Index of this chunk (0-based)
            total_length: Full compressed program hex list length (number of hex strings, not bytes!)
            
        Returns:
            Data packet payload as List[str] (hex strings)
        """
        from ..utils.base_utils import BaseUtils
        
        if not 0 <= total_length <= 0xFFFFFFFF:
            raise ProtocolError(f"Invalid program length: {total_length}")
        if not 0 <= chunk_index <= 0xFFFF:
            raise ProtocolError(f"Chunk index out of range: {chunk_index}")
        
        # Chunk length is the number of hex strings in this chunk
        # Android: getHexListStringForIntWithTwo(((List)tempListString.get(i)).size())
        # where size() is the number of hex strings in the list
        chunk_length = len(compressed_data_hex)  # Number of hex strings, not bytes!
        
        if chunk_length > 0xFFFF:
            raise ProtocolError(f"Compressed chunk hex list too large: {chunk_length}")
        
        # Build metadata as hex strings
        metadata_hex: List[str] = []
        metadata_hex.append("00")
        metadata_hex.extend(BaseUtils.get_hex_list_string_for_int_with_four_byte(total_length))
        metadata_hex.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(chunk_index))
        metadata_hex.extend(BaseUtils.get_hex_list_string_for_int_with_two_byte(chunk_length))
        metadata_hex.extend(compressed_data_hex)
        
        # Calculate checksum over metadata bytes
        metadata_bytes = BaseUtils.from_list_string_to_byte_array(metadata_hex)
        checksum = DataSender._calculate_metadata_checksum(metadata_bytes)
        
        # Build final payload
        result: List[str] = []
        result.append("03")
        result.extend(metadata_hex)
        result.append(BaseUtils.get_hex_string_for_int(checksum))
        
        return result

    @staticmethod
    def get_data_packet_bytes(compressed_data: bytes, chunk_index: int, total_length: int) -> bytes:
        """
        Get data packet for continuation transmission (legacy method for bytes).
        
        DEPRECATED: Use get_data_packet_from_hex_list() instead.
        
        Args:
            compressed_data: LZSS-compressed program data as bytes
            chunk_index: Index of this chunk (0-based)
            total_length: Full compressed program hex list length (number of hex strings, not bytes!)
            
        Returns:
            Data packet payload as bytes
        """
        # Convert bytes to hex string list and use the new method
        compressed_data_hex = [f"{b:02X}" for b in compressed_data]
        hex_result = DataSender.get_data_packet_from_hex_list(compressed_data_hex, chunk_index, total_length)
        return BaseUtils.from_list_string_to_byte_array(hex_result)

    @staticmethod
    def _calculate_metadata_checksum(data: bytes) -> int:
        checksum = 0
        for value in data:
            checksum ^= value
        return checksum

    # Time management

    @staticmethod
    def get_synchronize_time() -> List[str]:
        """
        Create time synchronization command.

        Equivalent to Java's getSynchronizeTime()

        Returns:
            Command data as hex strings
        """
        now = datetime.now()
        packet = PacketBuilder.build_time_packet(now.hour, now.minute, now.second)
        return packet.to_hex_list()

    @staticmethod
    def get_set_time(hour: int, minute: int, second: int) -> List[str]:
        """
        Create time set command.

        Args:
            hour: Hour (0-23)
            minute: Minute (0-59)
            second: Second (0-59)

        Returns:
            Command data as hex strings
        """
        packet = PacketBuilder.build_time_packet(hour, minute, second)
        return packet.to_hex_list()

    # Timer/Schedule

    @staticmethod
    def set_timer_switch(items: List[TimerSwitchItem]) -> List[str]:
        """
        Create timer/schedule command.

        Equivalent to Java's setTimerSwitch(List<TimerSwitchItem>)

        Args:
            items: List of timer items

        Returns:
            Command data as hex strings
        """
        if not items:
            raise ProtocolError("No timer items provided")

        if len(items) > 10:
            raise ProtocolError("Too many timer items (max 10)")

        data = [f"{len(items):02X}"]  # Number of items

        for item in items:
            packet = PacketBuilder.build_timer_packet(
                item.hour, item.minute, item.is_on, item.repeat_days
            )
            # Extract just the data part (skip command byte)
            data.extend(packet.data)

        return data

    @staticmethod
    def add_timer_switch(
        hour: int, minute: int, is_on: bool, repeat_days: int = 0
    ) -> List[str]:
        """
        Create single timer item command.

        Args:
            hour: Hour (0-23)
            minute: Minute (0-59)
            is_on: True for power on, False for power off
            repeat_days: Bitmask for repeat days

        Returns:
            Command data as hex strings
        """
        packet = PacketBuilder.build_timer_packet(hour, minute, is_on, repeat_days)
        return packet.to_hex_list()

    # Device information

    @staticmethod
    def get_device_info() -> List[str]:
        """
        Create device info request command.

        Equivalent to Java's getDeviceInfo()

        Returns:
            Command data as hex strings
        """
        packet = PacketBuilder.build_info_request_packet()
        return packet.to_hex_list()

    # Device reset

    @staticmethod
    def get_reset_device() -> List[str]:
        """
        Create device reset command.

        Returns:
            Command data as hex strings
        """
        packet = PacketBuilder.build_reset_packet()
        return packet.to_hex_list()

    # OTA Update

    @staticmethod
    def get_start_ota_update(firmware_data: List[str]) -> List[str]:
        """
        Create OTA update start command.

        Equivalent to Java's getStartOtaUpdate(List<String>)

        Args:
            firmware_data: Firmware data as hex strings

        Returns:
            Command data as hex strings
        """
        if not firmware_data:
            raise ProtocolError("No firmware data provided")

        if len(firmware_data) > ProtocolConstants.MAX_PROGRAM_SIZE:
            raise ProtocolError(f"Firmware too large: {len(firmware_data)} bytes")

        # Build OTA command
        data = BaseUtils.get_hex_list_string_for_int_with_four_byte(len(firmware_data))
        data.extend(firmware_data)

        packet = PacketBuilder.build_command_packet(ProtocolConstants.CMD_OTA, data)
        return packet.to_hex_list()

    @staticmethod
    def get_ota_chunk(chunk_data: List[str], chunk_index: int) -> List[str]:
        """
        Create OTA chunk command.

        Args:
            chunk_data: Chunk data as hex strings
            chunk_index: Chunk index

        Returns:
            Command data as hex strings
        """
        if len(chunk_data) > ProtocolConstants.OTA_CHUNK_SIZE:
            raise ProtocolError(f"Chunk too large: {len(chunk_data)} bytes")

        data = BaseUtils.get_hex_list_string_for_int_with_two_byte(chunk_index)
        data.extend(chunk_data)

        packet = PacketBuilder.build_command_packet(ProtocolConstants.CMD_OTA, data)
        return packet.to_hex_list()

    # Utility methods

    @staticmethod
    def create_command_packet(command: int, data: Optional[List[str]] = None) -> List[str]:
        """
        Create a generic command packet.

        Args:
            command: Command code
            data: Optional command data

        Returns:
            Command data as hex strings
        """
        if data is None:
            data = []

        packet = PacketBuilder.build_command_packet(command, data)
        return packet.to_hex_list()

    @staticmethod
    def parse_response(response_data: List[str]) -> dict:
        """
        Parse device response.

        Args:
            response_data: Response data as hex strings

        Returns:
            Dictionary with parsed response
        """
        if not response_data:
            return {"success": False, "error": "Empty response"}

        try:
            command = int(response_data[0], 16)
            status = int(response_data[1], 16) if len(response_data) > 1 else 0

            return {
                "success": status == ProtocolConstants.RESPONSE_SUCCESS,
                "command": command,
                "status": status,
                "data": response_data[2:] if len(response_data) > 2 else [],
            }

        except (ValueError, IndexError) as e:
            SdkLogger.error(f"Failed to parse response: {e}")
            return {"success": False, "error": str(e)}

    @staticmethod
    def get_command_name(command: int) -> str:
        """
        Get human-readable command name.

        Args:
            command: Command code

        Returns:
            Command name
        """
        command_names = {
            ProtocolConstants.CMD_POWER: "Power",
            ProtocolConstants.CMD_BRIGHTNESS: "Brightness",
            ProtocolConstants.CMD_FLIP: "Flip",
            ProtocolConstants.CMD_PROGRAM: "Program",
            ProtocolConstants.CMD_PASSWORD: "Password",
            ProtocolConstants.CMD_TIME: "Time",
            ProtocolConstants.CMD_TIMER: "Timer",
            ProtocolConstants.CMD_OTA: "OTA",
            ProtocolConstants.CMD_INFO: "Info",
            ProtocolConstants.CMD_RESET: "Reset",
        }
        return command_names.get(command, f"Unknown (0x{command:02X})")
