"""Low-level glyph processing utilities for TextFormatter.

Ports CreateDataUtils' byte manipulations to Python so we can reuse Android's
layout logic verbatim.
"""

from __future__ import annotations

import math
from typing import Callable, Iterable, List, Sequence, Tuple

from ..core.exceptions import DataError


_BYTES_PER_COLUMN = {
    8: 1,
    12: 2,
    14: 2,
    16: 2,
    20: 3,
    24: 3,
    32: 4,
}

# When a glyph is completely blank Android still emits these fallback widths.
_DEFAULT_EMPTY_COLUMNS = {
    8: 8,
    12: 8,
    14: 7,
    16: 8,
    20: 10,  # maps to 24-bit helpers internally
    24: 12,
    32: 16,
}

# For heights that reuse 24-bit helpers.
_HEIGHT_ALIAS = {20: 24}


def bytes_per_column(height: int) -> int:
    try:
        return _BYTES_PER_COLUMN[height]
    except KeyError as exc:
        raise DataError(f"Unsupported glyph height {height}") from exc


def alias_height(height: int) -> int:
    return _HEIGHT_ALIAS.get(height, height)


def blank_column(height: int) -> bytearray:
    return bytearray([0] * bytes_per_column(height))


def concat_bytes(*chunks: Sequence[int]) -> bytearray:
    result = bytearray()
    for chunk in chunks:
        result.extend(chunk)
    return result


def add_empty_columns(data: bytearray, height: int, count: int, to_left: bool) -> bytearray:
    if count <= 0:
        return data
    blank = blank_column(alias_height(height))
    padding = bytearray()
    for _ in range(count):
        padding.extend(blank)
    if to_left:
        return bytearray(padding + data)
    return bytearray(data + padding)


def split_columns(data: Sequence[int], height: int) -> List[bytearray]:
    step = bytes_per_column(height)
    return [bytearray(data[i : i + step]) for i in range(0, len(data), step)]


def columns_to_bytes(columns: Sequence[Sequence[int]]) -> bytearray:
    data = bytearray()
    for column in columns:
        data.extend(column)
    return data


def trim_empty_columns(data: bytearray, height: int) -> bytearray:
    eff_height = alias_height(height)
    columns = split_columns(data, eff_height)
    if not columns:
        return columns_to_bytes([blank_column(eff_height) for _ in range(_DEFAULT_EMPTY_COLUMNS[height])])

    left = 0
    right = len(columns) - 1
    while left < len(columns) and all(val == 0 for val in columns[left]):
        left += 1
    while right >= 0 and all(val == 0 for val in columns[right]):
        right -= 1

    if left <= right:
        trimmed = columns[left : right + 1]
    else:
        trimmed = []

    if not trimmed:
        trimmed = [blank_column(eff_height) for _ in range(_DEFAULT_EMPTY_COLUMNS[height])]
    return columns_to_bytes(trimmed)


def convert_font_bytes(data: Sequence[int], source: int, target: int) -> bytearray:
    if source == target:
        return bytearray(data)
    key = (source, target)
    try:
        return _TRANSFER_DISPATCH[key](bytearray(data))
    except KeyError as exc:
        raise DataError(f"Unsupported font transfer {source}->{target}") from exc


# ---------------------------------------------------------------------------
# Transfer helpers (one per CreateDataUtils.transfer* method)
# ---------------------------------------------------------------------------


def _transfer_24_to_32(data: bytearray) -> bytearray:
    expanded = bytearray()
    for idx, value in enumerate(data):
        expanded.append(value & 0xFF)
        if idx % 3 == 2:
            expanded.append(0)
    for i in range(0, len(expanded), 4):
        tmp1 = ((expanded[i] & 0x0F) << 4) & 0xFF
        tmp2 = ((expanded[i + 1] & 0x0F) << 4) & 0xFF
        tmp3 = ((expanded[i + 2] & 0x0F) << 4) & 0xFF
        expanded[i] = (expanded[i] & 0xFF) >> 4
        expanded[i + 1] = ((expanded[i + 1] & 0xFF) >> 4) | tmp1
        expanded[i + 2] = ((expanded[i + 2] & 0xFF) >> 4) | tmp2
        expanded[i + 3] = ((expanded[i + 3] & 0xFF) >> 4) | tmp3
    pad = bytearray([0, 0, 0, 0])
    for _ in range(4):
        expanded = bytearray(pad + expanded)
    for _ in range(4):
        expanded.extend(pad)
    return expanded


def _transfer_20_to_32(data: bytearray) -> bytearray:
    expanded = bytearray()
    for idx, value in enumerate(data):
        expanded.append(value & 0xFF)
        if idx % 3 == 2:
            expanded.append(0)
    for i in range(0, len(expanded), 4):
        tmp1 = ((expanded[i] & 0x3F) << 2) & 0xFF
        tmp2 = ((expanded[i + 1] & 0x3F) << 2) & 0xFF
        tmp3 = ((expanded[i + 2] & 0x3F) << 2) & 0xFF
        expanded[i] = (expanded[i] & 0xFF) >> 6
        expanded[i + 1] = ((expanded[i + 1] & 0xFF) >> 6) | tmp1
        expanded[i + 2] = ((expanded[i + 2] & 0xFF) >> 6) | tmp2
        expanded[i + 3] = ((expanded[i + 3] & 0xFF) >> 6) | tmp3
    pad = bytearray([0, 0, 0, 0])
    for _ in range(6):
        expanded = bytearray(pad + expanded)
    for _ in range(6):
        expanded.extend(pad)
    return expanded


def _transfer_16_to_32(data: bytearray) -> bytearray:
    expanded = bytearray()
    empty = bytearray([0, 0])
    for idx, value in enumerate(data):
        expanded.append(value & 0xFF)
        if idx % 2 == 1:
            expanded.extend(empty)
    for i in range(0, len(expanded), 4):
        tmp1 = expanded[i]
        tmp2 = expanded[i + 1]
        expanded[i] = 0
        expanded[i + 1] = tmp1
        expanded[i + 2] = tmp2
        expanded[i + 3] = 0
    pad = bytearray([0, 0, 0, 0])
    for _ in range(8):
        expanded = bytearray(pad + expanded)
    for _ in range(8):
        expanded.extend(pad)
    return expanded


def _transfer_14_to_32(data: bytearray) -> bytearray:
    expanded = bytearray()
    empty = bytearray([0, 0])
    for idx, value in enumerate(data):
        expanded.append(value & 0xFF)
        if idx % 2 == 1:
            expanded.extend(empty)
    for i in range(0, len(expanded), 4):
        tmp1 = expanded[i]
        tmp2 = expanded[i + 1]
        expanded[i] = 0
        expanded[i + 1] = tmp1
        expanded[i + 2] = tmp2
        expanded[i + 3] = 0
    for i in range(0, len(expanded), 4):
        tmp = ((expanded[i + 1] & 0x01) << 7) & 0xFF
        expanded[i + 1] = ((expanded[i + 1] & 0xFF) >> 1) & 0xFF
        expanded[i + 2] = ((expanded[i + 2] & 0xFF) >> 1) | tmp
    pad = bytearray([0, 0, 0, 0])
    for _ in range(9):
        expanded = bytearray(pad + expanded)
    for _ in range(9):
        expanded.extend(pad)
    return expanded


def _transfer_12_to_32(data: bytearray) -> bytearray:
    expanded = bytearray()
    empty = bytearray([0, 0])
    for idx, value in enumerate(data):
        expanded.append(value & 0xFF)
        if idx % 2 == 1:
            expanded.extend(empty)
    for i in range(0, len(expanded), 4):
        tmp1 = expanded[i]
        tmp2 = expanded[i + 1]
        expanded[i] = 0
        expanded[i + 1] = tmp1
        expanded[i + 2] = tmp2
        expanded[i + 3] = 0
    for i in range(0, len(expanded), 4):
        tmp = ((expanded[i + 1] & 0x03) << 6) & 0xFF
        expanded[i + 1] = ((expanded[i + 1] & 0xFF) >> 2) & 0xFF
        expanded[i + 2] = ((expanded[i + 2] & 0xFF) >> 2) | tmp
    pad = bytearray([0, 0, 0, 0])
    for _ in range(10):
        expanded = bytearray(pad + expanded)
    for _ in range(10):
        expanded.extend(pad)
    return expanded


def _transfer_20_to_24(data: bytearray) -> bytearray:
    expanded = bytearray(data)
    for i in range(0, len(expanded), 3):
        tmp1 = ((expanded[i] & 0x0F) << 6) & 0xFF
        tmp2 = ((expanded[i + 1] & 0x0F) << 6) & 0xFF
        expanded[i] = ((expanded[i] & 0xFF) >> 2) & 0xFF
        expanded[i + 1] = ((expanded[i + 1] & 0xFF) >> 2) | tmp1
        expanded[i + 2] = ((expanded[i + 2] & 0xFF) >> 2) | tmp2
    pad = bytearray([0, 0, 0])
    for _ in range(2):
        expanded = bytearray(pad + expanded)
    for _ in range(2):
        expanded.extend(pad)
    return expanded


def _transfer_16_to_24(data: bytearray) -> bytearray:
    expanded = bytearray()
    empty = bytearray([0])
    for idx, value in enumerate(data):
        expanded.append(value & 0xFF)
        if idx % 2 == 1:
            expanded.extend(empty)
    for i in range(0, len(expanded), 3):
        tmp1 = ((expanded[i] & 0x0F) << 4) & 0xFF
        tmp2 = ((expanded[i + 1] & 0x0F) << 4) & 0xFF
        expanded[i] = ((expanded[i] & 0xFF) >> 4) & 0xFF
        expanded[i + 1] = ((expanded[i + 1] & 0xFF) >> 4) | tmp1
        expanded[i + 2] = ((expanded[i + 2] & 0xFF) >> 4) | tmp2
    pad = bytearray([0, 0, 0])
    for _ in range(4):
        expanded = bytearray(pad + expanded)
    for _ in range(4):
        expanded.extend(pad)
    return expanded


def _transfer_14_to_24(data: bytearray) -> bytearray:
    expanded = bytearray()
    empty = bytearray([0])
    for idx, value in enumerate(data):
        expanded.append(value & 0xFF)
        if idx % 2 == 1:
            expanded.extend(empty)
    for i in range(0, len(expanded), 3):
        tmp1 = ((expanded[i] & 0x1F) << 3) & 0xFF
        tmp2 = ((expanded[i + 1] & 0x1F) << 3) & 0xFF
        expanded[i] = ((expanded[i] & 0xFF) >> 5) & 0xFF
        expanded[i + 1] = ((expanded[i + 1] & 0xFF) >> 5) | tmp1
        expanded[i + 2] = ((expanded[i + 2] & 0xFF) >> 5) | tmp2
    pad = bytearray([0, 0, 0])
    for _ in range(5):
        expanded = bytearray(pad + expanded)
    for _ in range(5):
        expanded.extend(pad)
    return expanded


def _transfer_12_to_24(data: bytearray) -> bytearray:
    expanded = bytearray()
    empty = bytearray([0])
    for idx, value in enumerate(data):
        expanded.append(value & 0xFF)
        if idx % 2 == 1:
            expanded.extend(empty)
    for i in range(0, len(expanded), 3):
        tmp1 = ((expanded[i] & 0x3F) << 2) & 0xFF
        tmp2 = ((expanded[i + 1] & 0x3F) << 2) & 0xFF
        expanded[i] = ((expanded[i] & 0xFF) >> 6) & 0xFF
        expanded[i + 1] = ((expanded[i + 1] & 0xFF) >> 6) | tmp1
        expanded[i + 2] = ((expanded[i + 2] & 0xFF) >> 6) | tmp2
    pad = bytearray([0, 0, 0])
    for _ in range(6):
        expanded = bytearray(pad + expanded)
    for _ in range(6):
        expanded.extend(pad)
    return expanded


def _transfer_16_to_20(data: bytearray) -> bytearray:
    expanded = bytearray()
    empty = bytearray([0])
    for idx, value in enumerate(data):
        expanded.append(value & 0xFF)
        if idx % 2 == 1:
            expanded.extend(empty)
    for i in range(0, len(expanded), 3):
        tmp1 = ((expanded[i] & 0x0F) << 6) & 0xFF
        tmp2 = ((expanded[i + 1] & 0x0F) << 6) & 0xFF
        expanded[i] = ((expanded[i] & 0xFF) >> 2) & 0xFF
        expanded[i + 1] = ((expanded[i + 1] & 0xFF) >> 2) | tmp1
        expanded[i + 2] = ((expanded[i + 2] & 0xFF) >> 2) | tmp2
    pad = bytearray([0, 0, 0])
    for _ in range(2):
        expanded = bytearray(pad + expanded)
    for _ in range(2):
        expanded.extend(pad)
    return expanded


def _transfer_14_to_20(data: bytearray) -> bytearray:
    expanded = bytearray()
    empty = bytearray([0])
    for idx, value in enumerate(data):
        expanded.append(value & 0xFF)
        if idx % 2 == 1:
            expanded.extend(empty)
    for i in range(0, len(expanded), 3):
        tmp1 = ((expanded[i] & 0x1F) << 5) & 0xFF
        tmp2 = ((expanded[i + 1] & 0x1F) << 5) & 0xFF
        expanded[i] = ((expanded[i] & 0xFF) >> 3) & 0xFF
        expanded[i + 1] = ((expanded[i + 1] & 0xFF) >> 3) | tmp1
        expanded[i + 2] = ((expanded[i + 2] & 0xFF) >> 3) | tmp2
    pad = bytearray([0, 0, 0])
    for _ in range(3):
        expanded = bytearray(pad + expanded)
    for _ in range(3):
        expanded.extend(pad)
    return expanded


def _transfer_12_to_20(data: bytearray) -> bytearray:
    expanded = bytearray()
    empty = bytearray([0])
    for idx, value in enumerate(data):
        expanded.append(value & 0xFF)
        if idx % 2 == 1:
            expanded.extend(empty)
    for i in range(0, len(expanded), 3):
        tmp1 = ((expanded[i] & 0x3F) << 4) & 0xFF
        tmp2 = ((expanded[i + 1] & 0x3F) << 4) & 0xFF
        expanded[i] = ((expanded[i] & 0xFF) >> 4) & 0xFF
        expanded[i + 1] = ((expanded[i + 1] & 0xFF) >> 4) | tmp1
        expanded[i + 2] = ((expanded[i + 2] & 0xFF) >> 4) | tmp2
    pad = bytearray([0, 0, 0])
    for _ in range(4):
        expanded = bytearray(pad + expanded)
    for _ in range(4):
        expanded.extend(pad)
    return expanded


def _transfer_14_to_16(data: bytearray) -> bytearray:
    expanded = bytearray(data)
    for i in range(0, len(expanded), 2):
        tmp = ((expanded[i] & 0x01) << 7) & 0xFF
        expanded[i] = ((expanded[i] & 0xFF) >> 1) & 0xFF
        expanded[i + 1] = ((expanded[i + 1] & 0xFF) >> 1) | tmp
    pad = bytearray([0, 0])
    expanded = bytearray(pad + expanded)
    expanded.extend(pad)
    return expanded


def _transfer_12_to_16(data: bytearray) -> bytearray:
    expanded = bytearray(data)
    for i in range(0, len(expanded), 2):
        tmp = ((expanded[i] & 0x03) << 6) & 0xFF
        expanded[i] = ((expanded[i] & 0xFF) >> 2) & 0xFF
        expanded[i + 1] = ((expanded[i + 1] & 0xFF) >> 2) | tmp
    pad = bytearray([0, 0, 0, 0])
    expanded = bytearray(pad + expanded)
    expanded.extend(pad)
    return expanded


def _transfer_12_to_14(data: bytearray) -> bytearray:
    expanded = bytearray(data)
    for i in range(0, len(expanded), 2):
        tmp = ((expanded[i] & 0x01) << 7) & 0xFF
        expanded[i] = ((expanded[i] & 0xFF) >> 1) & 0xFF
        expanded[i + 1] = ((expanded[i + 1] & 0xFF) >> 1) | tmp
    pad = bytearray([0, 0])
    expanded = bytearray(pad + expanded)
    expanded.extend(pad)
    return expanded


_TRANSFER_DISPATCH: Dict[Tuple[int, int], Callable[[bytearray], bytearray]] = {
    (24, 32): _transfer_24_to_32,
    (20, 32): _transfer_20_to_32,
    (16, 32): _transfer_16_to_32,
    (14, 32): _transfer_14_to_32,
    (12, 32): _transfer_12_to_32,
    (20, 24): _transfer_20_to_24,
    (16, 24): _transfer_16_to_24,
    (14, 24): _transfer_14_to_24,
    (12, 24): _transfer_12_to_24,
    (16, 20): _transfer_16_to_20,
    (14, 20): _transfer_14_to_20,
    (12, 20): _transfer_12_to_20,
    (14, 16): _transfer_14_to_16,
    (12, 16): _transfer_12_to_16,
    (12, 14): _transfer_12_to_14,
}


# ---------------------------------------------------------------------------
# Rotation helpers
# ---------------------------------------------------------------------------


def bytes_to_matrix(data: Sequence[int], height: int) -> List[List[bool]]:
    eff_height = alias_height(height)
    columns = len(data) // bytes_per_column(eff_height)
    matrix = [[False for _ in range(columns)] for _ in range(eff_height)]
    step = bytes_per_column(eff_height)
    for col in range(columns):
        for byte_index in range(step):
            value = data[col * step + byte_index] & 0xFF
            for bit in range(8):
                row = byte_index * 8 + bit
                if row >= eff_height:
                    break
                matrix[row][col] = bool(value & (1 << (7 - bit)))
    return matrix


def matrix_to_bytes(matrix: Sequence[Sequence[bool]]) -> bytearray:
    height = len(matrix)
    columns = len(matrix[0]) if matrix else 0
    step = bytes_per_column(height)
    data = bytearray(columns * step)
    for col in range(columns):
        for byte_index in range(step):
            value = 0
            for bit in range(8):
                row = byte_index * 8 + bit
                if row >= height:
                    break
                if matrix[row][col]:
                    value |= 1 << (7 - bit)
            data[col * step + byte_index] = value & 0xFF
    return data


def rotate_matrix_90(matrix: Sequence[Sequence[bool]]) -> List[List[bool]]:
    row_count = len(matrix)
    col_count = len(matrix[0]) if matrix else 0
    rotated = [[False for _ in range(row_count)] for _ in range(col_count)]
    for r in range(row_count):
        for c in range(col_count):
            rotated[c][row_count - 1 - r] = matrix[r][c]
    return rotated


def rotate_bytes(degree: int, data: bytearray, height: int) -> bytearray:
    normalized = degree % 360
    if normalized == 0:
        return bytearray(data)
    matrix = bytes_to_matrix(data, height)
    if normalized == 90:
        rotated = rotate_matrix_90(matrix)
    elif normalized == 180:
        rotated = rotate_matrix_90(rotate_matrix_90(matrix))
    elif normalized == 270:
        rotated = rotate_matrix_90(rotate_matrix_90(rotate_matrix_90(matrix)))
    else:
        raise DataError(f"Unsupported rotation {degree}")
    return matrix_to_bytes(rotated)


# ---------------------------------------------------------------------------
# Centering helpers
# ---------------------------------------------------------------------------


def _center_columns_once(data: bytearray, height: int, target_width: int, rotation: int = 0) -> bytearray:
    if rotation in (90, 270):
        effective_width = height  # Swap for rotated content
        return process_bytes_centered(data, height, effective_width)
    eff_height = alias_height(height)
    bpc = bytes_per_column(eff_height)
    column_count = len(data) // bpc
    rest = target_width - column_count
    if rest <= 0:
        return data
    left = rest // 2
    right = rest - left
    result = add_empty_columns(data, eff_height, left, True)
    return add_empty_columns(result, eff_height, right, False)


def process_bytes_centered(data: bytearray, height: int, target_width: int) -> bytearray:
    result = _center_columns_once(data, height, target_width)
    result = rotate_bytes(90, result, target_width)
    result = trim_empty_columns(result, target_width)
    result = _center_columns_once(result, target_width, target_width)
    result = rotate_bytes(270, result, target_width)
    result = trim_empty_columns(result, target_width)
    return result


# ---------------------------------------------------------------------------
# Static segmentation helpers
# ---------------------------------------------------------------------------


def check_segment(
    current: bytearray,
    new_data: bytearray,
    show_width: int,
    height: int,
    spacing: int,
) -> Tuple[bytearray, int]:
    eff_height = alias_height(height)
    bpc = bytes_per_column(eff_height)
    result = bytearray() if current is None else bytearray(current)
    start_index = len(result)
    if not result:
        result.extend(new_data)
        return result, 0
    current_cols = (len(result) // bpc) % show_width
    new_cols = len(new_data) // bpc
    if current_cols == 0:
        start_index = len(result)
        result.extend(new_data)
        return result, start_index
    rest = show_width - current_cols
    if rest < new_cols + spacing:
        result.extend(blank_column(eff_height) * rest)
        start_index = len(result)
        result.extend(new_data)
    else:
        if spacing > 0:
            result.extend(blank_column(eff_height) * spacing)
        start_index = len(result)
        result.extend(new_data)
    return result, start_index


def _split_chunks(data: bytearray, chunk_size: int) -> List[bytearray]:
    if chunk_size <= 0:
        return [bytearray(data)]
    chunks: List[bytearray] = []
    for idx in range(0, len(data), chunk_size):
        chunk = bytearray(data[idx : idx + chunk_size])
        chunks.append(chunk)
    if not chunks:
        chunks.append(bytearray())
    return chunks


def get_centered_data_bytes(data: bytearray, height: int, show_width: int) -> bytearray:
    eff_height = alias_height(height)
    bpc = bytes_per_column(eff_height)
    chunk_size = show_width * bpc
    chunks = _split_chunks(data, chunk_size)
    centered = [
        _deal_data_with_centered(chunk, height, show_width)
        for chunk in chunks
    ]
    return concat_bytes(*centered)


def _deal_data_with_centered(chunk: bytearray, height: int, show_width: int) -> bytearray:
    eff_height = alias_height(height)
    trimmed = trim_empty_columns(chunk, height)
    return _deal_segment_result(trimmed, eff_height, show_width)


def _deal_segment_result(data: bytearray, height: int, show_width: int) -> bytearray:
    bpc = bytes_per_column(height)
    if not data:
        return add_empty_columns(bytearray(), height, show_width, False)
    total_cols = len(data) // bpc
    rest = total_cols % show_width
    if rest == 0:
        return data
    if total_cols < show_width:
        pad = show_width - total_cols
        left = pad // 2
        right = pad - left
        data = add_empty_columns(data, height, left, True)
        return add_empty_columns(data, height, right, False)
    aligned_len = (total_cols - rest) * bpc
    base = bytearray(data[:aligned_len])
    remainder = bytearray(data[aligned_len:])
    pad = show_width - (len(remainder) // bpc)
    left = pad // 2
    right = pad - left
    remainder = add_empty_columns(remainder, height, left, True)
    remainder = add_empty_columns(remainder, height, right, False)
    return base + remainder
