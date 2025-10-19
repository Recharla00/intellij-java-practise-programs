package practise.programs;

public class SlidingWindow_SubArrayOfSum {
    public static void main(String[] args) {
        // For positive numbers → use sliding window (efficient).
        int[] arr = {1, 4, 20, 3, 10, 5};
        int target = 5;

        int start =0;
        int sum = 0;
        for(int end = 0; end < arr.length; end ++){
            sum = sum + arr[end];

            while(sum > target && start <= end){
                sum = sum - arr[start++];
            }
            if(sum == target){
                System.out.print("Using Sliding window: ");
                for(int i = start; i <=end; i++){
                    System.out.print(arr[i]+" ");
                }
            }

        }

    }
}
