# CoolLEDux SDK Python

A comprehensive Python SDK for controlling CoolLEDux LED display devices via Bluetooth Low Energy (BLE). This is a complete port of the original Java SDK with Pythonic improvements and modern async/await architecture.

**Status:** ✅ **Production Ready** | **Version:** 1.0.0 | **Python:** 3.8+

---

## Table of Contents

- [Features](#features)
- [Installation](#installation)
- [Quick Start](#quick-start)
- [Usage Examples](#usage-examples)
- [API Documentation](#api-documentation)
- [Testing](#testing)
- [Project Structure](#project-structure)
- [Requirements](#requirements)
- [Contributing](#contributing)
- [License](#license)

---

## Features

### Core Functionality
- ✅ **Device Connection** - Connect to CoolLEDux devices via Bluetooth
- ✅ **Power Control** - Turn device on/off
- ✅ **Brightness Control** - Adjust brightness (0-255)
- ✅ **Display Modes** - Support for flip/mirror modes
- ✅ **Password Management** - Verify and set device passwords
- ✅ **Time Synchronization** - Sync device time with system
- ✅ **Device Information** - Retrieve device status and capabilities

### Program Management
- ✅ **Text Display** - Display scrolling and static text
- ✅ **Image Display** - Show static images (graffiti mode)
- ✅ **Animations** - Display animated sequences
- ✅ **Mixed Content** - Combine text, images, and animations
- ✅ **Program Sessions** - Manage multiple programs

### Image Processing
- ✅ **Image Loading** - Load images from files
- ✅ **Resizing** - Resize with aspect ratio preservation
- ✅ **Rotation** - Rotate images (0°, 90°, 180°, 270°)
- ✅ **Flipping** - Horizontal and vertical flips
- ✅ **GIF Support** - Extract and display animated GIFs
- ✅ **Color Processing** - RGB888 to RGB444 conversion

### Communication
- ✅ **BLE Support** - Cross-platform Bluetooth Low Energy
- ✅ **Device Discovery** - Scan and find devices
- ✅ **Packet Management** - Automatic packet handling with retries
- ✅ **Error Handling** - Comprehensive error recovery
- ✅ **Callbacks** - Event-based data and response handling

### Quality Assurance
- ✅ **97 Unit + Parity Tests** - Comprehensive coverage plus Android golden fixtures ([`tests/test_text_formatter_parity.py`](tests/test_text_formatter_parity.py))
- ✅ **Type Hints** - Full type annotation coverage
- ✅ **Documentation** - 1000+ lines of API docs (now including the [`Text Formatter Parity Guide`](analysis/text_formatter_parity.md))
- ✅ **Examples** - 5 complete, runnable examples
- ✅ **Benchmarks** - 20+ performance tests

---

## Installation

### Prerequisites
- Python 3.8 or higher
- pip package manager
- Bluetooth hardware support

### From Source

```bash
# Clone the repository
git clone https://github.com/yourusername/coolledux-controller.git
cd coolledux-controller

# Install dependencies
pip install -r requirements.txt
```

### Dependencies
- **Pillow** (>=9.0.0) - Image processing
- **bleak** (>=0.20.0) - Bluetooth Low Energy communication
- **numpy** (>=1.21.0) - Numerical operations
- **pytest** (>=7.0.0) - Testing framework

---

## Quick Start

### Basic Text Display

```python
import asyncio
from coolledux_sdk import CoolLEDuxController
from coolledux_sdk.models.display_items import TextEmojiItem
from coolledux_sdk.models.programs import TextProgram
from coolledux_sdk.models.enums import TextShowMode

async def main():
    # Initialize controller
    controller = CoolLEDuxController()
    controller.set_device_dimensions(64, 16)
    
    # Connect to device
    await controller.connect("AA:BB:CC:DD:EE:FF")
    
    # Create text item
    text_item = TextEmojiItem(
        is_text=True,
        image_id=0,
        text="Hello World!",
        color=0xFF0000,  # Red
        is_bold=True,
        rotate=0,
        text_size=16
    )
    
    # Create and send program
    program = TextProgram(
        items=[text_item],
        mode=TextShowMode.SCROLL_LEFT,
        speed=200,
        stay_time=3000
    )
    
    controller.start_set_program()
    controller.add_program(program)
    await controller.finish_set_program()
    
    # Disconnect
    await controller.disconnect()

# Run the example
asyncio.run(main())
```

### Device Control

```python
import asyncio
from coolledux_sdk import CoolLEDuxController

async def main():
    controller = CoolLEDuxController()
    await controller.connect("AA:BB:CC:DD:EE:FF")
    
    # Power control
    await controller.turn_on()
    await controller.set_brightness(200)
    
    # Get device info
    info = await controller.get_device_info()
    print(f"Battery: {info.battery_level}%")
    
    # Power off
    await controller.turn_off()
    await controller.disconnect()

asyncio.run(main())
```

### Device Discovery

```python
import asyncio
from coolledux_sdk.communication.bluetooth_handler import BluetoothHandler

async def main():
    handler = BluetoothHandler()
    
    # Scan for devices
    devices = await handler.scan_devices(timeout_sec=10)
    
    for device in devices:
        print(f"Found: {device.name} ({device.address})")
    
    # Find specific device
    device = await handler.find_device("CoolLED-1234")
    if device:
        print(f"Device found: {device.address}")

asyncio.run(main())
```

---

## Usage Examples

The project includes 5 complete, runnable examples:

### 1. Basic Text Display
**File:** [`examples/basic_text_display.py`](examples/basic_text_display.py)

Demonstrates how to display scrolling text on the device.

```bash
python examples/basic_text_display.py
```

### 2. Image Display
**File:** [`examples/image_display.py`](examples/image_display.py)

Shows how to load, process, and display images.

```bash
python examples/image_display.py
```

### 3. Device Control
**File:** [`examples/device_control.py`](examples/device_control.py)

Demonstrates device control operations (power, brightness, flip, time sync).

```bash
python examples/device_control.py
```

### 4. GIF Animation
**File:** [`examples/gif_animation.py`](examples/gif_animation.py)

Shows how to extract and display animated GIFs.

```bash
python examples/gif_animation.py
```

### 5. Device Discovery
**File:** [`examples/device_discovery.py`](examples/device_discovery.py)

Demonstrates Bluetooth device discovery and scanning.

```bash
python examples/device_discovery.py
```

---

## API Documentation

Complete API documentation is available in [`API_DOCUMENTATION.md`](API_DOCUMENTATION.md).

### Core Classes

#### CoolLEDuxController
Main controller class for device management.

**Key Methods:**
- `connect(device_address)` - Connect to device
- `disconnect()` - Disconnect from device
- `turn_on()` / `turn_off()` - Power control
- `set_brightness(value)` - Brightness control (0-255)
- `set_flip(mode)` - Set flip/mirror mode
- `get_device_info()` - Get device information
- `start_set_program()` - Start program session
- `add_program(program)` - Add program to session
- `finish_set_program()` - Send programs to device

#### BluetoothHandler
Bluetooth communication handler.

**Key Methods:**
- `scan_devices(timeout_sec)` - Scan for devices
- `find_device(name, timeout_sec)` - Find device by name
- `set_service_uuid(uuid)` - Set BLE service UUID
- `set_char_uuid(uuid)` - Set BLE characteristic UUID

#### Program Classes
- `TextProgram` - Text display program (supports emoji)
- `GraffitiProgram` - Static image program
- `AnimationProgram` - Animated sequence program
- `MixedProgram` - Mixed content program

#### Utility Classes
- `HexUtils` - Hexadecimal conversion
- `BaseUtils` - Data type conversions
- `ColorUtils` - Color manipulation
- `ImageProcessor` - Image processing
- `GifHandler` - GIF animation handling

---

## Testing

### Run All Tests

```bash
pytest tests/ -v
```

### Run Specific Test Module

```bash
pytest tests/test_utils.py -v
pytest tests/test_models.py -v
pytest tests/test_communication.py -v
pytest tests/test_text_formatter_parity.py -v  # Android golden fixtures
```

### Run with Coverage

```bash
pytest tests/ --cov=coolledux_sdk
```

### Test Results

```
============================= 97 passed in 0.18s ==============================

Highlights:
- Font transfer + rotation coverage: tests/test_font_processing.py
- Static segmentation coverage: tests/test_text_formatter_static.py
- Android parity harness: tests/test_text_formatter_parity.py
```

See [`analysis/text_formatter_parity.md`](analysis/text_formatter_parity.md) for details on
recording additional fixtures and keeping the parity suite up to date.

---

## Performance Benchmarks

Run performance benchmarks:

```bash
python benchmarks/performance_benchmarks.py
```

**Benchmark Categories:**
- Hex Conversion (3 benchmarks)
- Base Utils (3 benchmarks)
- Color Utils (4 benchmarks)
- CRC Calculation (2 benchmarks)
- Image Processing (5 benchmarks)
- Data Conversion (4 benchmarks)

**Sample Results:**
- hex_to_bytes: ~0.1ms per 1600 characters
- bytes_to_hex: ~0.05ms per 800 bytes
- rgb_to_rgb444: ~0.001ms per operation
- resize_with_aspect_ratio: ~1-2ms per operation

---

## Project Structure

```
coolledux-controller/
├── coolledux_sdk/                    # Main SDK package
│   ├── __init__.py
│   ├── core/                         # Core functionality
│   │   ├── controller.py            # Main controller
│   │   ├── exceptions.py            # Custom exceptions
│   │   ├── logger.py                # Logging utilities
│   │   └── types.py                 # Type definitions
│   ├── communication/                # Communication layer
│   │   ├── bluetooth_handler.py     # BLE handler
│   │   ├── packet.py                # Packet classes
│   │   └── transport.py             # Transport abstraction
│   ├── models/                       # Data models
│   │   ├── device.py                # Device info
│   │   ├── display_items.py         # Display items
│   │   ├── enums.py                 # Enumerations
│   │   ├── programs.py              # Program classes
│   │   └── responses.py             # Response classes
│   ├── utils/                        # Utility functions
│   │   ├── base_utils.py            # Base utilities
│   │   ├── color_utils.py           # Color utilities
│   │   └── hex_utils.py             # Hex utilities
│   ├── image/                        # Image processing
│   │   ├── gif_handler.py           # GIF handling
│   │   └── processor.py             # Image processing
│   └── protocol/                     # Protocol implementation
│       ├── crc.py                   # CRC calculation
│       ├── data_creator.py          # Data creation
│       ├── data_sender.py           # Data sender
│       └── packet_builder.py        # Packet builder
├── tests/                            # Test suite
│   ├── test_communication.py        # Communication tests
│   ├── test_models.py               # Model tests
│   └── test_utils.py                # Utility tests
├── examples/                         # Usage examples
│   ├── basic_text_display.py
│   ├── device_control.py
│   ├── device_discovery.py
│   ├── gif_animation.py
│   └── image_display.py
├── benchmarks/                       # Performance benchmarks
│   └── performance_benchmarks.py
├── API_DOCUMENTATION.md             # Complete API docs
├── PHASE5_SUMMARY.md                # Phase 5 summary
├── PROJECT_COMPLETION_SUMMARY.md    # Project summary
├── README.md                        # This file
├── requirements.txt                 # Dependencies
└── setup.py                         # Package setup
```

---

## Requirements

### System Requirements
- Python 3.8 or higher
- Bluetooth hardware support
- 50MB disk space

### Python Dependencies
```
Pillow>=9.0.0
bleak>=0.20.0
numpy>=1.21.0
pytest>=7.0.0
pytest-asyncio>=0.21.0
```

### Optional Dependencies
```
black>=22.0.0          # Code formatting
mypy>=0.990            # Type checking
pytest-cov>=3.0.0      # Coverage reporting
```

---

## Configuration

### Device Dimensions
Set the display dimensions before connecting:

```python
controller.set_device_dimensions(64, 16)  # 64 columns, 16 rows
```

### Bluetooth UUIDs
Configure custom BLE service and characteristic UUIDs:

```python
handler = BluetoothHandler()
handler.set_service_uuid("12345678-1234-5678-1234-567812345678")
handler.set_char_uuid("87654321-4321-8765-4321-876543218765")
```

### Logging
Enable/disable logging:

```python
from coolledux_sdk.core.logger import SdkLogger

SdkLogger.set_enabled(True)
SdkLogger.set_level("DEBUG")
```

---

## Best Practices

### 1. Always Use Async/Await
```python
# ✅ Correct
await controller.connect(address)

# ❌ Incorrect
controller.connect(address)  # This won't work
```

### 2. Set Callbacks Before Connecting
```python
def on_data_sent(data):
    print(f"Sent {len(data)} bytes")

controller.set_send_data_listener(on_data_sent)
await controller.connect(address)
```

### 3. Handle Exceptions
```python
try:
    await controller.connect(address)
except ConnectionError as e:
    print(f"Connection failed: {e}")
except Exception as e:
    print(f"Error: {e}")
```

### 4. Always Disconnect
```python
try:
    await controller.connect(address)
    # ... do work ...
finally:
    await controller.disconnect()
```

### 5. Validate Input
```python
# Validate brightness value
if not 0 <= brightness <= 255:
    raise ValueError("Brightness must be 0-255")

await controller.set_brightness(brightness)
```

---

## Troubleshooting

### Connection Issues

**Problem:** Cannot find device
- **Solution:** Ensure device is powered on and in pairing mode
- **Solution:** Check Bluetooth is enabled on your system
- **Solution:** Try scanning with `scan_devices()` first

**Problem:** Connection timeout
- **Solution:** Increase timeout value in `connect()`
- **Solution:** Check device is within Bluetooth range
- **Solution:** Try reconnecting

### Data Transmission Issues

**Problem:** Data not received by device
- **Solution:** Verify device address is correct
- **Solution:** Check packet size limits
- **Solution:** Ensure device is connected

**Problem:** Slow transmission
- **Solution:** Check signal strength
- **Solution:** Reduce packet size
- **Solution:** Check for interference

### Image Processing Issues

**Problem:** Image not displaying correctly
- **Solution:** Verify image format (PNG, JPG, GIF)
- **Solution:** Check image dimensions
- **Solution:** Ensure color space is RGB

---

## Contributing

Contributions are welcome! Please follow these guidelines:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

### Development Setup

```bash
# Clone repository
git clone https://github.com/yourusername/coolledux-controller.git
cd coolledux-controller

# Create virtual environment
python -m venv venv
source venv/bin/activate  # On Windows: venv\Scripts\activate

# Install dependencies
pip install -r requirements.txt

# Run tests
pytest tests/ -v

# Run benchmarks
python benchmarks/performance_benchmarks.py
```

---

## Documentation

- **API Documentation:** [`API_DOCUMENTATION.md`](API_DOCUMENTATION.md)
- **Phase 5 Summary:** [`PHASE5_SUMMARY.md`](PHASE5_SUMMARY.md)
- **Project Summary:** [`PROJECT_COMPLETION_SUMMARY.md`](PROJECT_COMPLETION_SUMMARY.md)
- **Implementation Guide:** [`IMPLEMENTATION_SUMMARY.md`](IMPLEMENTATION_SUMMARY.md)
- **Porting Guide:** [`PORTING_GUIDE.md`](PORTING_GUIDE.md)
- **Text Formatter Parity Guide:** [`analysis/text_formatter_parity.md`](analysis/text_formatter_parity.md)

---

## Version History

### Version 1.0.0 (Current)
- ✅ Complete SDK implementation
- ✅ All core features implemented
- ✅ 73 unit tests (100% passing)
- ✅ Complete API documentation
- ✅ 5 usage examples
- ✅ Performance benchmarks
- ✅ Production ready

---

## License

This project is licensed under the MIT License - see the LICENSE file for details.

---

## Support

For issues, questions, or suggestions:

1. Check the [API Documentation](API_DOCUMENTATION.md)
2. Review the [Examples](examples/)
3. Check [Troubleshooting](#troubleshooting) section
4. Open an issue on GitHub

---

## Acknowledgments

This project is a Python port of the original CoolLEDux Java SDK, adapted for Python with modern async/await architecture and Pythonic improvements.

---

## Quick Links

- 📚 [API Documentation](API_DOCUMENTATION.md)
- 💡 [Usage Examples](examples/)
- 🧪 [Test Suite](tests/)
- 📊 [Performance Benchmarks](benchmarks/)
- 📋 [Project Summary](PROJECT_COMPLETION_SUMMARY.md)

---

**Status:** ✅ Production Ready | **Version:** 1.0.0 | **Python:** 3.8+ | **License:** MIT

For the latest updates and information, visit the project repository.
