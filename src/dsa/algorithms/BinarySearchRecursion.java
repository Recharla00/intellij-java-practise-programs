package dsa.algorithms;

public class BinarySearchRecursion {
    public static void main(String[] args) {
        int[] arr = {1,3,4,5,6,7,9};
        int index=binaryRecursion(arr, 1, 0, arr.length-1);
        System.out.println("index:"+index);
    }

    // Recursion Relation x=O(1)+x/2
    static int binaryRecursion(int[] arr, int target, int s, int e){
        
        if(s>e) return -1;
        int mid=s+(e-s)/2;
        System.out.println("s:"+s+" e:"+e+" mid:"+mid+" target:"+target);
        if(target==arr[mid]){
            return mid;
        } else if(target < arr[mid]){
            return binaryRecursion(arr, target, s, mid-1);
        } return binaryRecursion(arr, target, mid+1, e);
        
    }

}
