"""
Response parser for CoolLEDux protocol.

Parses and handles responses received from devices.
"""

from typing import Optional, Dict, Any
from dataclasses import dataclass
from enum import Enum
from ..core.logger import SdkLogger
from ..core.exceptions import ProtocolError
from .constants import ProtocolConstants
from ..models.responses import ActionResponse, DeviceStatusResponse, PasswordResponse, InfoResponse


class ProgramSendingState(Enum):
    """State machine for program sending."""
    
    IDLE = 0
    SENDING_START = 1
    SENDING_DATA = 2
    COMPLETE = 3
    ERROR = 4


@dataclass
class ResponseData:
    """Parsed response data."""
    
    response_type: int
    status: int
    data: bytes
    is_success: bool


class ResponseParser:
    """Parser for device responses."""

    @staticmethod
    def parse_response(data: bytes) -> Optional[ResponseData]:
        """
        Parse raw response data from device.

        Args:
            data: Raw response bytes

        Returns:
            ResponseData object or None if invalid
        """
        if not data or len(data) < 2:
            SdkLogger.warning("Response too short")
            return None

        try:
            response_type = data[0]
            status = data[1] if len(data) > 1 else 0
            payload = data[2:] if len(data) > 2 else b""

            is_success = status == ProtocolConstants.RESPONSE_SUCCESS

            response = ResponseData(
                response_type=response_type,
                status=status,
                data=payload,
                is_success=is_success,
            )

            SdkLogger.debug(
                f"Parsed response: type=0x{response_type:02X}, status=0x{status:02X}, "
                f"data_len={len(payload)}"
            )
            return response

        except Exception as e:
            SdkLogger.error(f"Failed to parse response: {e}")
            return None

    @staticmethod
    def handle_program_start_response(data: bytes) -> ActionResponse:
        """
        Handle program start response (0x02).

        Args:
            data: Response data

        Returns:
            ActionResponse object
        """
        response = ResponseParser.parse_response(data)
        if not response:
            return ActionResponse(type=ActionResponse.SEND_PROGRAM, is_success=False, error_message="Invalid response")

        return ActionResponse(
            type=ActionResponse.SEND_PROGRAM,
            is_success=response.is_success,
            status_code=response.status,
            error_message=None if response.is_success else ProtocolConstants.get_error_message(response.status),
        )

    @staticmethod
    def handle_program_data_response(data: bytes) -> ActionResponse:
        """
        Handle program data response (0x03).

        Args:
            data: Response data

        Returns:
            ActionResponse object
        """
        response = ResponseParser.parse_response(data)
        if not response:
            return ActionResponse(type=ActionResponse.SEND_PROGRAM, is_success=False, error_message="Invalid response")

        # Extract packet index if available
        packet_index = 0
        if len(response.data) > 0:
            packet_index = response.data[0]

        return ActionResponse(
            type=ActionResponse.SEND_PROGRAM,
            is_success=response.is_success,
            action_id=packet_index,  # Store packet index in action_id field
            status_code=response.status,
            error_message=None if response.is_success else ProtocolConstants.get_error_message(response.status),
        )

    @staticmethod
    def handle_brightness_response(data: bytes) -> ActionResponse:
        """
        Handle brightness response (0x04).

        Args:
            data: Response data

        Returns:
            ActionResponse object
        """
        response = ResponseParser.parse_response(data)
        if not response:
            return ActionResponse(type=ActionResponse.SET_BRIGHTNESS, is_success=False, error_message="Invalid response")

        return ActionResponse(
            type=ActionResponse.SET_BRIGHTNESS,
            is_success=response.is_success,
            status_code=response.status,
            error_message=None if response.is_success else ProtocolConstants.get_error_message(response.status),
        )

    @staticmethod
    def handle_power_response(data: bytes) -> DeviceStatusResponse:
        """
        Handle power on/off response (0x05).

        Args:
            data: Response data

        Returns:
            DeviceStatusResponse object
        """
        response = ResponseParser.parse_response(data)
        if not response:
            return DeviceStatusResponse(
                type=ActionResponse.TURN_OFF_DEVICE, 
                is_success=False, 
                error_message="Invalid response"
            )

        power_on = False
        if len(response.data) > 0:
            power_on = response.data[0] != 0

        # Match Android: TURN_ON_DEVICE=2 if power_on, TURN_OFF_DEVICE=3 if not
        response_type = ActionResponse.TURN_ON_DEVICE if power_on else ActionResponse.TURN_OFF_DEVICE

        return DeviceStatusResponse(
            type=response_type,
            is_success=response.is_success,
            status_code=response.status,
            power_on=power_on,
            error_message=None if response.is_success else ProtocolConstants.get_error_message(response.status),
        )

    @staticmethod
    def handle_flip_response(data: bytes) -> ActionResponse:
        """
        Handle flip response (0x0C).

        Args:
            data: Response data

        Returns:
            ActionResponse object
        """
        response = ResponseParser.parse_response(data)
        if not response:
            return ActionResponse(type=ActionResponse.SET_FLIP, is_success=False, error_message="Invalid response")

        return ActionResponse(
            type=ActionResponse.SET_FLIP,
            is_success=response.is_success,
            status_code=response.status,
            error_message=None if response.is_success else ProtocolConstants.get_error_message(response.status),
        )

    @staticmethod
    def handle_password_verify_response(data: bytes) -> PasswordResponse:
        """
        Handle password verify response (0x0D).

        Args:
            data: Response data

        Returns:
            PasswordResponse object
        """
        response = ResponseParser.parse_response(data)
        if not response:
            return PasswordResponse(
                type=ActionResponse.VERIFY_PASSWORD, 
                is_success=False, 
                error_message="Invalid response"
            )

        password_correct = response.is_success
        attempts_remaining = 0
        if len(response.data) > 0:
            attempts_remaining = response.data[0]

        return PasswordResponse(
            type=ActionResponse.VERIFY_PASSWORD,
            is_success=response.is_success,
            status_code=response.status,
            password_correct=password_correct,
            attempts_remaining=attempts_remaining,
            error_message=None if response.is_success else ProtocolConstants.get_error_message(response.status),
        )

    @staticmethod
    def handle_password_set_response(data: bytes) -> ActionResponse:
        """
        Handle password set response (0x0E).

        Args:
            data: Response data

        Returns:
            ActionResponse object
        """
        response = ResponseParser.parse_response(data)
        if not response:
            return ActionResponse(type=ActionResponse.SET_PASSWORD, is_success=False, error_message="Invalid response")

        return ActionResponse(
            type=ActionResponse.SET_PASSWORD,
            is_success=response.is_success,
            status_code=response.status,
            error_message=None if response.is_success else ProtocolConstants.get_error_message(response.status),
        )

    @staticmethod
    def handle_device_info_response(data: bytes) -> InfoResponse:
        """
        Handle device info response (0x1F).

        Args:
            data: Response data

        Returns:
            InfoResponse object
        """
        response = ResponseParser.parse_response(data)
        if not response:
            return InfoResponse(
                type=ActionResponse.SEND_PROGRAM,  # Device info doesn't have specific type, use SEND_PROGRAM as default
                is_success=False, 
                error_message="Invalid response"
            )

        # Parse device info from payload
        info_response = InfoResponse(
            type=ActionResponse.SEND_PROGRAM,  # Device info doesn't have specific type, use SEND_PROGRAM as default
            is_success=response.is_success,
            status_code=response.status,
            error_message=None if response.is_success else ProtocolConstants.get_error_message(response.status),
        )

        if response.is_success and len(response.data) >= 4:
            try:
                # Parse device info structure
                # Format: [model_id, fw_version, hw_version, columns, rows, ...]
                model_id = response.data[0]
                fw_version = response.data[1]
                hw_version = response.data[2]
                columns = (response.data[3] << 8) | response.data[4] if len(response.data) > 4 else 0
                rows = (response.data[5] << 8) | response.data[6] if len(response.data) > 6 else 0

                info_response.model = f"Model {model_id}"
                info_response.firmware_version = f"{fw_version >> 4}.{fw_version & 0x0F}"
                info_response.hardware_version = f"{hw_version >> 4}.{hw_version & 0x0F}"
                info_response.columns = columns
                info_response.rows = rows

                SdkLogger.info(
                    f"Device info: model={info_response.model}, "
                    f"fw={info_response.firmware_version}, hw={info_response.hardware_version}, "
                    f"display={columns}x{rows}"
                )
            except Exception as e:
                SdkLogger.warning(f"Failed to parse device info: {e}")

        return info_response

    @staticmethod
    def dispatch_response(data: bytes) -> Optional[ActionResponse]:
        """
        Dispatch response to appropriate handler based on response type.

        Args:
            data: Raw response data

        Returns:
            Appropriate response object or None
        """
        if not data or len(data) < 1:
            return None

        response_type = data[0]

        try:
            if response_type == ProtocolConstants.RESPONSE_TYPE_PROGRAM_START:
                return ResponseParser.handle_program_start_response(data)
            elif response_type == ProtocolConstants.RESPONSE_TYPE_PROGRAM_DATA:
                return ResponseParser.handle_program_data_response(data)
            elif response_type == ProtocolConstants.RESPONSE_TYPE_BRIGHTNESS:
                return ResponseParser.handle_brightness_response(data)
            elif response_type == ProtocolConstants.RESPONSE_TYPE_POWER:
                return ResponseParser.handle_power_response(data)
            elif response_type == ProtocolConstants.RESPONSE_TYPE_FLIP:
                return ResponseParser.handle_flip_response(data)
            elif response_type == ProtocolConstants.RESPONSE_TYPE_PASSWORD_VERIFY:
                return ResponseParser.handle_password_verify_response(data)
            elif response_type == ProtocolConstants.RESPONSE_TYPE_PASSWORD_SET:
                return ResponseParser.handle_password_set_response(data)
            elif response_type == ProtocolConstants.RESPONSE_TYPE_DEVICE_INFO:
                return ResponseParser.handle_device_info_response(data)
            else:
                SdkLogger.warning(f"Unknown response type: 0x{response_type:02X}")
                return None

        except Exception as e:
            SdkLogger.error(f"Failed to dispatch response: {e}")
            return None
