// Topic: Constructor
// Definition: A constructor initializes an object.
// Explanation: Constructor name is the same as class name.

public class P03_ConstructorExample {
    String name; // Field.

    P03_ConstructorExample(String studentName) { // Parameterized constructor.
        name = studentName; // Initializes field.
    }

    public static void main(String[] args) {
        P03_ConstructorExample student = new P03_ConstructorExample("Ravi"); // Calls constructor.
        System.out.println(student.name); // Prints name.
    }
}

