package practise.programs;

public class CheckPrimeNumber {
    static void main(String[] args) {
        boolean isPrime = isPrime(11);
        System.out.println("isPrime:"+isPrime);
    }

    // 👉 Examples: 2, 3, 5, 7, 11, 13
    // For very large numbers → mention advanced methods (Miller–Rabin, Sieve of Eratosthenes).
    // To check if a number is prime, test divisibility from 2 to √n. If divisible, not prime; otherwise, it is prime.
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false; // skip even numbers
        System.out.println("Math.sqrt:"+Math.sqrt(n));
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
