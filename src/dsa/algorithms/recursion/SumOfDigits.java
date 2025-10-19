package dsa.algorithms.recursion;

public class SumOfDigits {
    public static void main(String[] args) {
        int n=12349;
        int ans = sumOfDigits(n);
        System.out.println("sumOfDigits of "+n+" :"+ans);
    }
    static int sumOfDigits(int n){
        if(n==0) return 0;
        return (n%10) + sumOfDigits(n/10);
    }
}
