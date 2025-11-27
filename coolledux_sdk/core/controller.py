"""
Main CoolLEDux Controller - Equivalent to Jotus.java

Manages device connection, program lifecycle, and communication.
"""

import asyncio
from typing import Callable, List, Optional, Dict
from enum import Enum
from dataclasses import dataclass, field
from datetime import datetime
from .logger import SdkLogger
from .types import (
    ActionResponse,
    DeviceInfo,
    DeviceAddress,
    DataCallback,
    ResponseCallback,
)
from .exceptions import ConnectionError, ProtocolError, DeviceError
from ..communication.transport import Transport
from ..communication.bluetooth_handler import BluetoothHandler
from ..protocol.data_sender import DataSender, TimerSwitchItem
from ..protocol.send_data_utils import SendDataUtils
from ..protocol.response_parser import ResponseParser, ProgramSendingState
from ..protocol.data_creator import DataCreator
from ..protocol.image_utils import LZSSCompressor
from ..protocol.constants import ProtocolConstants
from ..protocol.crc import CRC32
from ..utils.base_utils import BaseUtils
from ..models.programs import Program, ProgramType, GraffitiProgram, AnimationProgram, TextProgram, MixedProgram
from ..models.responses import ActionResponse as ActionResponseModel


class DeviceState(Enum):
    """Device connection state."""

    DISCONNECTED = 0
    CONNECTING = 1
    CONNECTED = 2
    DISCONNECTING = 3
    ERROR = 4


@dataclass
class ProgramSession:
    """Program upload session."""

    programs: List[Program] = field(default_factory=list)
    current_index: int = 0
    total_size: int = 0
    is_active: bool = False
    start_time: Optional[datetime] = None
    state: ProgramSendingState = ProgramSendingState.IDLE
    retry_count: int = 0
    max_retries: int = 3
    current_packet_index: int = 0
    total_packets: int = 0


class CoolLEDuxController:
    """
    Main controller for CoolLEDux LED display devices.

    Manages device connection, program management, and communication.
    """

    def __init__(self, transport: Optional[Transport] = None):
        """
        Initialize the controller.

        Args:
            transport: Transport layer (defaults to BluetoothHandler)
        """
        self._transport = transport or BluetoothHandler()
        self._device_address: Optional[DeviceAddress] = None
        self._state = DeviceState.DISCONNECTED
        self._columns: int = 0
        self._rows: int = 0
        self._send_data_callback: Optional[DataCallback] = None
        self._response_callback: Optional[ResponseCallback] = None
        self._lock = asyncio.Lock()
        self._program_session = ProgramSession()
        self._pending_responses: Dict[int, asyncio.Future] = {}
        self._packet_counter = 0
        self._device_info: Optional[DeviceInfo] = None

        # Set transport callbacks
        self._transport.set_data_callback(self._on_data_received)
        self._transport.set_error_callback(self._on_transport_error)

        SdkLogger.debug("CoolLEDuxController initialized")

    def set_device_dimensions(self, columns: int, rows: int) -> None:
        """
        Set the display dimensions of the device.

        Args:
            columns: Number of columns in the display
            rows: Number of rows in the display
        """
        if columns <= 0 or rows <= 0:
            raise ValueError("Columns and rows must be positive integers")
        self._columns = columns
        self._rows = rows
        SdkLogger.info(f"Device dimensions set to {columns}x{rows}")

    async def connect(self, device_address: DeviceAddress) -> bool:
        """
        Connect to a CoolLEDux device.

        Args:
            device_address: Bluetooth address of the device

        Returns:
            True if connection successful, False otherwise

        Raises:
            ConnectionError: If connection fails
        """
        async with self._lock:
            try:
                if self._state == DeviceState.CONNECTED:
                    SdkLogger.warning("Already connected to device")
                    return True

                self._state = DeviceState.CONNECTING
                self._device_address = device_address
                SdkLogger.info(f"Connecting to device: {device_address}")

                # Connect transport
                if not await self._transport.connect(device_address):
                    self._state = DeviceState.ERROR
                    raise ConnectionError(f"Transport connection failed")

                self._state = DeviceState.CONNECTED
                SdkLogger.info("Connected successfully")

                # Get device info
                await self.get_device_info()

                return True

            except Exception as e:
                self._state = DeviceState.ERROR
                SdkLogger.error(f"Connection failed: {e}")
                raise ConnectionError(f"Failed to connect to {device_address}") from e

    async def disconnect(self) -> None:
        """Disconnect from the device."""
        async with self._lock:
            if self._state == DeviceState.DISCONNECTED:
                return

            try:
                self._state = DeviceState.DISCONNECTING
                SdkLogger.info("Disconnecting from device")
                await self._transport.disconnect()
                self._state = DeviceState.DISCONNECTED
                self._device_address = None
                SdkLogger.info("Disconnected")

            except Exception as e:
                self._state = DeviceState.ERROR
                SdkLogger.error(f"Error during disconnect: {e}")

    async def turn_on(self) -> bool:
        """
        Turn on the device.

        Returns:
            True if successful, False otherwise
        """
        if not self._is_connected():
            raise ConnectionError("Device not connected")

        SdkLogger.info("Turning device on")
        data = DataSender.get_switch_data(True)
        return await self._send_command(data)

    async def turn_off(self) -> bool:
        """
        Turn off the device.

        Returns:
            True if successful, False otherwise
        """
        if not self._is_connected():
            raise ConnectionError("Device not connected")

        SdkLogger.info("Turning device off")
        data = DataSender.get_switch_data(False)
        return await self._send_command(data)

    async def set_brightness(self, value: int) -> bool:
        """
        Set device brightness.

        Args:
            value: Brightness value (0-255)

        Returns:
            True if successful, False otherwise
        """
        if not self._is_connected():
            raise ConnectionError("Device not connected")
        if not 0 <= value <= 255:
            raise ValueError("Brightness must be between 0 and 255")

        SdkLogger.info(f"Setting brightness to {value}")
        data = DataSender.get_set_brightness(value)
        return await self._send_command(data)

    async def set_flip(self, flip_mode: int) -> bool:
        """
        Set flip/mirror mode.

        Args:
            flip_mode: Flip mode (0=none, 1=horizontal, 2=vertical, 3=both)

        Returns:
            True if successful, False otherwise
        """
        if not self._is_connected():
            raise ConnectionError("Device not connected")

        SdkLogger.info(f"Setting flip mode to {flip_mode}")
        data = DataSender.get_set_flip(flip_mode)
        return await self._send_command(data)

    async def verify_password(self, password: str) -> bool:
        """
        Verify device password.

        Args:
            password: Password to verify

        Returns:
            True if password is correct, False otherwise
        """
        if not self._is_connected():
            raise ConnectionError("Device not connected")

        SdkLogger.info("Verifying password")
        data = DataSender.get_check_password_data(password)
        return await self._send_command(data)

    async def set_password(self, password: str) -> bool:
        """
        Set device password.

        Args:
            password: New password to set

        Returns:
            True if successful, False otherwise
        """
        if not self._is_connected():
            raise ConnectionError("Device not connected")

        SdkLogger.info("Setting new password")
        data = DataSender.get_set_password_data(password)
        return await self._send_command(data)

    async def get_device_info(self) -> Optional[DeviceInfo]:
        """
        Get device information.

        Returns:
            DeviceInfo object or None if not available
        """
        if not self._is_connected():
            raise ConnectionError("Device not connected")

        SdkLogger.info("Retrieving device information")
        data = DataSender.get_device_info()
        result = await self._send_command(data)

        if result and self._device_info:
            return self._device_info

        return None

    async def synchronize_time(self) -> bool:
        """
        Synchronize device time with current time.

        Returns:
            True if successful, False otherwise
        """
        if not self._is_connected():
            raise ConnectionError("Device not connected")

        SdkLogger.info("Synchronizing time")
        data = DataSender.get_synchronize_time()
        return await self._send_command(data)

    async def set_timer(self, items: List[TimerSwitchItem]) -> bool:
        """
        Set timer/schedule items.

        Args:
            items: List of timer items

        Returns:
            True if successful, False otherwise
        """
        if not self._is_connected():
            raise ConnectionError("Device not connected")

        SdkLogger.info(f"Setting {len(items)} timer items")
        data = DataSender.set_timer_switch(items)
        return await self._send_command(data)

    def start_set_program(self) -> None:
        """Start program creation session."""
        self._program_session = ProgramSession(is_active=True, start_time=datetime.now())
        SdkLogger.info("Program session started")

    def add_program(self, program: Program) -> None:
        """
        Add program to session.

        Args:
            program: Program to add
        """
        if not self._program_session.is_active:
            raise DeviceError("No active program session")

        self._program_session.programs.append(program)
        SdkLogger.info(f"Program added: {program.name} (ID: {program.program_id})")

    async def finish_set_program(self) -> bool:
        """
        Send all programs to device.

        Returns:
            True if successful, False otherwise
        """
        if not self._is_connected():
            raise ConnectionError("Device not connected")

        if not self._program_session.is_active:
            raise DeviceError("No active program session")

        try:
            SdkLogger.info(f"Sending {len(self._program_session.programs)} programs")

            for i, program in enumerate(self._program_session.programs):
                SdkLogger.info(f"Sending program {i+1}/{len(self._program_session.programs)}: {program.name}")
                
                # Send program with retry logic
                success = await self._send_program_with_retry(program, i)
                
                if not success:
                    SdkLogger.error(f"Failed to send program: {program.name}")
                    self._program_session.is_active = False
                    return False

            self._program_session.is_active = False
            SdkLogger.info("All programs sent successfully")
            return True

        except Exception as e:
            SdkLogger.error(f"Failed to send programs: {e}")
            self._program_session.is_active = False
            return False

    async def _send_program_with_retry(self, program: Program, program_index: int) -> bool:
        """
        Send a single program with retry logic.

        Args:
            program: Program to send
            program_index: Index of the program within the current session (0-based)

        Returns:
            True if successful, False otherwise
        """
        max_retries = 3
        
        for attempt in range(max_retries):
            try:
                SdkLogger.info(f"Program send attempt {attempt + 1}/{max_retries}")
                
                # Reset state for this program
                self._program_session.state = ProgramSendingState.SENDING_START
                self._program_session.retry_count = 0
                self._program_session.current_packet_index = 0
                
                # Create program data as hex string list (matching Android)
                program_data_hex = await self._create_program_data(program)
                
                if not program_data_hex:
                    SdkLogger.warning("Failed to create program data")
                    continue

                # Compress program data (LZSS compression works on hex string list)
                compressed_program_data_hex, _ = LZSSCompressor.compress_hex_list(program_data_hex)
                
                # ✅ Create program start packet with correct structure
                # Payload: [0x02][CRC32_BE][Length_BE][Index][Count][ShowCount]
                # Android: getStartDataForProgram(originalProgramData, index, count, showCount)
                # where originalProgramData is List<String>
                start_packet_payload = DataSender.get_data_result_from_hex_list(
                    program_data_hex,
                    index=program_index,
                    count=len(self._program_session.programs),
                    show_count=program.show_count if hasattr(program, 'show_count') else 1
                )

                # Convert hex list to bytes for framing
                start_packet_bytes = BaseUtils.from_list_string_to_byte_array(start_packet_payload)
                framed_start_packet = SendDataUtils.get_send_data_with_info(start_packet_bytes)

                # Log the packet being sent (DEBUG level for technical details)
                SdkLogger.debug(f"Program data hex length: {len(program_data_hex)}")
                SdkLogger.debug(f"Program data (first 50 hex strings): {' '.join(program_data_hex[:50])}")
                SdkLogger.debug(f"Start packet payload (hex, first 30): {' '.join(start_packet_payload[:30])}")
                SdkLogger.debug(f"Start packet payload (bytes, first 50): {' '.join(f'{b:02X}' for b in start_packet_bytes[:50])}")
                SdkLogger.debug(f"Framed packet (first 50 bytes): {' '.join(f'{b:02X}' for b in framed_start_packet[:50])}")
                
                # Calculate and log CRC32 for verification
                from ..protocol.crc import CRC32
                program_data_bytes_for_crc = BaseUtils.from_list_string_to_byte_array(program_data_hex)
                crc32_calc = CRC32.calculate(program_data_bytes_for_crc)
                SdkLogger.debug(f"CRC32 calculated: 0x{crc32_calc:08X}, Length: {len(program_data_hex)}")
                SdkLogger.debug(f"Program data bytes length: {len(program_data_bytes_for_crc)}")
                SdkLogger.debug(f"Program data bytes (first 50): {' '.join(f'{b:02X}' for b in program_data_bytes_for_crc[:50])}")

                if not await self._transport.send(framed_start_packet):
                    SdkLogger.warning("Failed to send program start packet")
                    continue
                
                # Wait for start acknowledgment with timeout
                start_ack_timeout = 5.0  # 5 seconds timeout
                start_time = asyncio.get_event_loop().time()
                while asyncio.get_event_loop().time() - start_time < start_ack_timeout:
                    if self._program_session.state == ProgramSendingState.SENDING_DATA:
                        SdkLogger.debug("Program start acknowledged")
                        break
                    if self._program_session.state == ProgramSendingState.COMPLETE:
                        SdkLogger.info("Program already stored on device")
                        break
                    await asyncio.sleep(0.05)
                else:
                    SdkLogger.warning("Program start not acknowledged within timeout")
                    continue

                if self._program_session.state == ProgramSendingState.COMPLETE and self._program_session.current_packet_index == 0:
                    SdkLogger.info("Skipping data upload because device already has this program")
                    return True

                # ✅ Send data packets if needed (for large programs)
                success = await self._send_program_data_packets(compressed_program_data_hex)

                if success and self._program_session.state == ProgramSendingState.COMPLETE:
                    SdkLogger.info(f"Program sent successfully: {program.name}")
                    return True
                
            except Exception as e:
                SdkLogger.warning(f"Program send attempt {attempt + 1} failed: {e}")
                await asyncio.sleep(0.5)  # Wait before retry
        
        return False

    async def _create_program_data(self, program: Program) -> Optional[List[str]]:
        """
        Create program data as hex string list (matching Android behavior).

        Args:
            program: Program to convert

        Returns:
            Program data as List[str] (hex strings) or None if failed
        """
        try:
            SdkLogger.debug(f"Creating data for program: {program.name}")
            
            if isinstance(program, GraffitiProgram):
                # Use the new method that creates the full content data with headers
                # This matches Android's getDataWithGraffitiCombineProgram
                content_data = DataCreator.create_graffiti_program_content_data(
                    program,
                    self._columns,
                    self._rows
                )
                # Wrap with program header: [8×0x00][content_count][0x00][content_data]
                return DataCreator.build_program_payload(content_data, content_count=1)
            
            elif isinstance(program, AnimationProgram):
                # Use the new method that creates the full content data with headers
                # This matches Android's getDataWithAnimationCombineProgram
                content_data = DataCreator.create_animation_program_content_data(
                    program,
                    self._columns,
                    self._rows
                )
                # Wrap with program header: [8×0x00][content_count][0x00][content_data]
                return DataCreator.build_program_payload(content_data, content_count=1)
            
            elif isinstance(program, TextProgram):
                # Create text program content data with complete Android structure
                # This creates: [Length(4)][0x01][7×0x00][metadata][textData]
                text_content_data = DataCreator.create_text_program_content_data(
                    program,
                    self._columns,
                    self._rows
                )
                SdkLogger.debug(f"Text content data created: {len(text_content_data)} hex strings")
                # Wrap with program header: [8×0x00][content_count][0x00][text_content_data]
                program_payload = DataCreator.build_program_payload(text_content_data, content_count=1)
                SdkLogger.debug(f"Program payload created: {len(program_payload)} hex strings")
                return program_payload
            
            elif isinstance(program, MixedProgram):
                # Mixed programs need special handling
                SdkLogger.warning("MixedProgram data creation not yet implemented")
                return None
            
            else:
                SdkLogger.error(f"Unknown program type: {type(program)}")
                return None
        
        except Exception as e:
            SdkLogger.error(f"Failed to create program data: {e}")
            return None

    async def _send_program_data_packets(self, compressed_data_hex: List[str]) -> bool:
        """
        Send compressed program data in fragments.
        
        Packet structure matches Android getDataPacket():
        [0x03][0x00][TotalLength(4)][ChunkIndex(2)][ChunkLength(2)][ChunkData...][Checksum]
        
        Args:
            compressed_data_hex: LZSS-compressed program data as List[str] (hex strings)
            
        Returns:
            True if all packets sent successfully
        """
        if not compressed_data_hex:
            SdkLogger.warning("No compressed program data to send")
            self._program_session.total_packets = 0
            return True

        # Android chunks by 1024 hex strings, not 1024 bytes!
        # Android: int count = inputData.size() / 1024; (where inputData is List<String>)
        total_hex_length = len(compressed_data_hex)
        PROGRAM_CHUNK_SIZE = 1024  # Number of hex strings, not bytes!
        
        # Chunk the compressed hex list into 1024-element blocks
        payload_chunks: List[List[str]] = []
        for i in range(0, total_hex_length, PROGRAM_CHUNK_SIZE):
            chunk_hex_list = compressed_data_hex[i : i + PROGRAM_CHUNK_SIZE]
            payload_chunks.append(chunk_hex_list)
        
        if not payload_chunks:
            payload_chunks = [[]]
        
        self._program_session.total_packets = len(payload_chunks)

        for chunk_index, chunk_hex in enumerate(payload_chunks):
            # Create data packet
            # total_length is the total number of hex strings in the compressed data
            data_packet_payload = DataSender.get_data_packet_from_hex_list(
                chunk_hex,
                chunk_index,
                total_hex_length,  # Total length in hex strings, not bytes!
            )

            # Convert hex list to bytes for framing
            data_packet_bytes = BaseUtils.from_list_string_to_byte_array(data_packet_payload)
            framed_data_packet = SendDataUtils.get_send_data_with_info(data_packet_bytes)

            if not await self._transport.send(framed_data_packet):
                SdkLogger.warning(f"Failed to send data packet {chunk_index}")
                return False
            
            # Wait for acknowledgment of this chunk
            ack_timeout = 3.0  # seconds per packet
            start_time = asyncio.get_event_loop().time()
            
            while asyncio.get_event_loop().time() - start_time < ack_timeout:
                if self._program_session.state == ProgramSendingState.ERROR:
                    SdkLogger.warning(f"Data packet error, retry count: {self._program_session.retry_count}")
                    if self._program_session.retry_count >= self._program_session.max_retries:
                        SdkLogger.error(f"Data packet failed after {self._program_session.max_retries} retries")
                        return False
                    break
                
                if self._program_session.current_packet_index > chunk_index:
                    # Ack received for this packet
                    break
                
                await asyncio.sleep(0.05)
            else:
                SdkLogger.warning(f"Timeout waiting for data packet {chunk_index} acknowledgment")
                return False
        
        # Ensure the device signaled completion after the last packet
        completion_timeout = 3.0
        start_time = asyncio.get_event_loop().time()
        while asyncio.get_event_loop().time() - start_time < completion_timeout:
            if self._program_session.state == ProgramSendingState.COMPLETE:
                SdkLogger.info("All packets acknowledged")
                return True
            if self._program_session.state == ProgramSendingState.ERROR:
                SdkLogger.error("Device reported error after data transmission")
                return False
            await asyncio.sleep(0.05)
        
        SdkLogger.warning("Did not receive final completion acknowledgment")
        return False

    def set_send_data_listener(self, callback: DataCallback) -> None:
        """
        Set callback for data transmission.

        Args:
            callback: Function to call when data is sent
        """
        self._send_data_callback = callback
        SdkLogger.debug("Send data listener set")

    def set_response_listener(self, callback: ResponseCallback) -> None:
        """
        Set callback for device responses.

        Args:
            callback: Function to call when response is received
        """
        self._response_callback = callback
        SdkLogger.debug("Response listener set")

    def receive_data(self, data: bytes) -> None:
        """
        Process data received from device.

        Args:
            data: Raw bytes received from device
        """
        SdkLogger.debug(f"Received {len(data)} bytes from device: {' '.join(f'{b:02X}' for b in data)}")
        
        try:
            payload = self._unframe_response(data)
            if not payload:
                SdkLogger.warning(f"Failed to unframe response. Raw data: {' '.join(f'{b:02X}' for b in data)}")
                return
            
            SdkLogger.debug(f"Unframed payload ({len(payload)} bytes): {' '.join(f'{b:02X}' for b in payload)}")
            
            # Parse response
            response = ResponseParser.dispatch_response(payload)
            
            if response:
                # Call response callback if set
                if self._response_callback:
                    self._response_callback(response)
                
                # Handle state machine transitions
                self._handle_response_state_transition(response, payload)
            else:
                SdkLogger.warning(f"Failed to parse response from data: {' '.join(f'{b:02X}' for b in payload)}")
        
        except Exception as e:
            SdkLogger.error(f"Error processing received data: {e}")

    def _unframe_response(self, data: bytes) -> Optional[bytes]:
        """Remove framing/escapes so the parser sees the raw payload."""
        if len(data) < 3:
            SdkLogger.warning("Response frame too short")
            return None

        if data[0] != SendDataUtils.START_BYTE or data[-1] != SendDataUtils.END_BYTE:
            SdkLogger.warning("Response frame missing start/end delimiters")
            return None

        body = SendDataUtils.recover_data(data[1:-1])
        if len(body) < 2:
            SdkLogger.warning("Response payload too short for length prefix")
            return None

        length = int.from_bytes(body[:2], "big")
        payload = body[2:]

        if len(payload) < length:
            SdkLogger.warning("Incomplete response payload")
            return None

        return payload[:length]


    def _handle_response_state_transition(self, response: ActionResponseModel, data: bytes) -> None:
        """
        Handle state machine transitions based on response.

        Args:
            response: Parsed response
            data: Raw response data
        """
        if not self._program_session.is_active:
            return
        
        try:
            response_type = data[0] if data else 0
            
            # Handle program start response
            if response_type == 0x02:  # RESPONSE_TYPE_PROGRAM_START
                status_byte = data[1] if len(data) > 1 else 0
                SdkLogger.debug(f"Program start response: type=0x{response_type:02X}, status=0x{status_byte:02X}, is_success={response.is_success}")
                if status_byte == ProtocolConstants.RESPONSE_SUCCESS:
                    self._program_session.state = ProgramSendingState.SENDING_DATA
                    self._program_session.retry_count = 0
                    SdkLogger.debug("Program start acknowledged, ready to send data")
                elif status_byte == ProtocolConstants.RESPONSE_ERROR:
                    self._program_session.state = ProgramSendingState.COMPLETE
                    self._program_session.retry_count = 0
                    SdkLogger.debug("Program already stored; skipping data upload")
                else:
                    self._program_session.state = ProgramSendingState.ERROR
                    self._program_session.retry_count += 1
                    SdkLogger.warning(f"Program start failed, status=0x{status_byte:02X}, retry {self._program_session.retry_count}")
            
            # Handle program data response
            elif response_type == 0x03:  # RESPONSE_TYPE_PROGRAM_DATA
                if response.is_success:
                    self._program_session.current_packet_index += 1
                    self._program_session.retry_count = 0
                    
                    # Check if all packets sent
                    if self._program_session.current_packet_index >= self._program_session.total_packets:
                        self._program_session.state = ProgramSendingState.COMPLETE
                        SdkLogger.debug("All packets sent successfully")
                    else:
                        SdkLogger.debug(
                            f"Packet {self._program_session.current_packet_index}/"
                            f"{self._program_session.total_packets} acknowledged"
                        )
                else:
                    self._program_session.state = ProgramSendingState.ERROR
                    self._program_session.retry_count += 1
                    SdkLogger.warning(f"Packet failed, retry {self._program_session.retry_count}")
        
        except Exception as e:
            SdkLogger.error(f"Error handling response state transition: {e}")

    async def __aenter__(self):
        """Async context manager entry."""
        return self

    async def __aexit__(self, exc_type, exc_val, exc_tb):
        """Async context manager exit."""
        await self.disconnect()

    # Private methods

    def _is_connected(self) -> bool:
        """Check if device is connected."""
        return self._state == DeviceState.CONNECTED and self._transport.is_connected

    async def _send_command(self, data: List[str]) -> bool:
        """
        Send command to device.

        Args:
            data: Command data as hex strings

        Returns:
            True if successful, False otherwise
        """
        try:
            # Convert hex strings to bytes
            byte_data = bytearray()
            for hex_str in data:
                byte_data.append(int(hex_str, 16))

            framed_payload = SendDataUtils.get_send_data_with_info(bytes(byte_data))

            # Send via transport
            if not await self._transport.send(framed_payload):
                return False

            # Call send callback
            if self._send_data_callback:
                self._send_data_callback(framed_payload)

            return True

        except Exception as e:
            SdkLogger.error(f"Failed to send command: {e}")
            return False

    def _on_data_received(self, data: bytes) -> None:
        """
        Handle data received from transport.

        Args:
            data: Received data
        """
        SdkLogger.debug(f"Data received: {len(data)} bytes")
        self.receive_data(data)

    def _on_transport_error(self, error: str) -> None:
        """
        Handle transport error.

        Args:
            error: Error message
        """
        SdkLogger.error(f"Transport error: {error}")
        self._state = DeviceState.ERROR

    # Properties

    @property
    def is_connected(self) -> bool:
        """Check if device is connected."""
        return self._is_connected()

    @property
    def device_address(self) -> Optional[DeviceAddress]:
        """Get connected device address."""
        return self._device_address

    @property
    def columns(self) -> int:
        """Get display columns."""
        return self._columns

    @property
    def rows(self) -> int:
        """Get display rows."""
        return self._rows

    @property
    def state(self) -> DeviceState:
        """Get current device state."""
        return self._state

    @property
    def device_info(self) -> Optional[DeviceInfo]:
        """Get device information."""
        return self._device_info
