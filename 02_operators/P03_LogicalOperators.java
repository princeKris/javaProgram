// Topic: Logical operators
// Definition: Logical operators combine or reverse conditions.
// Explanation: && means AND, || means OR, and ! means NOT.

public class P03_LogicalOperators {
    public static void main(String[] args) {
        int marks = 75; // Stores marks.
        int attendance = 80; // Stores attendance.

        System.out.println("Passed: " + (marks >= 50 && attendance >= 75)); // Both true.
        System.out.println("Needs help: " + (marks < 50 || attendance < 75)); // Any true.
        System.out.println("Not passed: " + !(marks >= 50)); // Reverses condition.
    }
}

