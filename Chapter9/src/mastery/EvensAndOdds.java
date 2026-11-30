package mastery;

import java.util.Random;

public class EvensAndOdds {
    public static void main(String[] args) {
    	// Create an array to store 25 integers
    	int[] numbers = new int[25];
        Random rand = new Random();

     
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(100); 
        }

        // Loop through the array and print only evens number
        System.out.println("EVEN:");
        for (int num : numbers) {
            if (num % 2 == 0) {
                System.out.print(num + " ");
            }
        }

        // Loop through the array and print only odd number
        System.out.println("\nODD:");
        for (int num : numbers) {
            if (num % 2 != 0) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }
}
