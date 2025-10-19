package practise.programs;

public class FindMissingNumberArray {
    public static int findMissing(int[] arr, int n) {
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int num : arr) {
            actualSum += num;
        }

        return expectedSum - actualSum;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5,6,7,8,9};
        int n = 9; // numbers are from 1 to 5
        System.out.println("Missing number: " + findMissing(arr, n));
    }
}
