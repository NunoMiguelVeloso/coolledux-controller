"""
Example: Basic Text Display

This example demonstrates how to display text on a CoolLEDux device.
"""

import asyncio
from coolledux_sdk import CoolLEDuxController
from coolledux_sdk.models.programs import TextProgram


async def main():
    """Display text on CoolLEDux device"""
    
    # Initialize controller
    controller = CoolLEDuxController()
    
    # Set device dimensions (96x16 is common)
    controller.set_device_dimensions(96, 16)
    
    # Connect to device
    device_address = "01:00:00:C0:99:7B"  # Replace with your device address
    print(f"Connecting to {device_address}...")
    
    try:
        await controller.connect(device_address)
        print("Connected!")
        
        # Create text program with emoji
        # Note: Emojis are automatically handled by TextProgram.
        # The SDK will attempt to render emojis using system emoji fonts
        # (Noto Color Emoji, Apple Color Emoji, Segoe UI Emoji, etc.)
        from coolledux_sdk.models.programs import ProgramType
        program = TextProgram(
            program_id=1,
            program_type=ProgramType.TEXT,
            text="😊 Hello World!",
            font_size=12,
            is_bold=True,
            color=0xFF0000,  # Red color
            show_mode=1,  # Static display
            rotation=0
        )
        
        # Send program to device
        print("Sending program to device...")
        controller.start_set_program()
        controller.add_program(program)
        await controller.finish_set_program()
        
        print("Program sent successfully!")
        
        # Wait a bit before disconnecting
        await asyncio.sleep(5)
        
    except Exception as e:
        print(f"Error: {e}")
    finally:
        # Disconnect
        await controller.disconnect()
        print("Disconnected")


if __name__ == "__main__":
    asyncio.run(main())
