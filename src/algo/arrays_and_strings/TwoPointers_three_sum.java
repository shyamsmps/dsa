package algo.arrays_and_strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
Given an input integer array nums (not necessarily sorted),
write a function to find all unique triplets [nums[i], nums[j], nums[k]]
such that i, j, and k are distinct indices, and the sum of nums[i], nums[j], and nums[k] equals zero.

Ensure that the resulting list does not contain any duplicate triplets.

Input:

nums = [-1,0,1,2,-1,-1]
Output:

[[-1,-1,2],[-1,0,1]]
 */
public class TwoPointers_three_sum {

    static void main() {
        int[][] nums = {
                {-1,0,1,2,-1,-4},
                {0,1,1},
                {0,0,0,0},
                {-1,0,1,2,-1,-4,2},
                {-4,2,2,2,2,2,2}
        };
        int[][][] expected = {
                {{-1,-1,2}, {-1,0,1}},
                {{}},
                {{0,0,0}},
                {{-4,2,2}, {-1,-1,2}, {-1,0,1}},
                {{-4,2,2}}
        };
        for (int i=0; i<nums.length; i++) {
            int[][] expectedResult = expected[i];
            List<List<Integer>> result = threeSum(nums[i]);
            int[][] actualResult = result.stream()
                            .map(inner -> inner.stream().mapToInt(num -> num.intValue()).toArray())
                                    .toArray(int[][]::new);
            System.out.println("Input: nums = " + Arrays.toString(nums[i])
                    + ", target = " + Arrays.deepToString(actualResult)
                    + ", Expected: " + Arrays.deepToString(expectedResult));
        }
    }


    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        // Sort array to enable two-pointer technique and handle duplicates
        Arrays.sort(nums);

        // Fix the first element and use two pointers for the remaining two
        for (int i = 0; i < nums.length - 2; i++) {
            // Skip duplicate values for the first element to avoid duplicate triplets
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            // Initialize two pointers for the remaining subarray
            int left = i + 1;
            int right = nums.length - 1;

            // Use two-pointer technique to find pairs that sum to -nums[i]
            while (left < right) {
                int total = nums[i] + nums[left] + nums[right];

                if (total < 0) {
                    // Sum too small, move left pointer right to increase sum
                    left++;
                } else if (total > 0) {
                    // Sum too large, move right pointer left to decrease sum
                    right--;
                } else {
                    // Found a valid triplet
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    // Skip all duplicate values to avoid duplicate triplets
                    while (left < right && nums[left] == nums[left + 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right - 1]) {
                        right--;
                    }
                    // Move both pointers to continue searching
                    left++;
                    right--;
                }
            }
        }
        return result;
    }
}
