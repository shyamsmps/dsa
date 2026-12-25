package algo.arrays_and_strings;

import java.util.Arrays;


/*
Write a function to check if a person can attend all the meetings scheduled without any time conflicts.
Given an array intervals, where each element [s1, e1] represents a meeting starting at time s1 and ending at time e1,
determine if there are any overlapping meetings.
If there is no overlap between any meetings, return true; otherwise, return false.

Note that meetings ending and starting at the same time, such as (0,5) and (5,10), do not conflict.

Input:
intervals = [(1,5),(3,9),(6,8)]
Output:
false
Explanation: The meetings (1,5) and (3,9) overlap.

Input:
intervals = [(10,12),(6,9),(13,15)]
Output:
true
Explanation: There are no overlapping meetings, so the person can attend all.
 */
public class Intervals_find_overlap {

    static void main(String[] args) {
        int[][][] inputs = {
                {{0,30},{5,10},{15,20}},
                {{7,10},{2,4}},
                {{1,2},{2,3},{3,4}},
                {{0,2},{0,1}},
                {{4,8}}
        };
        boolean[] expected = {false, true, true, false, true};

        for (int i=0; i<inputs.length; i++) {
            int[][] intervals = inputs[i];
            boolean result = canAttendMeetings(intervals);
            System.out.printf("%s intervals: %s, expected: %s, actual: %s%n",
                    (expected[i]==result ? "✅" :"🔴"), Arrays.deepToString(intervals), expected[i], result);
        }
    }

    static boolean canAttendMeetings(int[][] intervals) {
        // sort by start time
        Arrays.sort(intervals, (a,b) -> a[0] - b[0]);
        for (int i=1; i<intervals.length; i++) {
            // if starting before ending of previous meeting
            if (intervals[i][0] < intervals[i-1][1]) {
                return false;
            }
        }
        return true;
    }
}

