// Topic: HashMap
// Definition: HashMap stores key-value pairs.
// Explanation: Keys are used to access values.

import java.util.HashMap;

public class P05_HashMapExample {
    public static void main(String[] args) {
        HashMap<String, Integer> prices = new HashMap<>(); // Creates HashMap.
        prices.put("Pen", 10); // Adds key-value pair.
        prices.put("Book", 50); // Adds key-value pair.

        System.out.println("Book price = " + prices.get("Book")); // Reads by key.
    }
}

