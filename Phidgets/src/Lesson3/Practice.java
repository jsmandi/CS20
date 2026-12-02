package Lesson3;

//Add Phidgets Library
import com.phidget22.*;

public class Practice {

 public static void main(String[] args) throws Exception {

     // Create
     DigitalInput redButton = new DigitalInput();
     DigitalOutput redLED = new DigitalOutput();
     DigitalInput greenButton = new DigitalInput();
     DigitalOutput greenLED = new DigitalOutput();

     // Address
     redButton.setHubPort(0);
     redButton.setIsHubPortDevice(true);
     redLED.setHubPort(1);
     redLED.setIsHubPortDevice(true);
     greenButton.setHubPort(5);
     greenButton.setIsHubPortDevice(true);
     greenLED.setHubPort(4);
     greenLED.setIsHubPortDevice(true);

     // Open
     redButton.open(1000);
     redLED.open(1000);
     greenButton.open(1000);
     greenLED.open(1000);

     // Variables to track total presses and prevent overcounting while holding a button
     int totalPresses = 0;
     boolean redPressedLast = false;
     boolean greenPressedLast = false;

     // Use your Phidgets
     while (true) {
         // Read current button states once per loop
         boolean redCurrentState = redButton.getState();
         boolean greenCurrentState = greenButton.getState();

         // 1 & 2. Swapped controls AND inverted LED behavior
         // Red button controls green LED (OFF when pressed, ON when released)
         if (redCurrentState) {
             greenLED.setState(false);
             // 3. Count press only on the initial press, not while held down
             if (!redPressedLast) {
                 totalPresses++;
                 System.out.println("Total Button Presses: " + totalPresses);
             }
         } else {
             greenLED.setState(true);
         }

         // Green button controls red LED (OFF when pressed, ON when released)
         if (greenCurrentState) {
             redLED.setState(false);
             // 3. Count press only on the initial press, not while held down
             if (!greenPressedLast) {
                 totalPresses++;
                 System.out.println("Total Button Presses: " + totalPresses);
             }
         } else {
             redLED.setState(true);
         }

         // Save current states for the next loop check
         redPressedLast = redCurrentState;
         greenPressedLast = greenCurrentState;

         Thread.sleep(150);
     }
 }
}
