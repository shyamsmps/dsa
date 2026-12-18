package algo.arrays_and_strings;

import java.util.Arrays;

/*
 * Given an array heights where each element represents the height of a vertical line,
 * pick two lines to act as the walls of a container.
 * Return the maximum area (amount of water) the container can hold.
 *
 * What is area? Width × height, where width is the distance between walls,
 * and height is the shorter wall (water overflows at the shorter wall).
 */
public class TwoPointers_container_with_most_water {
    static void main() {
        int[][] inputs = {
                {1,8,6,2,5,4,8,3,7},
                {1,1},
                {4,3,2,1,4},
                {1,2,1},
                {3,4,1,2,2,4,1,3,2},
                {1,100,100,1},
                {5,0,5},
                {1,2,4,3}


        };
        int [] outputs = {
                49, 1, 16, 2, 21, 100, 10, 4
        };

        for (int i=0; i<inputs.length; i++) {
            int[] input = inputs[i];
            int expected_output = outputs[i];

            int result_1 = max_area_bruteforce(input);
            System.out.printf("max_area_bruteforce. pass: %s, input: %s, expected: %s, actual: %s%n",
                    (expected_output == result_1), Arrays.toString(input),expected_output, result_1);

            int result_2 = max_area(input);
            System.out.printf("max_area. pass: %s, input: %s, expected: %s, actual: %s%n",
                    (expected_output == result_2), Arrays.toString(input),expected_output, result_2);
        }
    }

    public static int max_area_bruteforce(int[] heights) {
        int maxarea = 0;
        if (heights.length <= 1) {
            return 0;
        }
        for (int i=0; i<heights.length-1; i++) {
            for (int j=i+1; j<heights.length; j++) {
                int area = Math.min(heights[i], heights[j]) * (j-i);
                maxarea = Math.max(area, maxarea);
            }
        }
        return maxarea;
    }

    /*
     * We start with the widest possible container (pointers at both ends) and can eliminate suboptimal containers based on a simple observation: moving the taller wall's pointer inward can never help us because:
     * The width decreases
     * The height is still limited by the shorter wall
     * So we always move the pointer pointing to the shorter wall, hoping to find a taller one.
     */
    public static int max_area(int[] heights) {
        int maxarea = 0;
        if (heights.length <= 1) {
            return 0;
        }
        int left=0, right=heights.length-1;
        while (left < right) {
            int area = Math.min(heights[left], heights[right]) * (right-left);
            maxarea = Math.max(maxarea, area);
            if (heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxarea;
    }
}
