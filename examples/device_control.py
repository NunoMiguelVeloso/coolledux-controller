"""
Example: Device Control

This example demonstrates how to control device settings like power, brightness, etc.
"""

import asyncio
from coolledux_sdk import CoolLEDuxController


async def main():
    """Control CoolLEDux device settings"""
    
    # Initialize controller
    controller = CoolLEDuxController()
    controller.set_device_dimensions(64, 16)
    
    # Connect to device
    device_address = "01:00:00:C0:99:7B"  # Replace with your device address
    print(f"Connecting to {device_address}...")
    
    try:
        await controller.connect(device_address)
        print("Connected!")
        
        # Get device information
        print("\nGetting device information...")
        info = await controller.get_device_info()
        if info:
            print(f"  Battery Level: {info.battery_level}%")
            print(f"  Signal Strength: {info.signal_strength}")
            print(f"  Power State: {'On' if info.power_state else 'Off'}")
            print(f"  Brightness: {info.brightness}")
            print(f"  Temperature: {info.temperature}°C")
        
        # Power control
        print("\nTurning device on...")
        await controller.turn_on()
        await asyncio.sleep(1)
        
        # Brightness control
        print("Setting brightness to 200...")
        await controller.set_brightness(200)
        await asyncio.sleep(1)
        
        print("Setting brightness to 100...")
        await controller.set_brightness(100)
        await asyncio.sleep(1)
        
        # Flip/mirror mode
        print("Setting flip mode...")
        await controller.set_flip(1)
        await asyncio.sleep(1)
        
        # Synchronize time
        print("Synchronizing device time...")
        await controller.synchronize_time()
        
        # Power off
        print("Turning device off...")
        await controller.turn_off()
        
        print("\nDevice control completed!")
        
    except Exception as e:
        print(f"Error: {e}")
    finally:
        # Disconnect
        await controller.disconnect()
        print("Disconnected")


if __name__ == "__main__":
    asyncio.run(main())
