"""
Android-style framing helpers ported from SendDataUtils.

Provides the 0x01/0x03 delimiters, length prefixing, and escape sequence
that prefixes bytes with 0x02 and XORs them with 0x04 when the value
falls in the 0x00-0x03 range.
"""

from typing import List


class SendDataUtils:
    """Utilities for framing data so it matches the Android stream."""

    START_BYTE = 0x01
    END_BYTE = 0x03
    ESCAPE_BYTE = 0x02
    XOR_MASK = 0x04

    @staticmethod
    def get_send_data_with_info(payload: bytes) -> bytes:
        """Frame payload bytes with start/length/escape/end bytes."""
        length_bytes = len(payload).to_bytes(2, "big")
        temp = list(length_bytes + payload)
        converted = SendDataUtils.convert_data(temp)
        return bytes([SendDataUtils.START_BYTE] + converted + [SendDataUtils.END_BYTE])

    @staticmethod
    def convert_data(data: List[int], index: int = 0) -> List[int]:
        """Escape bytes in the 0x00-0x03 range with 0x02 + XOR mask."""
        result = list(data)
        i = index
        while i < len(result):
            value = result[i]
            if 0x01 <= value <= 0x03:
                encoded = value ^ SendDataUtils.XOR_MASK
                result.insert(i, SendDataUtils.ESCAPE_BYTE)
                result[i + 1] = encoded
                i += 2
            else:
                i += 1
        return result

    @staticmethod
    def recover_data(data: bytes) -> bytes:
        """Recover the original byte stream from an escaped frame."""
        result = bytearray()
        i = 0
        while i < len(data):
            value = data[i]
            if value == SendDataUtils.ESCAPE_BYTE:
                i += 1
                if i >= len(data):
                    break
                decoded = data[i] ^ SendDataUtils.XOR_MASK
                result.append(decoded)
            else:
                result.append(value)
            i += 1
        return bytes(result)
