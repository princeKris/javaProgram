// Topic: enum
// Definition: enum defines a fixed group of constants.
// Explanation: It is useful for fixed choices like status or days.

enum OrderStatus {
    PLACED, SHIPPED, DELIVERED
}

public class P02_EnumExample {
    public static void main(String[] args) {
        OrderStatus status = OrderStatus.SHIPPED; // Stores enum value.
        System.out.println(status); // Prints value.
    }
}

