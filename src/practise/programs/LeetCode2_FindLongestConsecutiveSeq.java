package practise.programs;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class LeetCode2_FindLongestConsecutiveSeq {
    static void main(String[] args) {
        // Input: [100, 4, 200, 1, 3, 2] → Output: 4 (1,2,3,4)
        int[] arr = {100, 4, 200, 1, 3, 2,5,0,-1};
        int result = longestConsecutive(arr);
        System.out.println("result:"+result);
    }

    public static int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) set.add(num);

        int longest = 0;
        Set<Integer> resultSet = null;
        for (int num : set) {
            if (!set.contains(num - 1)) {
                int current = num;
                int streak = 1;
                resultSet = new LinkedHashSet<>();
                while (set.contains(current + 1)) {
                    resultSet.add(current);
                    current++;
                    streak++;
                }
                longest = Math.max(longest, streak);
            }
        }
        System.out.println("Longest Seq:"+resultSet);
        return longest;
    }
}
