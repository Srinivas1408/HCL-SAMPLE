import java.util.*;

class Prime {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        // Step 1: Handle small numbers
        if (n < 2) {
            System.out.println("Not prime");
            return; // This stops the program here
        }

        // Step 2: Assume it is prime (The Flag)
        boolean isPrime = true;

        // Step 3: Try to find a divisor
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                // If we find a divisor, it's NOT prime
                isPrime = false; 
                break; // Stop looking! We have our proof.
            }
        }

        // Step 4: Check the flag and print the final answer
        if (isPrime) {
            System.out.println("Prime");
        } else {
            System.out.println("Not prime");
        }
    }
}