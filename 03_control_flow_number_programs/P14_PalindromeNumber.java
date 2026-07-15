// Topic: Palindrome number
// Definition: A palindrome number reads the same forward and backward.
// Explanation: Reverse the number and compare it with the original.

public class P14_PalindromeNumber {
    public static void main(String[] args) {
        int number = 12321; // Number to check.
        int original = number; // Keeps original.
        int reverse = 0; // Stores reverse.

        while (number > 0) { // Processes digits.
            reverse = reverse * 10 + number % 10; // Builds reverse.
            number /= 10; // Removes digit.
        }

        System.out.println(original == reverse ? "Palindrome" : "Not palindrome"); // Prints result.
    }
}

