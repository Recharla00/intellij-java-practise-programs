package practise.programs;

public class KadaneAlg_MaxSumContiguousArray {
    public static void main(String[] args) {
        int[] arr = {-2, -3, 4, -1, -2, 5, 5, -3};

        int maxSoFar = Integer.MIN_VALUE, currentSum = 0;
        int start = 0, end = 0, tempStart = 0;

        for (int i = 0; i < arr.length; i++) {
            currentSum += arr[i];

            if (currentSum > maxSoFar) {
                maxSoFar = currentSum;
                start = tempStart;
                end = i;
            }

            if (currentSum < 0) {
                currentSum = 0;
                tempStart = i + 1;
            }
        }

        System.out.println("Maximum sum = " + maxSoFar);
        System.out.print("Subarray = ");
        for (int i = start; i <= end; i++) {
            System.out.print(arr[i] + " ");
        }

        // initialize with first element of array
        int global_max = arr[0];
        int current_max =  arr[0];
        start=0;
        end =0;
        // iterate from second element onwards
        for(int i = 1; i<arr.length; i++){
            // either
            current_max = Math.max(arr[i], arr[i]+current_max);
            global_max = Math.max(global_max, current_max);
        }
        System.out.println("\n Max sum of contiguuous array:"+global_max);
        for(int i = start; i < end; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
