// Topic: P07_Encapsulation
// Definition: P07_Encapsulation hides data and gives controlled access through methods.
// Explanation: private fields are accessed using public getter/setter methods.

public class P07_Encapsulation {
    private int balance; // Private field.

    public void deposit(int amount) { // Public method.
        balance += amount; // Updates private field.
    }

    public int getBalance() { // Getter method.
        return balance; // Returns private field.
    }

    public static void main(String[] args) {
        P07_Encapsulation account = new P07_Encapsulation(); // Creates object.
        account.deposit(1000); // Deposits amount.
        System.out.println("Balance = " + account.getBalance()); // Prints balance.
    }
}

