// Topic: throw keyword
// Definition: throw creates an exception manually.
// Explanation: It is used when invalid data is found.

public class P03_ThrowExample {
    public static void main(String[] args) {
        int age = 15; // Stores age.

        try {
            if (age < 18) {
                throw new IllegalArgumentException("Age must be 18 or above");
            }
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }
    }
}

