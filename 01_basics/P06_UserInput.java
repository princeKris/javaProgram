// Topic: User input
// Definition: Scanner is used to read input from the keyboard.
// Explanation: next() reads one word and nextInt() reads an integer.

import java.util.Scanner; // Imports Scanner class.

public class P06_UserInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Creates Scanner object.

        System.out.print("Enter name: "); // Asks for name.
        String name = input.next(); // Reads one word.

        System.out.print("Enter age: "); // Asks for age.
        int age = input.nextInt(); // Reads integer.

        System.out.println("Name: " + name); // Prints name.
        System.out.println("Age: " + age); // Prints age.

        input.close(); // Closes Scanner.
    }
}

