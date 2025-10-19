package dsa.algorithms.recursion;

public class CountZerosInNumber {
    public static void main(String[] args) {
        int n=300004;
        int ans = countZeros(n);
        System.out.println("the no of zeros in "+n+" is :"+ans);
        int m=10780001;
        ans = countZerosUsingHelper(m);
        System.out.println("the no of zeros (helper method) in "+m+" is :"+ans);
    }

    //Using base condition outside method
    static int count=0;
    static int countZeros(int n){
        if(n==0) return count;
        int rem = n%10;
        if(rem == 0){
            count++;
        }
        return countZeros(n/10);
    }

    //Using base helper method
    static int countZerosUsingHelper(int n){
        return helper(n,0);
    }
    static int helper(int n, int count){
        if(n==0) return count;
        int rem = n%10;
        if(rem == 0){
            count = count+1;
        }
        return helper(n/10, count);
    }
}
