package Lesson2;

import com.phidget22.*;

public class Practice {
    public static void main(String[] args) throws Exception {
        
        // 1. Create objects for both buttons
        DigitalInput redButton = new DigitalInput();
        DigitalInput greenButton = new DigitalInput();
        
        // 2. Address both buttons 
        redButton.setHubPort(0);
        redButton.setIsHubPortDevice(true);
        
        greenButton.setHubPort(5);
        greenButton.setIsHubPortDevice(true);
        
        // 3. Open connections to both buttons
        redButton.open(1000);
        greenButton.open(1000);
        
        // Variables to remember the previous state of each button
        boolean lastRedState = false;
        boolean lastGreenState = false;
        
        // 4. Use your Phidgets
        while (true) {
            boolean currentRedState = redButton.getState();
            boolean currentGreenState = greenButton.getState();
            
            // Check if Red Button changed
            if (currentRedState != lastRedState) {
                System.out.println("Red Button State: " + currentRedState);
                lastRedState = currentRedState;
            }
            
            // Check if Green Button changed
            if (currentGreenState != lastGreenState) {
                System.out.println("Green Button State: " + currentGreenState);
                lastGreenState = currentGreenState;
            }
            
            Thread.sleep(10);  
        }
    }
}
