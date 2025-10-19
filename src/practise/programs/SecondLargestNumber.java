package practise.programs;

public class SecondLargestNumber {
    public static int findSecondLargest(int[] arr) {
        if (arr.length < 2) {
            throw new IllegalArgumentException("Array must have at least 2 elements");
        }

        int first = Integer.MIN_VALUE;
        System.out.println("first min value:"+first);
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;   // update second
                first = num;      // update first
            } else if (num > second) {
                second = num;     // update second if between
            }
        }

        return second;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 4, 45, 99, 99,99};
        System.out.println("Second Largest: " + findSecondLargest(arr));
    }
}
