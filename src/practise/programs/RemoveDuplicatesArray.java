package practise.programs;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveDuplicatesArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 1, 5};

        // Put elements into a Set (removes duplicates automatically)
        Set<Integer> set = new HashSet<>();
        for (int num : arr) {
            set.add(num);
        }
        System.out.println("Without duplicates Using Set: " + set);

        List<Integer> list = Arrays.asList(1, 2, 3, 2, 4, 1, 5);
        List<Integer> uniqueList = list.stream()
                .distinct().collect(Collectors.toList());
        System.out.println("Without duplicates using Java8: " + uniqueList);

        //No extra space / In-place duplicate removal
        int[] arr1 = {1, 2, 3, 2, 4, 1, 5};
        int length = removeDuplicates(arr1);
        System.out.println("Without duplicates: "+Arrays.toString(arr1));


        int[] arr2 = {1, 2, 3, 2, 4, 1, 5};
        int lengthPrasad= removeDuplicatesPrasad(arr2);
        System.out.println("lengthPrasad:"+lengthPrasad+" Arr2:"+Arrays.toString(arr1));
    }
    static int removeDuplicates(int[] arr) {
        Arrays.sort(arr);
        if (arr.length == 0) return 0;
        int j = 0; // index for unique elements
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[j]) {  // found a new unique element
                j++;
                arr[j] = arr[i];
            }
        }
        return j + 1; // length of unique array
    }
    static int removeDuplicatesPrasad(int[] arr) {
        Arrays.sort(arr);
        if (arr.length == 0) return 0;
        int count = 0; // index for unique elements
        for (int i = 0; i < arr.length-1; i++) {
            if (arr[i] != arr[i+1]) {  // found a new unique element
                count = count+1;
                arr[count] = arr[i+1];
            }
        }
        return count + 1; // length of unique array
    }
}
