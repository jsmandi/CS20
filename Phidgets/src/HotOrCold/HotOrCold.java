package HotOrCold;


//Add Phidgets Library
import com.phidget22.*;

public class HotOrCold {
 public static void main(String[] args) throws Exception {
     // Create
     TemperatureSensor temperatureSensor = new TemperatureSensor();
     DigitalOutput redLED = new DigitalOutput();
     DigitalOutput greenLED = new DigitalOutput();

     // Address
     redLED.setHubPort(1);
     redLED.setIsHubPortDevice(true);
     greenLED.setHubPort(4);
     greenLED.setIsHubPortDevice(true);

     // Open
     temperatureSensor.open(1000);
     redLED.open(1000);
     greenLED.open(1000);

     // Use your Phidgets
     while (true) {
         // Read and convert the temperature inside the loop
         double celsius = temperatureSensor.getTemperature();
         double fahrenheit = (celsius * 1.8) + 32;

         // Output the exact temperature to the user
         System.out.printf("Temperature: %.2f °C (%.2f °F)%n", celsius, fahrenheit);

         // Check if temperature is between 20°C and 24°C
         if (celsius >= 20 && celsius <= 24) {
             greenLED.setState(true);
             redLED.setState(false);
         } else {
             greenLED.setState(false);
             redLED.setState(true);
         }

         Thread.sleep(150);
     }
 }
}
