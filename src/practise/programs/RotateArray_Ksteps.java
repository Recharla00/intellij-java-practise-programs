package practise.programs;

import java.util.Arrays;

public class RotateArray_Ksteps {
    // Helper method to reverse part of array
    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void rotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n; // in case k > n
        System.out.println("k:"+k);
        // Step 1: Reverse whole array
        reverse(arr, 0, n - 1);
        // Step 2: Reverse first k elements
        reverse(arr, 0, k - 1);
        // Step 3: Reverse remaining n-k elements
        reverse(arr, k, n - 1);
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        rotate(arr,2);
        System.out.println(Arrays.toString(arr));
    }
}
