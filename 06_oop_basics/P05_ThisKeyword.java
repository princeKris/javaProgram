// Topic: this keyword
// Definition: this refers to the current object.
// Explanation: It helps when parameter and field names are the same.

public class P05_ThisKeyword {
    String name; // Field.

    P05_ThisKeyword(String name) { // Parameter name same as field name.
        this.name = name; // this.name means field.
    }

    public static void main(String[] args) {
        P05_ThisKeyword student = new P05_ThisKeyword("Kiran"); // Creates object.
        System.out.println(student.name); // Prints name.
    }
}

