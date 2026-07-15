// Topic: Method overriding
// Definition: Overriding means child class changes a parent class method.
// Explanation: @Override helps the compiler check overriding.

class AnimalBase {
    void sound() {
        System.out.println("Animal sound");
    }
}

public class P03_MethodOverriding extends AnimalBase {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }

    public static void main(String[] args) {
        P03_MethodOverriding dog = new P03_MethodOverriding();
        dog.sound();
    }
}

