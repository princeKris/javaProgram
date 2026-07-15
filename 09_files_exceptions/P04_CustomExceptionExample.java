// Topic: Custom exception
// Definition: A custom exception is a user-defined error class.
// Explanation: It can describe application-specific errors.

class LowBalanceException extends Exception {
    LowBalanceException(String message) {
        super(message);
    }
}

public class P04_CustomExceptionExample {
    public static void main(String[] args) {
        int balance = 500;
        int withdraw = 1000;

        try {
            if (withdraw > balance) {
                throw new LowBalanceException("Low balance");
            }
        } catch (LowBalanceException error) {
            System.out.println(error.getMessage());
        }
    }
}

