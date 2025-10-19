package practise.programs;

class PalindromeCheck {

    public static void main(String[] args) {
        checkPalindromeUsingNumber(12321);
        checkPanlindromeUsingString("MADAM");
        checkPanlindromeUsingStringEfficientWay("LEVEL");
    }

    static void checkPanlindromeUsingString(String str){
        String revstr = "";
        for(int i = str.length()-1; i >=0; i--){
            revstr = revstr+str.charAt(i);
        }
        System.out.println("For String First way: str:"+str+ " - revstr:"+revstr);
        if (str.equals(revstr)){
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
    }

    static void checkPanlindromeUsingStringEfficientWay(String str){
        String revstr = "";
        int i =0; int j = str.length()-1;
        boolean isPalindrome = true;
        while(i < j) {
            if (str.charAt(i) != str.charAt(j)) {
                System.out.println("Palindrome");
                isPalindrome = false;
                break;
            }
            i++;
            j--;
        }
        System.out.println("For String Efficient way: the String "+str+" is Palindrome:"+isPalindrome);
    }

    static void checkPalindromeUsingNumber(int num){
        int reverse = 0;
        int original =num;

        while(num>0){
            int digit = num %10;
            reverse =  reverse * 10 + digit;
            num = num /10;
        }

        System.out.println("For Numbers: original:"+original+ " - reverse:"+reverse);
        if (original == reverse ){
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
    }

}
