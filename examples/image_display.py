"""
Example: Image Display

This example demonstrates how to display images on a CoolLEDux device.
"""

import asyncio
from PIL import Image
from coolledux_sdk import CoolLEDuxController
from coolledux_sdk.models.programs import GraffitiProgram, ProgramType
from coolledux_sdk.image.processor import ImageProcessor


async def main():
    """Display image on CoolLEDux device"""
    
    # Initialize controller
    controller = CoolLEDuxController()
    controller.set_device_dimensions(96, 16)
    
    # Connect to device
    device_address = "01:00:00:C0:99:7B"  # Replace with your device address
    print(f"Connecting to {device_address}...")
    
    try:
        await controller.connect(device_address)
        print("Connected!")
        
        # Load and process image
        image_path = "examples/image3.png"  # Replace with your image path
        print(f"Loading image: {image_path}")

        image = Image.open(image_path)

        # Resize image to fit display (optionally keep aspect ratio)
        keep_aspect_ratio = True  # Change to True to preserve aspect ratio and center the image
        image = ImageProcessor.resize_image_with_aspect_ratio(image, 96, 16, keep_aspect_ratio=keep_aspect_ratio)

        # Convert image to draw items
        draw_items = ImageProcessor.get_draw_items_from_image(image)

        # Create graffiti program
        program = GraffitiProgram(
            program_id=0,
            program_type=ProgramType.GRAFFITI,
            draw_items=draw_items,
            keep_aspect_ratio=keep_aspect_ratio,
        )
        
        # Send program to device
        print("Sending image to device...")
        controller.start_set_program()
        controller.add_program(program)
        await controller.finish_set_program()
        
        print("Image sent successfully!")
        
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
