// Topic: Varargs
// Definition: Varargs allows a method to receive many values.
// Explanation: int... numbers works like an array inside the method.

public class P07_VarargsExample {
    static void total(int... numbers) { // Receives many integers.
        int sum = 0; // Stores sum.
        for (int number : numbers) { // Loops through values.
            sum += number; // Adds value.
        }
        System.out.println("Total = " + sum); // Prints sum.
    }

    public static void main(String[] args) {
        total(10, 20, 30); // Sends three values.
    }
}

