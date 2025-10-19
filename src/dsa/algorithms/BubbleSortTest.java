package dsa.algorithms;

import java.util.Arrays;

public class BubbleSortTest {
    public static void main(String[] args) {
        System.out.println("Welcome to Bubble Sort Algorithm");
        int[] arr={2,4,2,1,5,6,3,9,2,8,0};
        System.out.println(arr);
        processBubbleSort(arr);
        System.out.println(arr);
    }

    public static void processBubbleSort(int[] arr){
        int n = arr.length;
        System.out.println("Input array length:"+n);
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j <n-1-i; j++) {
                if(arr[j]>arr[j+1]){
                   int temp = arr[j];
                   arr[j] = arr[j+1];
                   arr[j+1] = temp;    
                }
            }
        System.out.println("after "+i+" iteration:"+Arrays.toString(arr));
        }
    }
}
