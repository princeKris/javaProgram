// Topic: HashSet
// Definition: HashSet stores unique values.
// Explanation: Duplicate values are ignored.

import java.util.HashSet;

public class P03_HashSetExample {
    public static void main(String[] args) {
        HashSet<Integer> rolls = new HashSet<>(); // Creates HashSet.
        rolls.add(3);
        rolls.add(1);
        rolls.add(3); // Duplicate ignored.

        System.out.println(rolls); // Prints unique values.
    }
}

