// Topic: Type casting
// Definition: Type casting converts a value from one data type to another.
// Explanation: Widening is automatic; narrowing needs explicit cast.

public class P08_TypeCasting {
    public static void main(String[] args) {
        int total = 7; // Integer value.
        int count = 2; // Integer value.
        double average = (double) total / count; // Casts total to double.

        System.out.println("Average = " + average); // Prints 3.5.
    }
}

