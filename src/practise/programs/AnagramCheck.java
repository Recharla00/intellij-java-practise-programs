package practise.programs;

import java.util.Arrays;

public class AnagramCheck {
    static void main(String[] args) {
        System.out.println(isAnagram("listen", "silent")); // true
        System.out.println(isAnagram("hello", "world"));   // false
        System.out.println(isAnagram("triangle", "integral")); // true
        System.out.println(isAnagramUsingLoop("listen", "silent"));
    }

    public static boolean isAnagram(String s1, String s2) {
        if (s1.length() != s2.length()) return false;

        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }

    static boolean isAnagramUsingLoop(String str1, String str2) {
        if (str1.length() != str2.length()) return false;

        int[] count = new int[26]; // only lowercase letters assumed

        for (int i = 0; i < str1.length(); i++) {
            count[str1.charAt(i) - 'a']++;
            System.out.println(Arrays.toString(count));
            count[str2.charAt(i) - 'a']--;
            System.out.println(Arrays.toString(count));
        }

        for (int c : count) {
            if (c != 0) return false;
        }
        return true;
    }
}
