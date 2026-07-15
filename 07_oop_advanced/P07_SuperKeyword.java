// Topic: super keyword
// Definition: super refers to the parent class.
// Explanation: It can call parent class methods or constructors.

class ParentMessage {
    void show() {
        System.out.println("Parent show");
    }
}

public class P07_SuperKeyword extends ParentMessage {
    void show() {
        System.out.println("Child show");
        super.show(); // Calls parent method.
    }

    public static void main(String[] args) {
        P07_SuperKeyword obj = new P07_SuperKeyword();
        obj.show();
    }
}

