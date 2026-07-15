// Topic: try-catch
// Definition: Exception handling manages runtime errors.
// Explanation: try contains risky code and catch handles the error.

public class P01_TryCatchExample {
    public static void main(String[] args) {
        try {
            int result = 10 / 0; // Causes ArithmeticException.
            System.out.println(result);
        } catch (ArithmeticException error) {
            System.out.println("Cannot divide by zero");
        }
    }
}

