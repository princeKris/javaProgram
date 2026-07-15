// Topic: Wrapper classes
// Definition: Wrapper classes convert primitive values into objects.
// Explanation: Integer is the wrapper class for int.

public class P01_WrapperClasses {
    public static void main(String[] args) {
        int number = 50; // Primitive value.
        Integer objectNumber = number; // Autoboxing.

        System.out.println(objectNumber); // Prints wrapper object value.
    }
}

