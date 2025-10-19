package dsa.algorithms;
import java.util.Arrays;
public class MergeSortTest {
    // Time complexity : O(n logn)
    // Space complexity: O(n)
    public static void main(String[] args) {
        int[] arr = {4,5,3,2,2,2,7,1,8,9};
        System.out.println("Array Before: "+Arrays.toString(arr));
        arr = mergesort(arr);
        System.out.println("Array after apply merge sort:"+Arrays.toString(arr));
    }
    static int[] mergesort(int[] arr){
        if(arr.length == 1){
            return arr;
        }
        int mid=arr.length/2;
        int[] left = mergesort(Arrays.copyOfRange(arr, 0,mid));
        int[] right =  mergesort(Arrays.copyOfRange(arr, mid, arr.length));
        return mergeBoth(left, right);
    }

    private static int[] mergeBoth(int[] left, int[] right) {
        int[] mix = new int[left.length+right.length];
        int i=0;
        int j=0;
        int k=0;

        while(i < left.length && j < right.length){
             if(left[i] < right[j]){
                 mix[k++] = left[i++];
             }else {
                 mix[k++] = right[j++];
             }
        }

        // it may be possible that one of the array is not completed either left or right.
        // copy the remaining elements.
        while(i < left.length){
            mix[k++] = left[i++];
        }
        while(j < right.length){
            mix[k++] = right[j++];
        }
        return mix;
    }
}
