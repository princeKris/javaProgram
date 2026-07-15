// Topic: Runtime polymorphism
// Definition: Runtime polymorphism calls child method using parent reference.
// Explanation: The object type decides which overridden method runs.

class ShapeBase {
    void draw() {
        System.out.println("Drawing shape");
    }
}

class CircleShape extends ShapeBase {
    @Override
    void draw() {
        System.out.println("Drawing circle");
    }
}

public class P04_RuntimePolymorphism {
    public static void main(String[] args) {
        ShapeBase shape = new CircleShape(); // Parent reference, child object.
        shape.draw(); // Calls child method.
    }
}

