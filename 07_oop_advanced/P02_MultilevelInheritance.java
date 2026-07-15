// Topic: Multilevel inheritance
// Definition: Multilevel inheritance forms a chain of classes.
// Explanation: A child can receive features from parent and grandparent.

class GrandParentClass {
    void grandParentMethod() {
        System.out.println("Grandparent method");
    }
}

class ParentClass extends GrandParentClass {
    void parentMethod() {
        System.out.println("Parent method");
    }
}

public class P02_MultilevelInheritance extends ParentClass {
    void childMethod() {
        System.out.println("Child method");
    }

    public static void main(String[] args) {
        P02_MultilevelInheritance obj = new P02_MultilevelInheritance();
        obj.grandParentMethod();
        obj.parentMethod();
        obj.childMethod();
    }
}

