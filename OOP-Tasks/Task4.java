//================================================
/*  "The Smart Light Switch"  */
//================================================

class SmartLight {
    String roomName;
    int brightness;

    //Method shows current roomName and brightness level
    SmartLight(String roomName, int brightness) {
        this.roomName = roomName;
        this.brightness = brightness;
    }

    //Mehtod shows current roomName and default brightness level
    SmartLight(String roomName) {
        this.roomName = roomName;
        this.brightness = 50;
    }

    //Method dsiplays the information
    void showStatus() {
        System.out.println("Room : "+roomName+" | BrightNess Level : "+brightness+"%");
    }
}
public class Task4 {
    public static void main(String[] args) {
        //Creating object1
        SmartLight light1 = new SmartLight("BedRoom", 10);
        light1.showStatus();

        //Creating object2
        SmartLight light2 = new SmartLight("BedRoom");
        light2.showStatus();
    }
}
