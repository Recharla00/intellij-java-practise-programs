package practise.programs;

public class LeetCode1_FirstMissingPositiveNumber {
    static void main(String[] args) {
        int[] num = {3, 4, -1, 1};
        int result = firstMissingPositive(num);
        System.out.println("result:"+result);
    }

    // “I place each positive number in its correct index (index = num - 1),
    // then scan for the first index where the value is wrong. That gives the missing positive number.”
    public static int firstMissingPositive(int[] nums) {
        int n = nums.length;

        // Step 1: Place each number in its correct index
        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int temp = nums[i];
                nums[i] = nums[temp - 1];
                nums[temp - 1] = temp;
            }
        }

        // Step 2: Find the first index where the number is not i+1
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) return i + 1;
        }

        // Step 3: If all positions are correct
        return n + 1;
    }
}
