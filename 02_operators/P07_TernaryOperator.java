// Topic: Ternary operator
// Definition: The ternary operator is a short form of if-else.
// Explanation: Syntax is condition ? valueIfTrue : valueIfFalse.

public class P07_TernaryOperator {
    public static void main(String[] args) {
        int age = 17; // Stores age.
        String status = (age >= 18) ? "Adult" : "Minor"; // Selects result.

        System.out.println("Status: " + status); // Prints status.
    }
}

