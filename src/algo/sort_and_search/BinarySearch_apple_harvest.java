package algo.sort_and_search;

import java.util.Arrays;

/*

Bobby has an orchard of apple trees, and each tree has a certain number of apples on it.
Bobby wants to collect all the apples by the end of the day by collecting a fixed number of apples per hour.
He can only harvest apples from one tree per hour -
if he finishes collecting apples from a tree before the hour is up,
he must wait until the next hour to move to the next tree.

For example, if there are 3 apples on a tree and Bobby collects 1 apple per hour,
it will take him 3 hours to finish collecting the apples on that tree.
If he harvests 2 apples per hour, it will take him 2 hours to finish collecting all the apples on that tree
(he waits until the hour is up even though he finishes early).

Write a function to determine the slowest rate of apples Bobby can harvest per hour to finish the job in at most 'h' hours.
The input to the function is an array of integers representing the number of apples on each tree
and an integer 'h' representing the number of hours Bobby has to finish the job within.

Example 1:

apples = [3, 6, 7], h = 8
Output: 3

Explanation:

1 apple per hour: 3 hours for first tree, 6 hours the second tree, and 7 hours for third tree.
This totals 16 hours, which is more than the 8 hours he has to finish the job. NOT VALID.
2 apples per hour: 2 + 3 + 4 = 9 hours, which is more than the 8 hours he has to finish the job. NOT VALID.
3 apples per hour: 1 + 2 + 3 = 6 hours, which is less than the 8 hours he has to finish the job. VALID.
4 apples per hour: 1 + 2 + 2 = 5 hours, which is less than the 8 hours he has to finish the job. VALID.
5 apples per hour: 1 + 2 + 2 = 5 hours, which is less than the 8 hours he has to finish the job. VALID.
Therefore, the minimum number of apples Bobby must harvest per hour to finish the job in 8 hours or less is 3.

Example 2:
apples = [25, 9, 23, 8, 3], h = 5
Output: 25 (Bobby must harvest 25 apples per hour to finish in 5 hours or less)

 */
public class BinarySearch_apple_harvest {

    static void main() {
        int[][] inputs = {
                {3,6,7,11},
                {30,11,23,4,20},
                {4,7,9,12},
                {5},
                {4,4,4},
                {1000000000,1}
        };
        int[] hours = {8, 5, 6, 2, 6, 2};
        int[] outputs = {4, 30, 7, 3, 2, 1000000000};

        for (int i=0; i<inputs.length; i++) {
            int result = minHarvestRate(inputs[i], hours[i]);
            System.out.printf("%s intervals: %s, expected: %s, actual: %s%n",
                    (outputs[i]==result ? "✅" :"🔴"), Arrays.toString(inputs[i]), outputs[i], result);

        }
    }

    /*
    One observation before starting to solve this problem:
    - The slowest rate at which can harvest apples is 1.
    - The fastest rate at which can harvest apples is equal to the maximum number of apples in the orchard,
        as going any faster than this will not change the time taken to harvest all the apples.
    Hence, we can search from 1 to max apples on a tree
     */
    static int minHarvestRate(int[] apples, int h) {
        int start = 1;
        int end = Arrays.stream(apples).max().orElse(-1);
        int last_valid = -1;
        while (start <= end) {
            int mid = start + (end-start)/2; // (start+end)/2 also works, but it may do int overflow
            int hours_taken = 0;
            for (int apple : apples) {
                int remainder = apple % mid;
                int divide = apple / mid;
                hours_taken += remainder == 0 ? divide : divide+1;
                // can also do  time += (apples[i] + rate - 1) / rate;
            }
            if (hours_taken <= h) { // can go even slower, look in left side
                end = mid-1;
                last_valid = mid;
            } else { // not sufficient, need more, look in right side
                start = mid+1;
            }
        }
        return last_valid;
    }

}
