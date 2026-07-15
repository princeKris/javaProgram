// Topic: Factorial using loop
// Definition: Factorial is the product of numbers from 1 to n.
// Explanation: 5 factorial is 1 * 2 * 3 * 4 * 5.

public class P12_FactorialLoop {
    public static void main(String[] args) {
        int number = 5; // Number.
        int factorial = 1; // Result.

        for (int i = 1; i <= number; i++) { // Loops 1 to number.
            factorial *= i; // Multiplies.
        }

        System.out.println("Factorial = " + factorial); // Prints result.
    }
}

