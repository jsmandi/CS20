package Lesson4;

// Add Phidgets Library
import com.phidget22.*;

public class Lesson4Tasks {
    public static void main(String[] args) throws Exception {
        // Create
        TemperatureSensor temperatureSensor = new TemperatureSensor();

        // Open
        temperatureSensor.open(1000);

        // Use your Phidgets
        while (true) {
            // Read and convert the temperature inside the loop
            double celsius = temperatureSensor.getTemperature();
            double fahrenheit = (celsius * 1.8) + 32;

            System.out.printf("Temperature: %.2f °F%n", fahrenheit);
            Thread.sleep(150);
        }
    }
}
