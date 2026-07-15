// Topic: do-while loop
// Definition: A do-while loop runs at least once.
// Explanation: The condition is checked after the loop body.

public class P08_DoWhileLoop {
    public static void main(String[] args) {
        int count = 1; // Starts counter.

        do { // Runs first.
            System.out.println(count); // Prints count.
            count++; // Increases count.
        } while (count <= 5); // Checks condition.
    }
}

