"""
Abstract transport layer for CoolLEDux communication.

Defines the interface for different transport mechanisms (Bluetooth, USB, etc.).
"""

from abc import ABC, abstractmethod
from typing import Optional, Callable, List
from ..core.logger import SdkLogger


class Transport(ABC):
    """Abstract base class for transport mechanisms."""

    def __init__(self, name: str = "Transport"):
        """
        Initialize transport.

        Args:
            name: Transport name for logging
        """
        self.name = name
        self._is_connected = False
        self._data_callback: Optional[Callable[[bytes], None]] = None
        self._error_callback: Optional[Callable[[str], None]] = None

    @abstractmethod
    async def connect(self, address: str) -> bool:
        """
        Connect to device.

        Args:
            address: Device address

        Returns:
            True if connected, False otherwise
        """
        pass

    @abstractmethod
    async def disconnect(self) -> None:
        """Disconnect from device."""
        pass

    @abstractmethod
    async def send(self, data: bytes) -> bool:
        """
        Send data to device.

        Args:
            data: Data to send

        Returns:
            True if sent successfully, False otherwise
        """
        pass

    @abstractmethod
    async def receive(self, timeout_ms: int = 5000) -> Optional[bytes]:
        """
        Receive data from device.

        Args:
            timeout_ms: Receive timeout in milliseconds

        Returns:
            Received data or None if timeout
        """
        pass

    def set_data_callback(self, callback: Callable[[bytes], None]) -> None:
        """
        Set callback for received data.

        Args:
            callback: Function to call when data is received
        """
        self._data_callback = callback
        SdkLogger.debug(f"{self.name}: Data callback set")

    def set_error_callback(self, callback: Callable[[str], None]) -> None:
        """
        Set callback for errors.

        Args:
            callback: Function to call when error occurs
        """
        self._error_callback = callback
        SdkLogger.debug(f"{self.name}: Error callback set")

    def _on_data_received(self, data: bytes) -> None:
        """
        Handle received data.

        Args:
            data: Received data
        """
        if self._data_callback:
            try:
                self._data_callback(data)
            except Exception as e:
                SdkLogger.error(f"{self.name}: Error in data callback: {e}")

    def _on_error(self, error: str) -> None:
        """
        Handle error.

        Args:
            error: Error message
        """
        SdkLogger.error(f"{self.name}: {error}")
        if self._error_callback:
            try:
                self._error_callback(error)
            except Exception as e:
                SdkLogger.error(f"{self.name}: Error in error callback: {e}")

    @property
    def is_connected(self) -> bool:
        """Check if connected."""
        return self._is_connected

    async def __aenter__(self):
        """Async context manager entry."""
        return self

    async def __aexit__(self, exc_type, exc_val, exc_tb):
        """Async context manager exit."""
        await self.disconnect()
