package dsa.algorithms.recursion;

public class PalindromeUsingRecursion {
    public static void main(String[] args) {
        int n = 1237321;
        int rev = palindromeUsingNumber(n);
        System.out.println("original:"+n+" Reverse:"+rev+" Palindrome:"+(n == rev));

        String str = "MADADAM";
        boolean  isPalindrome = palindromeUsingStringRecursion (str, 0 , str.length()-1);
        System.out.println("Given String:"+str+" Is Palindrome:"+isPalindrome);
    }
    static int sum = 0;
    static int palindromeUsingNumber(int n){
        return helper(n);
    }

    static boolean palindromeUsingStringRecursion(String str, int i, int j){
        if(i>=j) return true;
        if(str.charAt(i) != str.charAt(j)){
            return false;
        }
        return palindromeUsingStringRecursion(str, i+1, j-1);
    }

    static int helper(int n){
        if(n==0){
            return sum;
        }
        int rem = n%10;
        sum = sum * 10 + rem;
        return helper(n/10);
    }
}
