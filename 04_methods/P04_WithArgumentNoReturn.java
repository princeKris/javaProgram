// Topic: Method with argument and no return
// Definition: This method receives input but does not return a value.
// Explanation: It directly performs an action.

public class P04_WithArgumentNoReturn {
    static void printSquare(int number) { // Receives one number.
        System.out.println("Square = " + (number * number)); // Prints square.
    }

    public static void main(String[] args) {
        printSquare(5); // Calls method.
    }
}

