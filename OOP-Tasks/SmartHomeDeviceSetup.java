//===================================================================================

/*---------------------------SMART HOME DEVICE SETUP--------------------------------*/
/*Concepts used : Class, Objects, Constructor overloading, Constructor overchaining */

//====================================================================================

class SmartDevice {

    // Device details
    String deviceName;
    String deviceType;
    int batteryPercentage;

    // Main Constructor - takes all values
    SmartDevice(String deviceName, String deviceType, int batteryPercentage) {
                this.deviceName = deviceName;
                this.deviceType = deviceType;
                this.batteryPercentage = batteryPercentage;
    }

    // Overloaded Constructor - battery not given, so default 100
    SmartDevice(String deviceName, String deviceType) {
            // Calls main constructor using this()
                this(deviceName, deviceType, 100);
    }

    // Default Constructor - nothing given, so default device
    SmartDevice() {
            // Calls 2-arg constructor using this()
                this("Generic Device", "Unknown");
    }

    // Method to display device info
    void displayInfo() {
                System.out.println("DeviceName : "+deviceName+" | DeviceType : "+deviceType+" | BatteryPercentage : "+batteryPercentage+"%");
    }

}
public class SmartHomeDeviceSetup {
    public static void main(String[] args) {

         // Using 3-arg constructor
        SmartDevice device1 = new SmartDevice("Bulb", "Light", 70);
        device1.displayInfo();
        System.out.println();

        // Using 2-arg constructor - battery will be 100 by default
        SmartDevice device2 = new SmartDevice("Ventilator", "fan");
        device2.displayInfo();
        System.out.println();

        // Using default constructor - generic device
        SmartDevice device3 = new SmartDevice();
        device3.displayInfo();
    }
}
