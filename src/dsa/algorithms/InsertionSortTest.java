package dsa.algorithms;

import java.util.Arrays;

public class InsertionSortTest {
    public static void main(String[] args) {
        System.out.println("Welcome to Selection Sort Algorithm");
        int[] arr={4,3,2,6,1,7,2,9};
        System.out.println("Before Sort:"+Arrays.toString(arr)); 
        processSelectionSort(arr);
        System.out.println("Sorted Array using Selection Sort:"+Arrays.toString(arr)); 
    }
    public static void processSelectionSort(int[] arr){
        int n=arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i-1;
            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j--;                    
            }
            arr[j+1] = key;
            System.out.println("key:"+key+" j:"+j+" arr[j]:"+arr[j]);
        }
    }
}
