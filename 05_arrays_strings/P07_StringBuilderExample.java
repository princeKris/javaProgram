// Topic: StringBuilder
// Definition: StringBuilder is used to modify text efficiently.
// Explanation: It is mutable, so its content can change.

public class P07_StringBuilderExample {
    public static void main(String[] args) {
        StringBuilder text = new StringBuilder("Hello"); // Creates StringBuilder.
        text.append(" Java"); // Adds text at end.
        text.reverse(); // Reverses text.

        System.out.println(text); // Prints result.
    }
}

