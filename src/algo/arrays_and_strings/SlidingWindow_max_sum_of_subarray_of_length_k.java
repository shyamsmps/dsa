package algo.arrays_and_strings;

import java.util.Arrays;

/*
Given an integer array nums and an integer k, 
find the sum of the subarray with the largest sum whose length is k.
*/
public class SlidingWindow_max_sum_of_subarray_of_length_k {

    public static void main(String[] args) {
        int[][] inputs = {
            {1, 2, 3, 4, 5},
            {-2, 5, -1, 3, -4, 2},
            {10, -3, 4, -2, 1, 6},
            {4, -1, 2, 1, -5, 4},
            {7, -2, 3, 8, -1, 2}
        };
        
        int[] ks = {
            2,
            3,
            1,
            4,
            3
        };
        
        int[] outputs = {
            9,   // max sum subarray of size 2
            7,   // max sum subarray of size 3
            10,  // max sum subarray of size 1
            6,   // max sum subarray of size 4
            10   // max sum subarray of size 3
        };
        
        // for (int i=8; i<9; i++) {
        for (int i=0; i<inputs.length; i++) {
            int[] input = inputs[i];
            int k = ks[i];
            int output = outputs[i];
            // int result = withSlidingWindow(input, k);
            int result = withSlidingWindow(input, k);
            System.out.printf("pass: %s, input: %s, k: %s, expected: %s, actual: %s%n",
                                                    (output == result), Arrays.toString(input), k, output, result);
        }

    }

    /*
    Prefer for loops, whiles are always prone to bugs
    */
    private static int withSlidingWindow(int[] nums, int k) {
        int maxSum = Integer.MIN_VALUE;
        int currentSum = 0;
        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            currentSum += nums[right];

            if ((right - left + 1) == k) {
                maxSum = Math.max(maxSum, currentSum);
                currentSum -= nums[left];
                left++;
            }
        }

        return maxSum;
    }

}
