// Topic: Recursion
// Definition: Recursion means a method calls itself.
// Explanation: A recursive method needs a stopping condition.

public class P06_RecursionFactorial {
    static int factorial(int number) { // Recursive method.
        if (number == 0 || number == 1) { // Stopping condition.
            return 1;
        }
        return number * factorial(number - 1); // Calls itself.
    }

    public static void main(String[] args) {
        System.out.println("Factorial = " + factorial(5)); // Prints result.
    }
}

