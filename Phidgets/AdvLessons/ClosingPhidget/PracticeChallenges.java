package ClosingPhidget;



//Add Phidgets Library
import com.phidget22.*;

public class PracticeChallenges {
  public static void main(String[] args) throws Exception {

      //Create
      TemperatureSensor temperatureSensor = new TemperatureSensor();

      //Open
      temperatureSensor.open(1000);

      //Use your Phidgets
      System.out.println("Temperature: " + temperatureSensor.getTemperature() + " °C");

      //Close your Phidgets
      temperatureSensor.close();


      //2. Call open() again after closing
      temperatureSensor.open(1000);

      //Print temperature again
      System.out.println("After reopening: " + temperatureSensor.getTemperature() + " °C");

      //Close again at the end
      temperatureSensor.close();
  }
}
