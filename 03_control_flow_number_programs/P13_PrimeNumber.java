// Topic: Prime number
// Definition: A prime number has exactly two factors: 1 and itself.
// Explanation: We check whether any smaller number divides it.

public class P13_PrimeNumber {
    public static void main(String[] args) {
        int number = 29; // Number to check.
        boolean isPrime = true; // Assumes prime.

        if (number <= 1) { // 1 and below are not prime.
            isPrime = false;
        } else {
            for (int i = 2; i < number; i++) { // Checks divisors.
                if (number % i == 0) { // Divisible means not prime.
                    isPrime = false;
                    break;
                }
            }
        }

        System.out.println(isPrime ? "Prime" : "Not prime"); // Prints result.
    }
}

