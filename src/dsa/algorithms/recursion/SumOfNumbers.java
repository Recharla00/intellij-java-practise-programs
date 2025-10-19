package dsa.algorithms.recursion;

public class SumOfNumbers {
    public static void main(String[] args) {
        int n=5;
        int ans=SumOfNums(n);
        System.out.println("SumOfNums of "+n+" :"+ans);
    }

    static int SumOfNums(int n){
        if(n<=1){
            return 1;
        }
        return n + SumOfNums(n-1);
    }
}
