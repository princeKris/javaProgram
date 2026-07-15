// Topic: Constructor overloading
// Definition: Constructor overloading means multiple constructors with different parameters.
// Explanation: Java chooses the constructor based on arguments.

public class P04_ConstructorOverloading {
    String name; // Field.

    P04_ConstructorOverloading() { // No-argument constructor.
        name = "Unknown";
    }

    P04_ConstructorOverloading(String studentName) { // Parameterized constructor.
        name = studentName;
    }

    public static void main(String[] args) {
        P04_ConstructorOverloading s1 = new P04_ConstructorOverloading(); // Calls first constructor.
        P04_ConstructorOverloading s2 = new P04_ConstructorOverloading("Meena"); // Calls second constructor.
        System.out.println(s1.name);
        System.out.println(s2.name);
    }
}

