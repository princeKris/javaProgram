// Topic: finally block
// Definition: finally always runs after try-catch.
// Explanation: It is useful for cleanup messages or closing resources.

public class P02_FinallyExample {
    public static void main(String[] args) {
        try {
            int result = 10 / 2; // Safe division.
            System.out.println("Result = " + result);
        } catch (ArithmeticException error) {
            System.out.println("Error");
        } finally {
            System.out.println("Program finished");
        }
    }
}

