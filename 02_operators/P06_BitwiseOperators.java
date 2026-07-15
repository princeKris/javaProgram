// Topic: Bitwise operators
// Definition: Bitwise operators work on binary bits.
// Explanation: &, |, ^, <<, and >> are common bitwise operators.

public class P06_BitwiseOperators {
    public static void main(String[] args) {
        int a = 5; // Binary 0101.
        int b = 3; // Binary 0011.

        System.out.println("AND = " + (a & b)); // Bitwise AND.
        System.out.println("OR = " + (a | b)); // Bitwise OR.
        System.out.println("XOR = " + (a ^ b)); // Bitwise XOR.
        System.out.println("Left shift = " + (a << 1)); // Shifts left.
        System.out.println("Right shift = " + (a >> 1)); // Shifts right.
    }
}

