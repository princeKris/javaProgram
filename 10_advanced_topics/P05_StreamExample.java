// Topic: Stream API
// Definition: Streams process collections in a functional style.
// Explanation: filter selects values and forEach reads each result.

import java.util.Arrays;
import java.util.List;

public class P05_StreamExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5); // Creates list.

        numbers.stream()
                .filter(number -> number % 2 == 0) // Keeps even numbers.
                .forEach(System.out::println); // Prints each even number.
    }
}

