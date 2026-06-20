import java.util.*;

public class MixedSeries {
    // Function to find Nth Prime Number
    public static int getPrime(int n) {
        int count = 0, num = 2;
        while (count < n) {
            boolean isPrime = true;
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                } 
            }
            if (isPrime) count++;
            if (count < n) num++;
        }
        return num;
    }

    // Function to find Nth Fibonacci Number (0, 1, 1, 2, 3...)
    public static int getFibonacci(int n) {
        if (n <= 1) return n;
        int a = 0, b = 1, c = 0;
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n % 2 != 0) {
            // If N is odd, it belongs to the Fibonacci series
            // Example: 1st term is 1st Fib, 3rd term is 2nd Fib...
            System.out.println(getFibonacci((n / 2) + 1));
        } else {
            // If N is even, it belongs to the Prime series
            // Example: 2nd term is 1st Prime, 4th term is 2nd Prime...
            System.out.println(getPrime(n / 2));
        }
    }
}