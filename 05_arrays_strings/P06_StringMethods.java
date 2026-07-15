// Topic: String methods
// Definition: String methods perform common text operations.
// Explanation: toUpperCase, toLowerCase, charAt, and contains are common methods.

public class P06_StringMethods {
    public static void main(String[] args) {
        String text = "Java Programming"; // Creates string.

        System.out.println(text.toUpperCase()); // Converts to uppercase.
        System.out.println(text.toLowerCase()); // Converts to lowercase.
        System.out.println(text.charAt(0)); // Prints first character.
        System.out.println(text.contains("Java")); // Checks word.
    }
}

