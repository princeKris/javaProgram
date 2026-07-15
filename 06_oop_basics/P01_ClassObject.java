// Topic: Class and object
// Definition: A class is a blueprint and an object is created from a class.
// Explanation: Object stores real values for class fields.

public class P01_ClassObject {
    String name = "Anu"; // Instance field.
    int age = 18; // Instance field.

    public static void main(String[] args) {
        P01_ClassObject student = new P01_ClassObject(); // Creates object.
        System.out.println(student.name); // Prints name.
        System.out.println(student.age); // Prints age.
    }
}

