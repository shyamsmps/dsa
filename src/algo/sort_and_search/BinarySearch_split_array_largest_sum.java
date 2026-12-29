package algo.sort_and_search;

import java.util.Arrays;

/*

You are given an array nums and an integer k.
nums represents the weights of n consecutive tasks while k represents the number of workers.
Tasks are assigned to the workers as contiguous blocks.

Your goal is to distribute the work so that the heaviest workload
(sum of task weights for any single worker) is as small as possible.

Return the minimum possible value of the maximum workload.

Example 1:
nums = [4, 8, 15, 7, 3], k = 3
Output: 15
Explanation: One optimal split is [4, 8] (sum=12), [15] (sum=15), [7, 3] (sum=10).
The maximum workload among workers is 15.

Example 2:
nums = [6, 3, 9, 2, 1, 8], k = 2
Output: 18

Explanation: Split into [6, 3, 9] (sum=18) and [2, 1, 8] (sum=11).
The heaviest workload is 18. Any other split with 2 groups results in a higher maximum.

 */
public class BinarySearch_split_array_largest_sum {

    static void main() {
        int[][] inputs = {
                {7,2,5,10,8},
                {1,2,3,4,5},
                {10,5,13,4,8,4,5,11,14,9,16,10,20,8},
                {1073741823,1073741824},
                {1000000000,1000000000,1000000000},
                {4,4,4}
        };
        int[] workers = {2, 2, 8, 1, 3, 2};
        int[] outputs = {18, 9, 25, 2147483647, 1000000000, 8};

        for (int i=0; i<inputs.length; i++) {
            int result = splitArray(inputs[i], workers[i]);
            System.out.printf("%s intervals: %s, expected: %s, actual: %s%n",
                    (outputs[i]==result ? "✅" :"🔴"), Arrays.toString(inputs[i]), outputs[i], result);

        }
    }

    /*
    Find lower bound and upper bound for your answer and then do binary earch for validation.
     */
    static int splitArray(int[] nums, int k) {

        int max = -1; // max element in array, lower bound for our answer
        long sum = 0; // total sum of array, upper bound for our answer
        for (int i : nums) {
            max = Math.max(i, max);
            sum += i;
        }
        long result = 0;

        long start = max, end = sum;
        while (start <= end) {

            // check validity of this answer
            long mid = start + (end-start)/2;

            long splits = 1, current_sum = 0;
            for (int i : nums) {
                if (current_sum + i > mid) {
                    current_sum = i;
                    splits++;
                } else {
                    current_sum += i;
                }
            }

            if (splits <= k) { // means we can go even lower
                result = mid;
                end = mid-1;
            } else { // means we need to increase it to be valid
                start = mid+1;
            }
        }
        return (int) result;
    }

}
