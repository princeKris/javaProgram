// Topic: Date and time
// Definition: LocalDate gives current date.
// Explanation: java.time package is used for modern date/time work.

import java.time.LocalDate;

public class P06_DateTimeExample {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now(); // Gets current date.
        System.out.println("Today = " + today); // Prints date.
    }
}

