package mastery;

import java.util.Random;

public class RandomStats {
    public static void main(String[] args) {
     
        int[] occurrences = new int[10];
        Random rand = new Random();
        // Generate 500 random digits (0-9)
        for (int i = 0; i < 500; i++) {
            int randomNumber = rand.nextInt(10); 
            occurrences[randomNumber]++;         
        }

        
        System.out.printf("%-10s %s%n", "Number", "Occurrences");

        // Loop through the frequency array to display each digit and its total count
        for (int i = 0; i < occurrences.length; i++) {
            System.out.printf("%-10d %d%n", i, occurrences[i]);
        }
    }
}
