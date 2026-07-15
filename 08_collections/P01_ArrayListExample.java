// Topic: ArrayList
// Definition: ArrayList is a resizable array from Java Collections.
// Explanation: add inserts values and get reads by index.

import java.util.ArrayList;

public class P01_ArrayListExample {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>(); // Creates ArrayList.
        names.add("Anu"); // Adds value.
        names.add("Ravi"); // Adds value.

        System.out.println(names.get(0)); // Prints first value.
        System.out.println(names.size()); // Prints size.
    }
}

