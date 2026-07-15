// Topic: while loop
// Definition: A while loop repeats while a condition is true.
// Explanation: The counter must change to avoid infinite loop.

public class P07_WhileLoop {
    public static void main(String[] args) {
        int count = 1; // Starts counter.

        while (count <= 5) { // Runs while condition is true.
            System.out.println(count); // Prints count.
            count++; // Increases count.
        }
    }
}

