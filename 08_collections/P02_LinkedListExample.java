// Topic: LinkedList
// Definition: LinkedList stores elements as linked nodes.
// Explanation: It is useful for adding/removing at both ends.

import java.util.LinkedList;

public class P02_LinkedListExample {
    public static void main(String[] args) {
        LinkedList<String> queue = new LinkedList<>(); // Creates LinkedList.
        queue.addFirst("Anu"); // Adds at front.
        queue.addLast("Ravi"); // Adds at end.

        System.out.println(queue); // Prints list.
    }
}

