package dsa.algorithms.recursion;

import java.util.stream.LongStream;

public class Factorial {
    public static void main(String[] args) {
        int n=9;
        int result1 = factorialLoop(n);
        System.out.println("Using loop result1:"+result1);
        int result2=factorialRecursion(n);
        System.out.println("Using recursion factorial of "+n+" :"+result2);
        int result3 = factorialJava8(n);
        System.out.println("Using Java8 result3:"+result3);
    }

    static int factorialRecursion(int n){
        if(n<=1){
            return 1;
        }
        return n * factorialRecursion(n-1);
    }

    static int factorialJava8(int n){
        return (int) LongStream.rangeClosed(1,n)
                .reduce(1, (x,y) -> x * y);
    }



    static int factorialLoop(int n){
        int fact = 1;
        while(n>0){
            fact = fact * n;
            n--;
        }
        return fact;
    }
}
