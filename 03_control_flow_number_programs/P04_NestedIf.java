// Topic: Nested if
// Definition: An if statement inside another if statement is called nested if.
// Explanation: It is useful when one decision depends on another.

public class P04_NestedIf {
    public static void main(String[] args) {
        int number = 8; // Stores number.

        if (number > 0) { // First condition.
            if (number % 2 == 0) { // Inner condition.
                System.out.println("Positive even number");
            }
        }
    }
}

