// Topic: Thread
// Definition: A thread allows code to run separately.
// Explanation: Extending Thread and overriding run() creates thread work.

public class P07_ThreadExample extends Thread {
    public void run() {
        System.out.println("Thread is running"); // Code executed by thread.
    }

    public static void main(String[] args) {
        P07_ThreadExample thread = new P07_ThreadExample(); // Creates thread.
        thread.start(); // Starts thread.
    }
}

