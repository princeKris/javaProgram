// Topic: static keyword
// Definition: static members belong to the class, not only one object.
// Explanation: Static members can be accessed using class name.

public class P06_StaticKeyword {
    static int count = 0; // Static variable.

    P06_StaticKeyword() { // Constructor.
        count++; // Increases shared count.
    }

    public static void main(String[] args) {
        new P06_StaticKeyword(); // Creates first object.
        new P06_StaticKeyword(); // Creates second object.
        System.out.println("Count = " + P06_StaticKeyword.count); // Prints shared count.
    }
}

