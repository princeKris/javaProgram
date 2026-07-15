// Topic: Method overloading
// Definition: Method overloading means same method name with different parameters.
// Explanation: Java chooses the correct method using arguments.

public class P05_MethodOverloading {
    static int area(int side) { // Square area.
        return side * side;
    }

    static int area(int length, int width) { // Rectangle area.
        return length * width;
    }

    public static void main(String[] args) {
        System.out.println("Square area = " + area(5)); // Calls one-parameter method.
        System.out.println("Rectangle area = " + area(5, 4)); // Calls two-parameter method.
    }
}

