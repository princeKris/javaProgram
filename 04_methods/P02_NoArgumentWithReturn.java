// Topic: Method with no argument and with return
// Definition: This method takes no input but returns a value.
// Explanation: The returned value can be stored in a variable.

public class P02_NoArgumentWithReturn {
    static int getNumber() { // Method returns int.
        return 10; // Sends value back.
    }

    public static void main(String[] args) {
        int number = getNumber(); // Stores returned value.
        System.out.println("Number = " + number); // Prints value.
    }
}

