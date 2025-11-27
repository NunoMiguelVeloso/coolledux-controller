"""
Example: Device Discovery

This example demonstrates how to discover CoolLEDux devices via Bluetooth.
"""

import asyncio
from coolledux_sdk.communication.bluetooth_handler import BluetoothHandler


async def main():
    """Discover CoolLEDux devices"""
    
    # Initialize Bluetooth handler
    handler = BluetoothHandler()
    
    # Set service and characteristic UUIDs (if needed)
    # handler.set_service_uuid("your-service-uuid")
    # handler.set_char_uuid("your-char-uuid")
    
    print("Scanning for CoolLEDux devices...")
    print("This may take a few seconds...\n")
    
    try:
        # Scan for devices
        devices = await handler.scan_devices(timeout_sec=10)
        
        if not devices:
            print("No devices found")
            return
        
        print(f"Found {len(devices)} device(s):\n")
        
        # Display device information
        for i, device in enumerate(devices, 1):
            print(f"{i}. Device: {device.name}")
            print(f"   Address: {device.address}")
            print(f"   RSSI: {device.rssi} dBm")
            print()
        
        # Try to find a specific device by name
        print("Searching for device named 'CoolLED-1234'...")
        specific_device = await handler.find_device("CoolLED-1234", timeout_sec=5)
        
        if specific_device:
            print(f"Found: {specific_device.name} ({specific_device.address})")
        else:
            print("Device not found")
        
    except Exception as e:
        print(f"Error: {e}")


if __name__ == "__main__":
    asyncio.run(main())
