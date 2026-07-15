// Topic: else-if statement
// Definition: else-if checks multiple conditions.
// Explanation: Only the first true block runs.

public class P03_ElseIfStatement {
    public static void main(String[] args) {
        int marks = 82; // Stores marks.

        if (marks >= 90) { // Checks A grade.
            System.out.println("A Grade");
        } else if (marks >= 75) { // Checks B grade.
            System.out.println("B Grade");
        } else { // Runs for lower marks.
            System.out.println("C Grade");
        }
    }
}

