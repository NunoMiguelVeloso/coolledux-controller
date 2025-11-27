"""
Logging utilities for the CoolLEDux SDK.

Provides debug, info, warning, and error logging with optional stack trace printing.
"""

import logging
import traceback
from enum import Enum
from typing import Optional


class LogLevel(Enum):
    """Log level enumeration."""

    DEBUG = logging.DEBUG
    INFO = logging.INFO
    WARNING = logging.WARNING
    ERROR = logging.ERROR


class SdkLogger:
    """Logger for CoolLEDux SDK with conditional logging support."""

    _logger: Optional[logging.Logger] = None
    _enabled: bool = True
    _log_level: LogLevel = LogLevel.INFO

    @classmethod
    def initialize(
        cls,
        name: str = "coolledux_sdk",
        level: LogLevel = LogLevel.INFO,
        enabled: bool = True,
    ) -> None:
        """
        Initialize the logger.

        Args:
            name: Logger name
            level: Logging level
            enabled: Whether logging is enabled
        """
        cls._logger = logging.getLogger(name)
        cls._logger.setLevel(level.value)
        cls._log_level = level
        cls._enabled = enabled

        # Create console handler if not already present
        if not cls._logger.handlers:
            handler = logging.StreamHandler()
            formatter = logging.Formatter(
                "%(asctime)s - %(name)s - %(levelname)s - %(message)s"
            )
            handler.setFormatter(formatter)
            cls._logger.addHandler(handler)

    @classmethod
    def _ensure_initialized(cls) -> None:
        """Ensure logger is initialized."""
        if cls._logger is None:
            cls.initialize()

    @classmethod
    def debug(cls, message: str, *args, **kwargs) -> None:
        """Log debug message."""
        if cls._enabled:
            cls._ensure_initialized()
            cls._logger.debug(message, *args, **kwargs)

    @classmethod
    def info(cls, message: str, *args, **kwargs) -> None:
        """Log info message."""
        if cls._enabled:
            cls._ensure_initialized()
            cls._logger.info(message, *args, **kwargs)

    @classmethod
    def warning(cls, message: str, *args, **kwargs) -> None:
        """Log warning message."""
        if cls._enabled:
            cls._ensure_initialized()
            cls._logger.warning(message, *args, **kwargs)

    @classmethod
    def error(cls, message: str, *args, **kwargs) -> None:
        """Log error message."""
        if cls._enabled:
            cls._ensure_initialized()
            cls._logger.error(message, *args, **kwargs)

    @classmethod
    def print_stack_trace(cls, exception: Optional[Exception] = None) -> None:
        """
        Print stack trace for debugging.

        Args:
            exception: Exception to print stack trace for, or None for current stack
        """
        if cls._enabled:
            if exception:
                cls.error(f"Exception: {exception}")
                cls.error(traceback.format_exc())
            else:
                cls.debug(traceback.format_stack().__str__())

    @classmethod
    def set_enabled(cls, enabled: bool) -> None:
        """Enable or disable logging."""
        cls._enabled = enabled

    @classmethod
    def is_enabled(cls) -> bool:
        """Check if logging is enabled."""
        return cls._enabled

    @classmethod
    def set_level(cls, level: LogLevel) -> None:
        """Set logging level."""
        cls._log_level = level
        cls._ensure_initialized()
        cls._logger.setLevel(level.value)
