// Topic: TreeSet
// Definition: TreeSet stores unique values in sorted order.
// Explanation: It automatically sorts elements.

import java.util.TreeSet;

public class P04_TreeSetExample {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>(); // Creates TreeSet.
        numbers.add(30);
        numbers.add(10);
        numbers.add(20);

        System.out.println(numbers); // Prints sorted values.
    }
}

