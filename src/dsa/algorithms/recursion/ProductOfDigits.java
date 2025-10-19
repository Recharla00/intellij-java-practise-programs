package dsa.algorithms.recursion;

public class ProductOfDigits {
    
    public static void main(String[] args) {
        int n=12345;
        int ans = productOfDigitsMethod(n);
        System.out.println("productOfDigitsMethod of "+n+" :"+ans);
    }
    static int productOfDigitsMethod(int n){
        if(n%10 == n) return n;
        return (n%10) * productOfDigitsMethod(n/10);

    }
}
