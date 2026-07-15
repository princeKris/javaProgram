// Topic: Generics
// Definition: Generics allow a class to work with different data types.
// Explanation: T is a placeholder for a type.

class Box<T> {
    T value; // Generic value.

    Box(T value) {
        this.value = value;
    }

    void show() {
        System.out.println(value);
    }
}

public class P03_GenericClass {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>(100); // Box for Integer.
        Box<String> stringBox = new Box<>("Java"); // Box for String.

        intBox.show();
        stringBox.show();
    }
}

