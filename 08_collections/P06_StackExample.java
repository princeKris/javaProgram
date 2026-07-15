// Topic: Stack
// Definition: Stack follows LIFO, meaning last in first out.
// Explanation: push adds and pop removes the top value.

import java.util.Stack;

public class P06_StackExample {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>(); // Creates stack.
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Popped = " + stack.pop()); // Removes last added value.
    }
}

