// Topic: continue statement
// Definition: continue skips the current loop step.
// Explanation: The loop moves to the next iteration.

public class P10_ContinueStatement {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) { // Loops from 1 to 5.
            if (i == 3) { // Value to skip.
                continue; // Skips 3.
            }
            System.out.print(i + " "); // Prints all except 3.
        }
    }
}

