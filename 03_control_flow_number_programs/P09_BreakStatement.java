// Topic: break statement
// Definition: break stops a loop immediately.
// Explanation: It exits the nearest loop or switch.

public class P09_BreakStatement {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) { // Loops from 1 to 5.
            if (i == 4) { // Stop point.
                break; // Stops loop.
            }
            System.out.print(i + " "); // Prints 1 2 3.
        }
    }
}

