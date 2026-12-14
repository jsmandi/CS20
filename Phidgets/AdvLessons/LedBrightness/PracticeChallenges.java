package LedBrightness;

//Add Phidgets Library 
import com.phidget22.*;

public class PracticeChallenges {
  public static void main(String[] args) throws Exception {

      //Create Objects (Standard Getting Started Kit Ports)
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

      //Variables to track brightness and fade direction
      double brightness = 0.0;
      double fadeStep = 0.05;

      //Infinite loop for continuous pulsing
      while (true) {
          brightness += fadeStep;

          //Reverse direction at the top (1.0) and bottom (0.0)
          if (brightness >= 1.0) {
              brightness = 1.0;
              fadeStep = -0.05;
          } else if (brightness <= 0.0) {
              brightness = 0.0;
              fadeStep = 0.05;
          }

          //Red fades up while Green fades down (1.0 - brightness)
          redLED.setDutyCycle(brightness);
          greenLED.setDutyCycle(1.0 - brightness);

          //Control the speed of the fade
          Thread.sleep(50);
      }
  }
}
