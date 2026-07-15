// Topic: Largest value in array
// Definition: The largest value is greater than all other values.
// Explanation: Start with first element and compare each element.

public class P04_FindLargestArray {
    public static void main(String[] args) {
        int[] numbers = {12, 45, 7, 89, 23}; // Creates array.
        int largest = numbers[0]; // Starts with first value.

        for (int number : numbers) { // Checks each number.
            if (number > largest) { // Compares.
                largest = number; // Updates largest.
            }
        }

        System.out.println("Largest = " + largest); // Prints result.
    }
}

