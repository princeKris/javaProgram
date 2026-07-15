// Topic: switch statement
// Definition: switch selects one case from many choices.
// Explanation: break stops execution after a matching case.

public class P05_SwitchStatement {
    public static void main(String[] args) {
        int choice = 1; // Menu choice.
        int a = 8, b = 4; // Numbers.

        switch (choice) { // Checks choice.
            case 1:
                System.out.println("Add = " + (a + b)); // Addition.
                break;
            case 2:
                System.out.println("Subtract = " + (a - b)); // Subtraction.
                break;
            default:
                System.out.println("Invalid choice"); // Invalid case.
        }
    }
}

