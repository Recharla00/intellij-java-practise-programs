package dsa.algorithms;

import java.util.Arrays;

public class SelectionSortTest {
    public static void main(String[] args) {
        System.out.println("Welcome to Selection Sort Algorithm");
        int[] arr={4,3,2,6,1,7,2,9};
        processSelectionSort(arr);
    }
    public static void processSelectionSort(int[] arr){
        
        for (int i = 0; i < arr.length-1; i++) {
            int smallElement = i;
            for (int j = i+1; j < arr.length; j++) {
               if(arr[smallElement]>arr[j]){
                    smallElement = j;
               }
               System.out.println("i:"+i+" j:"+j+" smallElement:"+smallElement);
            }
            int temp = arr[i];
            arr[i]= arr[smallElement];
            arr[smallElement]=temp;
            System.out.println("After "+i+" iteration :"+Arrays.toString(arr));
        }
    }

}
