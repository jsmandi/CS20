package TugOfWar;

//Add Phidgets Library
import com.phidget22.*;

public class TugOfWar {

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

        // Overall match tracking
        int round = 1;
        int redRoundWins = 0;
        int greenRoundWins = 0;

        // Infinite loop to keep playing rounds
        while (true) {
            System.out.println("\n==============================");
            System.out.println("ROUND " + round + " - First to 10 presses!");
            System.out.println("==============================");

            // Reset round scores and button states at the start of every round
            int redPresses = 0;
            int greenPresses = 0;
            boolean redPressedLast = redButton.getState();
            boolean greenPressedLast = greenButton.getState();

            // Round gameplay loop
            while (redPresses < 10 && greenPresses < 10) {
                boolean redCurrentState = redButton.getState();
                boolean greenCurrentState = greenButton.getState();

                // Check Red Player
                if (redCurrentState && !redPressedLast) {
                    redPresses++;
                    System.out.println("Red: " + redPresses + " | Green: " + greenPresses);
                }

                // Check Green Player (only count if Red hasn't already won this exact loop)
                if (greenCurrentState && !greenPressedLast && redPresses < 10) {
                    greenPresses++;
                    System.out.println("Red: " + redPresses + " | Green: " + greenPresses);
                }

                redPressedLast = redCurrentState;
                greenPressedLast = greenCurrentState;

                Thread.sleep(20);
            }

            // Turn off both LEDs before starting the winner light show
            redLED.setState(false);
            greenLED.setState(false);
            Thread.sleep(300);

            // 1. Flash BOTH LEDs once
            redLED.setState(true);
            greenLED.setState(true);
            Thread.sleep(500);
            redLED.setState(false);
            greenLED.setState(false);
            Thread.sleep(500);

            // 2. Determine the round winner, update match score, and flash LED 5 times
            DigitalOutput winnerLED;
            if (redPresses >= 10) {
                redRoundWins++;
                System.out.println("RED WINS ROUND " + round + "!");
                winnerLED = redLED;
            } else {
                greenRoundWins++;
                System.out.println("GREEN WINS ROUND " + round + "!");
                winnerLED = greenLED;
            }

            for (int i = 0; i < 5; i++) {
                winnerLED.setState(true);
                Thread.sleep(250);
                winnerLED.setState(false);
                Thread.sleep(250);
            }

            // Display overall match standings
            System.out.println("MATCH SCORE -> Red: " + redRoundWins + " | Green: " + greenRoundWins);

            // Pause before starting the next round
            System.out.println("Next round starting in 3 seconds...");
            Thread.sleep(3000);

            // Wait until both players release their buttons so leftover mashing doesn't count
            while (redButton.getState() || greenButton.getState()) {
                Thread.sleep(20);
            }

            round++;
        }
    }
}
