package algo.sort_and_search;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/*
Given a sorted array nums, a target value target, and an integer k,
find the k closest elements to target in the array,
where "closest" is the absolute difference between each element and target.
Return these elements in array, sorted in ascending order.

Example 1:
nums = [-1, 0, 1, 4, 6]
target = 1
k = 3
Output:
[-1, 0, 1]
Explanation: -1 is 2 away from 1, 0 is 1 away from 1, and 1 is 0 away from 1.
All other elements are more than 2 away. Since we need to return the elements in ascending order,
the answer is [-1, 0, 1]

Example 2:
nums = [5, 6, 7, 8, 9]
target = 10
k = 2
Output:
[8, 9]

Can also be done using max heap, see:
src/algo/heaps/Heap_k_closest_elements_to_a_target.java

 */
public class BinarySearch_k_closest_elements_to_a_target {

    static void main() {
        int[][] inputs = {
                {1,2,3,4,5},
                {1,3,5,8,10},
                {1,1,1,10,10,10},
                {1},
        };
        int [] ks = {4, 2, 1, 1};
        int[] target = {3, 5, 9, 100};
        int[][] result = {
                {1, 2, 3, 4},
                {3,5},
                {10},
                {1}
        };

        for (int i=0; i<inputs.length; i++) {
            int[] nums = inputs[i];

            int[] expected = result[i];
            int[] actual = kClosest(nums, ks[i], target[i]).stream().mapToInt(val->val).toArray();
            String emoji = Arrays.equals(expected, actual) ? "✅" : "❌";
            System.out.printf("%s input: %s, k: %s, target: %s, expected: %s, actual: %s%n",
                    emoji,  Arrays.toString(nums), ks[i], target[i], Arrays.toString(expected), Arrays.toString(actual));
        }
    }

    /*

    We can also leverage the fact that the input array is sorted to solve this problem using a two-pointer approach combined with binary search.
    This approach is based on the observation that the k closest elements to the target will occur in a contiguous subarray of length k in the sorted array.
    This algorithm initializes two pointers, left at index 0 and right at index len(nums) - k.
    The indices between left and right represent the possible starting indices of the k closest elements to the target.

    We then perform a binary search to find the starting index of the k closest elements.
    We do so by first calculating the midpoint of the two pointers, mid.
    We then compare the distance of the element at mid from the target with the distance of the element at mid + k from the target.
    In the case below, nums[mid] = 1 and nums[mid + k] = 8. Since target = 5, nums[mid + k] is closer to the target than nums[mid].

    This is where the choice to compare the distances between nums[mid] and nums[mid + k] comes into play.
    The contiguous subarray containing the k closest elements cannot contain both nums[mid] and nums[mid + k]
    because they are located k + 1 elements apart.
    So when nums[mid + k] is closer to the target than nums[mid], this tells us that the final answer might include nums[mid + k],
    but it will definitely not include nums[mid].
    To reflect this, we move the left pointer to mid + 1 to indicate that the starting index of the k closest elements will be to the right of mid.

    The opposite is true when nums[mid] is closer to the target than nums[mid + k].
    In this case, the final answer might include nums[mid] but it will definitely not include nums[mid + k].
    To reflect this, we move the right pointer to mid.
    Now, we've reduced the search space of the starting index of the k closest elements by half of its previous size.
    We can continue this process until left and right meet at the same index.
    At this point, the starting index of the k closest elements will be left.

     */
    static List<Integer> kClosest(int[] nums, int k, int target) {

        // range of possible starting index
        // since it is going to be continuous subarray as nums is sorted
        int start = 0, end = nums.length-k;
        while (start < end) { // why not start <= end ?
            int mid = start + (end-start)/2;
            if (Math.abs(target - nums[mid]) > Math.abs(target - nums[mid + k])) {
                start = mid + 1;
            } else {
                end = mid;
            }

        }

        List<Integer> result = new ArrayList<>();
        for (int i = start; i < start + k; i++) {
            result.add(nums[i]);
        }
        return result;
    }

}
