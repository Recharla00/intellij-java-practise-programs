package practise.programs;

public class FibonacciSeries {
    static void main(String[] args) {
        int n=10;
        printFibonacci(n);
        int result1 = fibRecursion(n);
        System.out.println("\n using recursion:"+result1);

        int result2 =  fibDP(n);
        System.out.println("Using DP :"+result2);
    }
    // Fibonacci Series - 0 1 1 2 3 5 8 13 21 34
    static void printFibonacci(int n){
        int a=0; int b=1;
        System.out.print(a+" "+b);
        while(n>0){
            int c = a+b;
            System.out.print(" "+c);
            a =  b;
            b = c;
            n--;
        }
    }

    static int fibRecursion(int n) {
        if (n <= 1) return n;
        return fibRecursion(n - 1) + fibRecursion(n - 2);
    }

    static int fibDP(int n) {
        if (n <= 1) return n;
        int[] dp = new int[n + 1];
        dp[0] = 0; dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }
}
