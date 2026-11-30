package skillbuilders;

public class Reverse {
    public static void main(String[] args) {
    	// Create an array of size 10 to store integers 0 through 9
    	int[] numbers = new int[10];

   
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = i;
        }
        // Print the countdown header
        System.out.println("Countdown");


        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.println(numbers[i]);
        }
    }
}
