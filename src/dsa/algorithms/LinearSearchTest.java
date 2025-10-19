package dsa.algorithms;

public class LinearSearchTest {
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i; // found
            }
        }
        return -1; // not found
    }

    public static void main(String[] args) {
        int[] numbers = {23, 5, 91, 12, 8, 38, 72, 2, 16, 56};
        int target = 72;

        int result = linearSearch(numbers, target);

        if (result != -1) {
            System.out.println("Found at index: " + result);
        } else {
            System.out.println("Not found");
        }
    }
}
