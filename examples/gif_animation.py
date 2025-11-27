"""
Example: GIF Animation Display

This example demonstrates how to display animated GIFs on a CoolLEDux device.
"""

import asyncio
from coolledux_sdk import CoolLEDuxController
from coolledux_sdk.image.gif_handler import GifHandler
from coolledux_sdk.image.processor import ImageProcessor
from coolledux_sdk.models.programs import AnimationProgram, GraffitiProgram, ProgramType


async def main():
    """Display animated GIF on CoolLEDux device"""
    
    # Initialize controller
    controller = CoolLEDuxController()
    controller.set_device_dimensions(96, 16)
    
    # Connect to device
    device_address = "01:00:00:C0:99:7B"  # Replace with your device address
    print(f"Connecting to {device_address}...")
    
    try:
        await controller.connect(device_address)
        print("Connected!")
        
        # Load GIF
        gif_path = "examples/animation.gif"  # Replace with your GIF path
        print(f"Loading GIF: {gif_path}")
        
        # Extract frames
        frames = GifHandler.extract_frames(gif_path)
        print(f"Extracted {len(frames)} frames")
        
        # Resize frames to fit display (optionally keep aspect ratio)
        keep_aspect_ratio = False  # Change to True to preserve aspect ratio and center the animation
        frames = GifHandler.resize_gif_frames(frames, 96, 16, keep_aspect_ratio=keep_aspect_ratio)
        
        # Create animation program
        print("Sending animation to device...")
        controller.start_set_program()
        
        # Extract draw items from all frames
        animation_frames = []
        for i, frame in enumerate(frames):
            print(f"  Processing frame {i+1}/{len(frames)}")
            draw_items = ImageProcessor.get_draw_items_from_image(frame.image)
            animation_frames.append(draw_items)

        # Create single animation program
        program = AnimationProgram(
            program_id=0,
            program_type=ProgramType.ANIMATION,
            name="GIF Animation",
            frames=animation_frames,
            frame_duration=100,  # 100ms per frame
            loop=True,
            keep_aspect_ratio=keep_aspect_ratio
        )

        controller.add_program(program)
        
        await controller.finish_set_program()
        print("Animation sent successfully!")
        
        # Wait before disconnecting
        await asyncio.sleep(10)
        
    except FileNotFoundError:
        print(f"Error: GIF file not found")
    except Exception as e:
        print(f"Error: {e}")
    finally:
        # Disconnect
        await controller.disconnect()
        print("Disconnected")


if __name__ == "__main__":
    asyncio.run(main())
