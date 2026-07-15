// Topic: String palindrome
// Definition: A palindrome reads the same forward and backward.
// Explanation: StringBuilder can reverse a string.

public class P08_StringPalindrome {
    public static void main(String[] args) {
        String word = "madam"; // Word to check.
        String reverse = new StringBuilder(word).reverse().toString(); // Reverses word.

        System.out.println(word.equals(reverse) ? "Palindrome" : "Not palindrome"); // Prints result.
    }
}

