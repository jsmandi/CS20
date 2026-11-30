package skillbuilders;

public class Squares {
    public static void main(String[] args) {

        int[] squares = new int[5];


        for (int i = 0; i < squares.length; i++) {
            squares[i] = i * i;
        }
        // Loop through the array and display each index with its stored square
        for (int i = 0; i < squares.length; i++) {
            System.out.println("Index " + i + ": " + squares[i]);
        }
    }
}
