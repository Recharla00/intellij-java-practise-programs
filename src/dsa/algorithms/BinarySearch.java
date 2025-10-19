package dsa.algorithms;

import java.util.Scanner;

class BinarySearch {
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2; // avoid overflow

            if (arr[mid] == target) {
                return mid; // found at index mid
            } else if (target < arr[mid]) {
                right = mid - 1; // search in left half
            } else {
                left = mid + 1; // search in right half
            }
        }

        return -1; // not found
    }

    public static void main(String[] args) {
        int[] arr = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        System.out.println("Binary Search Example");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter value to search:");
        int target =scanner.nextInt();

        int result = binarySearch(arr, target);

        if (result != -1) {
            System.out.println("Found at index: " + result);
        } else {
            System.out.println("Not found");
        }
        scanner.close();
    }
//    public static void main(String[] args) {
//        System.out.println("Binary Search Example");
//        int[] ar = {1,3,4,5,6,7,9};
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Enter value to search:");
//        int x=scanner.nextInt();
//        System.out.println("x:"+x);
//        int i=0; int j= ar.length;
//        while(i<=j){
//            int mid=(i+j)/2;
//            System.out.println("i:"+i+" j:"+j+" mid:"+mid);
//            if(x==ar[mid]) {
//                System.out.println("the value "+x+" is at index :"+mid);
//                break;
//            }
//            else if (x > ar[mid]){
//                i=mid+1;
//            }else{
//                j=mid-1;
//            }
//        }
//        scanner.close();
//    }
}