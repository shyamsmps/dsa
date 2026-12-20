package algo.arrays_and_strings;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
Given an integer array nums and an integer k,
write a function to identify the highest possible sum of a subarray within nums,
where the subarray meets the following criteria:
- its length is k, and
- all of its elements are unique.
If no such subarray exists, return 0.
*/
public class SlidingWindow_max_sum_of_distinct_k_subarray {

    public static void main(String[] args) {
        int[][] inputs = {
            {4,2,4,5,6},
            {1,1,1,1,1},
            {5,5,5,5,5},
            {1,2,3,4,5,6},
            {-5,-2},
            {0,2147483647,1},
            {50,7,7,8}
        };
        
        int[] ks = {
            4,
            1,
            3,
            5,
            2,
            3,
            3
        };
        
        long[] outputs = {
            17,
            1,
            0,
            20,
            -7,
            2147483648L,
            0
        };
        
        for (int i=0; i<inputs.length; i++) {
            int[] input = inputs[i];
            int k = ks[i];
            long output = outputs[i];
            long result = maxSum(input, k);
            System.out.printf("%s input: %s, k: %s, expected: %s, actual: %s%n",
                    (output==result ? "✅" :"🔴"), Arrays.toString(input), k, output, result);
        }

    }

    static long maxSum(int[] nums, int k) {

        long max_sum = Long.MIN_VALUE;
        Map<Integer, Integer> frequency = new HashMap<>();
        long current_sum = 0;
        int left = 0;

        for (int right=0; right< nums.length; right++) {

            current_sum += (long) nums[right];
            frequency.put(nums[right], frequency.getOrDefault(nums[right], 0) + 1);

            // window full
            if (right - left + 1 == k) {

                // all distinct
                if (frequency.size() == k) {
                    max_sum = Long.max(max_sum, current_sum);
                }
                // move left in all cases
                frequency.put(nums[left], frequency.get(nums[left]) - 1);
                if (frequency.get(nums[left]) == 0) {
                    frequency.remove(nums[left]);
                }
                current_sum -= (long) nums[left++];
            }
        }

        return max_sum == Long.MIN_VALUE ? 0 : max_sum;

    }

}
