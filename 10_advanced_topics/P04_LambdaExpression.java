// Topic: Lambda expression
// Definition: A lambda is a short way to write a function-like block.
// Explanation: It is commonly used with functional interfaces.

interface Calculator {
    int add(int a, int b);
}

public class P04_LambdaExpression {
    public static void main(String[] args) {
        Calculator calculator = (a, b) -> a + b; // Lambda implementation.

        System.out.println("Sum = " + calculator.add(5, 3)); // Calls lambda.
    }
}

