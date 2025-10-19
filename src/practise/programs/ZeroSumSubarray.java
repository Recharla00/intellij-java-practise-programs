package practise.programs;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ZeroSumSubarray {
    public static void main(String[] args) {
        int[] arr = {4, 2, -3, 2, 6};

        // For zero-sum or negative numbers allowed → use prefix sum + map.
        Map<Integer, Integer> map = new HashMap<>();
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (sum == 0) {
                System.out.println("Zero-sum subarray: 0 to " + i);
                printSubarray(arr, 0, i);
                return;
            }

            if (map.containsKey(sum)) {
                int start = map.get(sum) + 1;
                System.out.println("Zero-sum subarray: " + start + " to " + i);
                printSubarray(arr, start, i);
                return;
            }
            map.put(sum, i);
        }
        System.out.println("No zero-sum subarray");
    }

    private static void printSubarray(int[] arr, int start, int end) {
        System.out.print("Subarray = ");
        for (int i = start; i <= end; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
