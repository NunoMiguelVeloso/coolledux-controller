"""Font asset loader for CoolLEDux text formatting.

Mirrors Android's CreateDataUtils font lib reader so glyph bytes match the
serialized payloads expected by the firmware.
"""

from __future__ import annotations

import math
from pathlib import Path
from typing import Dict, Tuple

from ..core.exceptions import DataError
from ..core.logger import SdkLogger


class FontAssetLoader:
    """Random-access loader for binary glyph slabs bundled in assets."""

    SUPPORTED_SIZES = (8, 12, 14, 16, 20, 24, 32)

    _ASSET_MAP = {
        (8, False): "8_small",
        (8, True): "8_large",
        (12, False): None,
        (12, True): None,
        (14, False): "32_14_small",
        (14, True): "32_14_large",
        (16, False): "32_16_small",
        (16, True): "32_16_large",
        (20, False): "20_small",
        (20, True): "20_large",
        (24, False): "32_24_small",
        (24, True): "32_24_large",
        (32, False): "32_32_small",
        (32, True): "32_32_large",
    }

    _FONT_CACHE: Dict[Tuple[int, bool], bytes] = {}

    @classmethod
    def has_glyph(cls, codepoint: int, font_size: int, bold: bool) -> bool:
        """Check if a glyph exists for the given codepoint."""
        try:
            normalized_size = cls._normalize_size(font_size)
            asset_key = (normalized_size, bool(bold))
            asset_path = cls._resolve_asset(asset_key)
            if asset_path is None:
                return False

            font_bytes = cls._load_asset_bytes(asset_key, asset_path)
            bytes_per_glyph = cls._bytes_per_glyph(normalized_size)
            offset = codepoint * bytes_per_glyph
            end = offset + bytes_per_glyph
            return end <= len(font_bytes)
        except Exception:
            return False

    @classmethod
    def get_glyph(cls, codepoint: int, font_size: int, bold: bool) -> bytearray:
        """Return glyph bytes for a single code point at the requested size."""

        normalized_size = cls._normalize_size(font_size)
        asset_key = (normalized_size, bool(bold))
        asset_path = cls._resolve_asset(asset_key)
        if asset_path is None:
            raise DataError(
                "Font asset for size 12 is not bundled. Supply 'UNICODE12' under "
                "coolledux_sdk/assets or avoid height 12 programs until it ships."
            )

        font_bytes = cls._load_asset_bytes(asset_key, asset_path)
        bytes_per_glyph = cls._bytes_per_glyph(normalized_size)
        offset = codepoint * bytes_per_glyph
        end = offset + bytes_per_glyph
        if end > len(font_bytes):
            raise DataError(
                f"Glyph U+{codepoint:04X} exceeds asset bounds for size {normalized_size}."
            )
        return bytearray(font_bytes[offset:end])

    @classmethod
    def _normalize_size(cls, value: int) -> int:
        size = int(value or 0)
        if size not in cls.SUPPORTED_SIZES:
            raise DataError(
                f"Unsupported font size {size}. Supported: {cls.SUPPORTED_SIZES}"
            )
        return size

    @classmethod
    def _resolve_asset(cls, key: Tuple[int, bool]) -> Path | None:
        name = cls._ASSET_MAP.get(key)
        if not name:
            return None
        assets_dir = Path(__file__).resolve().parents[1] / "assets"
        return assets_dir / name

    @classmethod
    def _load_asset_bytes(cls, key: Tuple[int, bool], path: Path) -> bytes:
        cached = cls._FONT_CACHE.get(key)
        if cached is not None:
            return cached
        if not path.exists():
            raise DataError(f"Missing font asset: {path.name}")
        data = path.read_bytes()
        cls._FONT_CACHE[key] = data
        SdkLogger.debug(
            "Loaded font asset %s (%d bytes)",
            path.name,
            len(data),
        )
        return data

    @staticmethod
    def _bytes_per_glyph(font_size: int) -> int:
        rows = int(font_size)
        bytes_per_column = math.ceil(rows / 8)
        return rows * bytes_per_column
