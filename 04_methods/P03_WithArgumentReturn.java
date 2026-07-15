// Topic: Method with argument and return
// Definition: A method can receive values and return a result.
// Explanation: return sends the result back to the calling place.

public class P03_WithArgumentReturn {
    static int add(int a, int b) { // Receives two integers.
        return a + b; // Returns sum.
    }

    public static void main(String[] args) {
        System.out.println("Sum = " + add(5, 3)); // Prints returned value.
    }
}

