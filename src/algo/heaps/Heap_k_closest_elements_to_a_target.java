package algo.heaps;

import java.util.*;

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

 */
public class Heap_k_closest_elements_to_a_target {

    static void main() {
        int[][] inputs = {
                {-1, 0, 1, 4, 6},
                {1,2,3,4,5},
                {1,3,5,8,10},
                {1,1,1,10,10,10},
                {1},
        };
        int [] ks = {3, 4, 2, 1, 1};
        int[] target = {1, 3, 5, 9, 100};
        int[][] result = {
                {-1, 0, 1},
                {2,3,4,5},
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

    static List<Integer> kClosest(int[] nums, int k, int target) {

        // max heap as we need to remove the one with greater distance
        PriorityQueue<Integer> q = new PriorityQueue<>((a, b) ->
                Math.abs(target-b) - Math.abs(target-a));

        for (int num: nums) {
            q.offer(num);
            if (q.size() > k) {
                q.poll();
            }
        }
        return new ArrayList<>(q).stream().sorted().toList();
    }

}
