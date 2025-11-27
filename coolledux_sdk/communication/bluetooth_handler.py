"""
Bluetooth communication handler for CoolLEDux SDK.

Implements Bluetooth Low Energy (BLE) communication using the bleak library.
"""

import asyncio
import time
from typing import Optional, List, Callable
from bleak import BleakClient, BleakScanner
from bleak.backends.device import BLEDevice
from .transport import Transport
from ..core.logger import SdkLogger
from ..core.exceptions import ConnectionError
from ..protocol.constants import ProtocolConstants


class BluetoothHandler(Transport):
    """Bluetooth Low Energy communication handler."""

    # Standard BLE UUIDs
    GENERIC_ACCESS_SERVICE = "00001800-0000-1000-8000-00805f9b34fb"
    DEVICE_NAME_CHAR = "00002a00-0000-1000-8000-00805f9b34fb"
    GENERIC_ATTRIBUTE_SERVICE = "00001801-0000-1000-8000-00805f9b34fb"
    COOLLEDUX_SERVICE_UUID = "0000fff0-0000-1000-8000-00805f9b34fb"
    COOLLEDUX_CHARACTERISTIC_UUID = "0000fff1-0000-1000-8000-00805f9b34fb"
    MAX_NOTIFY_ATTEMPTS = 3  # Matches Android: MAX_TIMES_TO_SET_BLE_NOTIFY = 3
    NOTIFY_START_DELAY = 0.4  # Matches Android: 400ms delay before first notification attempt

    def __init__(self, service_uuid: str = "", char_uuid: str = ""):
        """
        Initialize Bluetooth handler.

        Args:
            service_uuid: Service UUID for communication
            char_uuid: Characteristic UUID for communication
        """
        super().__init__("BluetoothHandler")
        # Default to CoolLEDUX UUIDs if not specified
        self.service_uuid = service_uuid or self.COOLLEDUX_SERVICE_UUID
        self.char_uuid = char_uuid or self.COOLLEDUX_CHARACTERISTIC_UUID
        self._client: Optional[BleakClient] = None
        self._device: Optional[BLEDevice] = None
        self._address: Optional[str] = None
        self._receive_task: Optional[asyncio.Task] = None
        self._receive_buffer = bytearray()
        self._max_payload = 20  # Default, will be updated after MTU negotiation
        self._send_lock = asyncio.Lock()
        # Match Android: Track last disconnect/failure time, not connect time
        # Android uses mDeviceConnectTimeMap to prevent rapid reconnects
        self._last_disconnect_time: dict[str, float] = {}  # Map address -> timestamp

    async def connect(self, address: str) -> bool:
        """
        Connect to Bluetooth device.

        Args:
            address: Device Bluetooth address

        Returns:
            True if connected, False otherwise
        """
        try:
            if self._is_connected:
                SdkLogger.warning(f"Already connected to {self._address}")
                return True

            # Match Android: BLE_OPERATION_INTERNAL = 1000ms
            # Android comment: "设备断开之后不能马上进行连接 如果间隔大于1秒可以直接连接 否则要延迟1秒"
            # Android tracks last disconnect/failure time per device in mDeviceConnectTimeMap
            # If last disconnect/failure was < 1s ago, delay the connection attempt
            current_time = time.time()
            last_disconnect_time = self._last_disconnect_time.get(address, 0)
            time_since_last_disconnect = current_time - last_disconnect_time
            if time_since_last_disconnect < 1.0:
                delay_needed = 1.0 - time_since_last_disconnect
                SdkLogger.debug(f"Delaying connection by {delay_needed:.3f}s to avoid rapid reconnect")
                await asyncio.sleep(delay_needed)

            self._address = address
            SdkLogger.info(f"Connecting to device: {address}")

            # Create BLE client
            self._client = BleakClient(address)
            await self._client.connect()

            # Match Android: Request MTU for CoolLEDUX devices
            # Android: BLE_MTU_MAX_SIZE = 247, BLE_WRITE_CHAR_MAX_SIZE = 180
            # Android comment: "虽然设置的MTU大小为247，但是为了兼容性，写特征值的分包大小不要大于180"
            # Note: On Linux, MTU is negotiated automatically by the OS and cannot be set programmatically
            try:
                # Try to request MTU if method exists (Windows/macOS)
                if hasattr(self._client, "request_mtu"):
                    await self._client.request_mtu(247)
                    SdkLogger.info("MTU requested: 247")
                else:
                    # On Linux, MTU is negotiated automatically
                    SdkLogger.debug("MTU request not available (Linux), using negotiated MTU")
                
                # Get actual MTU size (may be negotiated value)
                mtu = getattr(self._client, "mtu_size", 20)
                
                if mtu >= 247:
                    # Match Android: Use 180 as max payload even if MTU is 247
                    self._max_payload = 180
                    SdkLogger.debug(f"MTU: {mtu}, max payload: {self._max_payload}")
                elif mtu >= 23:
                    # Use negotiated MTU minus 3 bytes overhead (ATT header)
                    # But cap at 180 for compatibility (Android behavior)
                    self._max_payload = min(mtu - 3, 180)
                    SdkLogger.debug(f"MTU: {mtu}, max payload: {self._max_payload}")
                else:
                    # Match Android: Use 20 as min payload if MTU < 23
                    self._max_payload = 20
                    SdkLogger.info(f"MTU: {mtu}, using default max payload: {self._max_payload}")
            except AttributeError:
                # request_mtu doesn't exist (Linux or older bleak version)
                mtu = getattr(self._client, "mtu_size", 20)
                self._max_payload = min(mtu - 3, 180) if mtu >= 23 else 20
                SdkLogger.info(f"MTU negotiation: {mtu}, max payload: {self._max_payload}")
            except Exception as e:
                # Fallback to default if MTU negotiation fails
                mtu = getattr(self._client, "mtu_size", 20)
                self._max_payload = 20
                SdkLogger.warning(f"MTU negotiation failed: {e}, using default max payload: {self._max_payload}")

            self._is_connected = True
            SdkLogger.info(f"Connected to {address}")

            # Match Android: Remove disconnect time entry on successful connection
            # Android removes entry from mDeviceConnectTimeMap in saveDeviceConnectSuccess()
            if address in self._last_disconnect_time:
                del self._last_disconnect_time[address]

            # Start receive task
            self._receive_task = asyncio.create_task(self._receive_loop())

            return True

        except Exception as e:
            SdkLogger.error(f"Failed to connect: {e}")
            self._is_connected = False
            # Match Android: Update disconnect/failure time to prevent rapid reconnects
            # Android updates mDeviceConnectTimeMap in deleteDeviceDisconnectOrConnectFailure()
            self._last_disconnect_time[address] = time.time()
            raise ConnectionError(f"Failed to connect to {address}") from e

    async def disconnect(self) -> None:
        """Disconnect from device."""
        try:
            if not self._is_connected:
                return

            SdkLogger.info(f"Disconnecting from {self._address}")

            # Cancel receive task
            if self._receive_task:
                self._receive_task.cancel()
                try:
                    await self._receive_task
                except asyncio.CancelledError:
                    pass

            # Disconnect BLE client
            if self._client:
                await self._client.disconnect()

            self._is_connected = False
            self._client = None
            # Match Android: Update disconnect time to prevent rapid reconnects
            # Android updates mDeviceConnectTimeMap in deleteDeviceDisconnectOrConnectFailure()
            if self._address:
                self._last_disconnect_time[self._address] = time.time()
            self._address = None
            SdkLogger.info("Disconnected")

        except Exception as e:
            SdkLogger.error(f"Error during disconnect: {e}")

    async def send(self, data: bytes) -> bool:
        """
        Send data to device.

        Args:
            data: Data to send

        Returns:
            True if sent successfully, False otherwise
        """
        if not self._is_connected or not self._client:
            SdkLogger.error("Not connected")
            return False

        try:
            if not self.char_uuid:
                SdkLogger.error("Characteristic UUID not set")
                return False

            total_chunks = max(1, (len(data) + self._max_payload - 1) // self._max_payload)
            async with self._send_lock:
                for chunk_index in range(total_chunks):
                    offset = chunk_index * self._max_payload
                    chunk = data[offset : offset + self._max_payload]
                    await self._client.write_gatt_char(self.char_uuid, chunk)

            SdkLogger.debug(f"Sent {len(data)} bytes in {total_chunks} chunks")
            return True

        except Exception as e:
            SdkLogger.error(f"Failed to send data: {e}")
            self._on_error(f"Send failed: {e}")
            return False

    async def receive(self, timeout_ms: int = 5000) -> Optional[bytes]:
        """
        Receive data from device.

        Args:
            timeout_ms: Receive timeout in milliseconds

        Returns:
            Received data or None if timeout
        """
        if not self._is_connected:
            SdkLogger.error("Not connected")
            return None

        try:
            # Wait for data with timeout
            start_time = asyncio.get_event_loop().time()
            timeout_sec = timeout_ms / 1000.0

            while True:
                if self._receive_buffer:
                    # Return available data
                    data = bytes(self._receive_buffer)
                    self._receive_buffer.clear()
                    SdkLogger.debug(f"Received {len(data)} bytes")
                    return data

                # Check timeout
                elapsed = asyncio.get_event_loop().time() - start_time
                if elapsed > timeout_sec:
                    SdkLogger.debug("Receive timeout")
                    return None

                # Wait a bit before checking again
                await asyncio.sleep(0.01)

        except Exception as e:
            SdkLogger.error(f"Error receiving data: {e}")
            return None

    async def _start_notify_with_retry(self, notification_handler: Callable[[int, bytes], None]) -> None:
        """
        Start notifications with retries, mirroring Android's setBleResponse logic.
        
        Android behavior:
        - Retries immediately without delay if still connected
        - Increments mSetBleNotifyTimes on each failure
        - Disconnects device if MAX_TIMES_TO_SET_BLE_NOTIFY (3) attempts reached
        - Resets mSetBleNotifyTimes to 0 on success (done in _receive_loop)
        """
        attempts = 0
        last_error: Optional[Exception] = None

        while attempts < self.MAX_NOTIFY_ATTEMPTS:
            try:
                await self._client.start_notify(self.char_uuid, notification_handler)
                # Match Android: Reset counter on success (mCheckPasswordTimes = 0 in onNotifySuccess)
                # In Android, mSetBleNotifyTimes is reset before calling setBleResponse, not here
                # But we track attempts locally, so reset is implicit on success
                SdkLogger.debug("Notification handler registered")
                return
            except Exception as e:
                last_error = e
                attempts += 1
                SdkLogger.warning(
                    f"Failed to start notifications (attempt {attempts}/{self.MAX_NOTIFY_ATTEMPTS}): {e}"
                )
                # Match Android: if (mSetBleNotifyTimes >= MAX_TIMES_TO_SET_BLE_NOTIFY)
                if attempts >= self.MAX_NOTIFY_ATTEMPTS:
                    # Match Android: disConnectDevice(bleDevice) on max attempts
                    SdkLogger.error(
                        f"Failed to start notifications after {self.MAX_NOTIFY_ATTEMPTS} attempts, disconnecting"
                    )
                    await self.disconnect()
                    break
                else:
                    # Match Android: mSetBleNotifyTimes++ then retry if still connected
                    # Android: if (BleManager.getInstance().isConnected(bleDevice)) { setBleResponse(...) }
                    # Retry immediately without delay (matching Android behavior exactly)
                    if not self._is_connected:
                        break
                    # Continue loop to retry immediately

        if last_error:
            raise last_error  # Propagate final failure so the receive loop can react

    async def _receive_loop(self) -> None:
        """Background task for receiving data."""
        def notification_handler(sender, data):
            """Handle incoming notifications."""
            self._receive_buffer.extend(data)
            self._on_data_received(data)

        try:
            if not self._client or not self.char_uuid:
                return

            await asyncio.sleep(self.NOTIFY_START_DELAY)
            await self._start_notify_with_retry(notification_handler)

            # Keep receiving until disconnected
            while self._is_connected:
                await asyncio.sleep(0.1)

        except asyncio.CancelledError:
            SdkLogger.debug("Receive loop cancelled")
        except Exception as e:
            SdkLogger.error(f"Error in receive loop: {e}")
            self._on_error(f"Receive loop error: {e}")
        finally:
            if self._client and self.char_uuid:
                try:
                    await self._client.stop_notify(self.char_uuid)
                except Exception as stop_error:
                    SdkLogger.warning(f"Failed to stop notifications cleanly: {stop_error}")

    @staticmethod
    async def scan_devices(timeout_sec: float = 5.0) -> List[BLEDevice]:
        """
        Scan for available Bluetooth devices.

        Args:
            timeout_sec: Scan timeout in seconds

        Returns:
            List of discovered devices
        """
        try:
            SdkLogger.info(f"Scanning for devices ({timeout_sec}s)...")
            scanner = BleakScanner()
            devices = await scanner.discover(timeout=timeout_sec)
            SdkLogger.info(f"Found {len(devices)} devices")
            return devices

        except Exception as e:
            SdkLogger.error(f"Scan failed: {e}")
            return []

    @staticmethod
    async def find_device(name: str, timeout_sec: float = 5.0) -> Optional[BLEDevice]:
        """
        Find device by name.

        Args:
            name: Device name to search for
            timeout_sec: Scan timeout in seconds

        Returns:
            Device if found, None otherwise
        """
        try:
            devices = await BluetoothHandler.scan_devices(timeout_sec)
            for device in devices:
                if device.name and device.name.lower() == name.lower():
                    SdkLogger.info(f"Found device: {device.name} ({device.address})")
                    return device
            SdkLogger.warning(f"Device not found: {name}")
            return None

        except Exception as e:
            SdkLogger.error(f"Find device failed: {e}")
            return None

    async def get_device_info(self) -> Optional[dict]:
        """
        Get device information.

        Returns:
            Dictionary with device info or None if error
        """
        if not self._is_connected or not self._client:
            return None

        try:
            info = {
                "address": self._address,
                "mtu": self._client.mtu_size if hasattr(self._client, "mtu_size") else 20,
                "is_connected": self._is_connected,
            }
            return info

        except Exception as e:
            SdkLogger.error(f"Failed to get device info: {e}")
            return None

    def set_service_uuid(self, service_uuid: str) -> None:
        """
        Set service UUID.

        Args:
            service_uuid: Service UUID
        """
        self.service_uuid = service_uuid
        SdkLogger.debug(f"Service UUID set to {service_uuid}")

    def set_char_uuid(self, char_uuid: str) -> None:
        """
        Set characteristic UUID.

        Args:
            char_uuid: Characteristic UUID
        """
        self.char_uuid = char_uuid
        SdkLogger.debug(f"Characteristic UUID set to {char_uuid}")


