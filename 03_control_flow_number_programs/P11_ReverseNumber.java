// Topic: Reverse number
// Definition: Reversing a number means arranging digits from last to first.
// Explanation: Modulus gets last digit and division removes it.

public class P11_ReverseNumber {
    public static void main(String[] args) {
        int number = 12345; // Original number.
        int reverse = 0; // Stores reverse.

        while (number > 0) { // Runs until digits end.
            int digit = number % 10; // Gets last digit.
            reverse = reverse * 10 + digit; // Builds reverse.
            number /= 10; // Removes last digit.
        }

        System.out.println("Reversed number = " + reverse); // Prints result.
    }
}

