// Topic: Loop through array
// Definition: A loop can read each array element.
// Explanation: Enhanced for loop is simple for reading all values.

public class P02_ArrayLoopSum {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30}; // Creates array.
        int sum = 0; // Stores sum.

        for (int number : numbers) { // Reads each number.
            sum += number; // Adds number.
        }

        System.out.println("Sum = " + sum); // Prints sum.
    }
}

