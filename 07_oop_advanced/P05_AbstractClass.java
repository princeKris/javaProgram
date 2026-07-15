// Topic: Abstract class
// Definition: An abstract class can contain abstract methods.
// Explanation: Abstract methods must be implemented by child classes.

abstract class ShapeAbstract {
    abstract int area(); // Abstract method.
}

public class P05_AbstractClass extends ShapeAbstract {
    int side = 5; // Field.

    @Override
    int area() { // Implements abstract method.
        return side * side;
    }

    public static void main(String[] args) {
        P05_AbstractClass square = new P05_AbstractClass();
        System.out.println("Area = " + square.area());
    }
}

