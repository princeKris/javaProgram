// Topic: Interface
// Definition: An interface contains methods that a class promises to implement.
// Explanation: implements is used to use an interface.

interface Printable {
    void print(); // Interface method.
}

public class P06_InterfaceExample implements Printable {
    public void print() { // Implements interface method.
        System.out.println("Printing document");
    }

    public static void main(String[] args) {
        P06_InterfaceExample obj = new P06_InterfaceExample();
        obj.print();
    }
}

