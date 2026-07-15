// Topic: Perfect number
// Definition: A perfect number equals the sum of its proper divisors.
// Explanation: 28 is perfect because 1 + 2 + 4 + 7 + 14 = 28.

public class P15_PerfectNumber {
    public static void main(String[] args) {
        int number = 28; // Number to check.
        int sum = 0; // Divisor sum.

        for (int i = 1; i < number; i++) { // Checks smaller numbers.
            if (number % i == 0) { // Checks divisor.
                sum += i; // Adds divisor.
            }
        }

        System.out.println(sum == number ? "Perfect number" : "Not perfect number"); // Prints result.
    }
}

