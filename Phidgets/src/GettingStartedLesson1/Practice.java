package GettingStartedLesson1;

//Add Phidgets Library
import com.phidget22.*;

public class Practice {
    //Handle Exceptions
    public static void main(String[] args) throws Exception {

        //Create
        DigitalOutput redLED = new DigitalOutput();
        DigitalOutput greenLED = new DigitalOutput();

        //Address
        redLED.setHubPort(1);
        redLED.setIsHubPortDevice(true);

        greenLED.setHubPort(4);
        greenLED.setIsHubPortDevice(true);

        //Open
        redLED.open(1000);
        greenLED.open(1000);

        //Use your Phidgets
        //Red LED stays on for 2 seconds, flashes 3 times
        for (int i = 0; i < 3; i++) {
            redLED.setState(true);
            Thread.sleep(2000);
            redLED.setState(false);
            Thread.sleep(1000);
        }

        //Green LED stays on for 2 seconds, flashes 3 times
        for (int i = 0; i < 3; i++) {
            greenLED.setState(true);
            Thread.sleep(2000);
            greenLED.setState(false);
            Thread.sleep(1000);
        }
    }
}

