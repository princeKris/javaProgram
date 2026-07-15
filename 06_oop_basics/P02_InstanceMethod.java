// Topic: Instance method
// Definition: An instance method belongs to an object.
// Explanation: It is called using objectName.methodName().

public class P02_InstanceMethod {
    void greet() { // Instance method.
        System.out.println("Hello Student"); // Prints message.
    }

    public static void main(String[] args) {
        P02_InstanceMethod obj = new P02_InstanceMethod(); // Creates object.
        obj.greet(); // Calls method.
    }
}

