package practise.programs;

public class ReverseString {
    public static void main(String[] args) {
        String str="prasad";
        String rev ="";
        for(int i = str.length() -1;i>=0; i--){
            rev = rev+str.charAt(i);
        }
        System.out.println("using for loop rev:"+rev);

        //Using char[] (Efficient)
        String input = "hello";
        char[] chars = input.toCharArray();
        int left = 0, right = chars.length - 1;
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
        System.out.println("Using char[] way: "+new String(chars));  // olleh

        rev=reverse(str);
        System.out.println("using recursion way - rev string rev:"+rev+" str:"+str+ " -  "+ (str.equals(reverse(rev))));
    }
    static int i =0;
    static String reverse(String str) {
        // Base case: if string is null/empty/one char
        if (str == null || str.length() <= 1) {
            System.out.println(" final - str: "+str);
            return str;
        }
        //System.out.println(" str: "+str+" flow:"+(i++));
        // Recursive case: reverse substring from 1...end and add first char at the end
        return reverse(str.substring(1)) + str.charAt(0);
    }
}
