"""
Packet definitions for CoolLEDux communication.

Defines packet structures for device communication.
"""

from dataclasses import dataclass, field
from typing import Optional, List
from datetime import datetime


@dataclass
class Packet:
    """Base packet structure."""

    packet_id: int  # Unique packet ID
    command: int  # Command code
    data: bytes = b""  # Payload data
    timestamp: datetime = field(default_factory=datetime.now)  # Creation time
    retries: int = 0  # Number of retries
    max_retries: int = 3  # Maximum retries

    def __post_init__(self):
        """Validate packet."""
        if not 0 <= self.command <= 0xFF:
            raise ValueError(f"Invalid command: {self.command}")
        if self.max_retries < 0:
            raise ValueError(f"Invalid max_retries: {self.max_retries}")

    def should_retry(self) -> bool:
        """Check if packet should be retried."""
        return self.retries < self.max_retries

    def increment_retries(self) -> None:
        """Increment retry count."""
        self.retries += 1

    def is_expired(self, timeout_ms: int = 5000) -> bool:
        """
        Check if packet has expired.

        Args:
            timeout_ms: Timeout in milliseconds

        Returns:
            True if expired, False otherwise
        """
        elapsed = (datetime.now() - self.timestamp).total_seconds() * 1000
        return elapsed > timeout_ms


@dataclass
class CommandPacket(Packet):
    """Command packet sent to device."""

    response_expected: bool = True  # Whether response is expected
    response_timeout_ms: int = 5000  # Response timeout


@dataclass
class ResponsePacket(Packet):
    """Response packet received from device."""

    status: int = 0  # Response status code
    error_code: int = 0  # Error code if failed
    response_data: bytes = b""  # Response payload

    @property
    def is_success(self) -> bool:
        """Check if response indicates success."""
        return self.error_code == 0

    @property
    def is_error(self) -> bool:
        """Check if response indicates error."""
        return self.error_code != 0


@dataclass
class DataPacket(Packet):
    """Data packet for large data transfers."""

    chunk_index: int = 0  # Chunk index
    total_chunks: int = 1  # Total number of chunks
    chunk_size: int = 256  # Size of this chunk

    @property
    def is_last_chunk(self) -> bool:
        """Check if this is the last chunk."""
        return self.chunk_index == self.total_chunks - 1

    @property
    def progress_percent(self) -> float:
        """Get transfer progress percentage."""
        if self.total_chunks == 0:
            return 0.0
        return (self.chunk_index + 1) / self.total_chunks * 100


@dataclass
class AckPacket(Packet):
    """Acknowledgment packet."""

    ack_id: int = 0  # ID of packet being acknowledged
    ack_status: int = 0  # Acknowledgment status


class PacketQueue:
    """Queue for managing packets."""

    def __init__(self, max_size: int = 100):
        """
        Initialize packet queue.

        Args:
            max_size: Maximum queue size
        """
        self.max_size = max_size
        self._packets: List[Packet] = []

    def add(self, packet: Packet) -> bool:
        """
        Add packet to queue.

        Args:
            packet: Packet to add

        Returns:
            True if added, False if queue is full
        """
        if len(self._packets) >= self.max_size:
            return False
        self._packets.append(packet)
        return True

    def remove(self, packet_id: int) -> Optional[Packet]:
        """
        Remove packet from queue by ID.

        Args:
            packet_id: Packet ID

        Returns:
            Removed packet or None if not found
        """
        for i, packet in enumerate(self._packets):
            if packet.packet_id == packet_id:
                return self._packets.pop(i)
        return None

    def get(self, packet_id: int) -> Optional[Packet]:
        """
        Get packet from queue by ID.

        Args:
            packet_id: Packet ID

        Returns:
            Packet or None if not found
        """
        for packet in self._packets:
            if packet.packet_id == packet_id:
                return packet
        return None

    def get_first(self) -> Optional[Packet]:
        """Get first packet in queue."""
        return self._packets[0] if self._packets else None

    def get_all(self) -> List[Packet]:
        """Get all packets in queue."""
        return self._packets.copy()

    def clear(self) -> None:
        """Clear all packets from queue."""
        self._packets.clear()

    def size(self) -> int:
        """Get queue size."""
        return len(self._packets)

    def is_empty(self) -> bool:
        """Check if queue is empty."""
        return len(self._packets) == 0

    def is_full(self) -> bool:
        """Check if queue is full."""
        return len(self._packets) >= self.max_size
