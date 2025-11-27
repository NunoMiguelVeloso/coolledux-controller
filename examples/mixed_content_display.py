"""
Example: Mixed Content Display

This example demonstrates how to display mixed content (text and images) on a CoolLEDux device.
"""

import asyncio
from PIL import Image
from coolledux_sdk import CoolLEDuxController
from coolledux_sdk.models.programs import MixedProgram, ProgramType
from coolledux_sdk.models.display_items import TextEmojiItem, DrawItem
from coolledux_sdk.image.processor import ImageProcessor


async def main():
    """Display mixed content on CoolLEDux device"""

    # Initialize controller
    controller = CoolLEDuxController()
    controller.set_device_dimensions(96, 16)

    # Connect to device
    device_address = "01:00:00:C0:99:7B"  # Replace with your device address
    print(f"Connecting to {device_address}...")

    try:
        await controller.connect(device_address)
        print("Connected!")

        # Create content items
        content_items = []

        # Add text item
        text_item = TextEmojiItem(
            is_text=True,
            text="Hello",
            color=0xFF0000,  # Red
            is_bold=True,
            text_size=16
        )
        content_items.append(text_item)

        # Add emoji item
        emoji_item = TextEmojiItem(
            is_text=False,
            text="😊",
            color=0x00FF00,  # Green
            text_size=16
        )
        content_items.append(emoji_item)

        # Load and process small image
        image_path = "examples/image3.png"  # Replace with your image path
        print(f"Loading image: {image_path}")

        image = Image.open(image_path)

        # Resize image to fit (smaller for mixed content)
        keep_aspect_ratio = True
        image = ImageProcessor.resize_image_with_aspect_ratio(image, 32, 16, keep_aspect_ratio=keep_aspect_ratio)

        # Convert image to draw item
        draw_items = ImageProcessor.get_draw_items_from_image(image)
        if draw_items:
            content_items.append(draw_items[0])  # Add first frame/item

        # Create mixed program
        program = MixedProgram(
            program_id=2,
            program_type=ProgramType.MIXED,
            content_items=content_items,
            speed=1,
            duration=10  # 10 seconds
        )

        # Send program to device
        print("Sending mixed content to device...")
        controller.start_set_program()
        controller.add_program(program)
        await controller.finish_set_program()

        print("Mixed content sent successfully!")

        # Wait before disconnecting
        await asyncio.sleep(5)

    except FileNotFoundError:
        print(f"Error: Image file not found")
    except Exception as e:
        print(f"Error: {e}")
    finally:
        # Disconnect
        await controller.disconnect()
        print("Disconnected")


if __name__ == "__main__":
    asyncio.run(main())