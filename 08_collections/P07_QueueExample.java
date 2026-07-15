// Topic: Queue
// Definition: Queue follows FIFO, meaning first in first out.
// Explanation: offer adds and poll removes from front.

import java.util.LinkedList;
import java.util.Queue;

public class P07_QueueExample {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>(); // Creates queue.
        queue.offer("Anu");
        queue.offer("Ravi");

        System.out.println("Serving " + queue.poll()); // Removes first value.
    }
}

