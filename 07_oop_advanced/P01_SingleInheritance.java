// Topic: Single inheritance
// Definition: Inheritance allows a child class to use parent class features.
// Explanation: extends is used for inheritance in Java.

class VehicleBase { // Parent class.
    void move() { // Parent method.
        System.out.println("Vehicle moves");
    }
}

public class P01_SingleInheritance extends VehicleBase { // Child class.
    void show() { // Child method.
        System.out.println("This is a car");
    }

    public static void main(String[] args) {
        P01_SingleInheritance car = new P01_SingleInheritance(); // Creates child object.
        car.move(); // Calls parent method.
        car.show(); // Calls child method.
    }
}

