package algo.arrays_and_strings;

import java.util.Arrays;


/*
Write a function to return the minimum number of intervals that must be removed from a given array intervals,
where intervals[i] consists of a starting point starti and an ending point endi,
to ensure that the remaining intervals do not overlap.
Intervals that only touch at their endpoints are not considered overlapping (e.g., [2,5] and [5,7] do not overlap).

Input:
intervals = [[1,3],[5,8],[4,10],[11,13]]
Output:
1
Explanation: Removing the interval [4,10] leaves all other intervals non-overlapping.
 */
public class Intervals_non_overlapping_intervals {

    static void main(String[] args) {
        int[][][] inputs = {
                {{1,3},{5,8},{4,10},{11,13}}
        };
        int[] expected = {1};

        for (int i=0; i<inputs.length; i++) {
            int[][] intervals = inputs[i];
            int result = nonOverlappingIntervalsWithEndTimeSort(intervals);
            System.out.printf("%s intervals: %s, expected: %s, actual: %s%n",
                    (expected[i]==result ? "✅" :"🔴"), Arrays.deepToString(intervals), expected[i], result);
        }
    }

    static int nonOverlappingIntervals(int[][] intervals) {

        if (intervals.length == 0) {
            return 0;
        }

        int removals = 0;

        Arrays.sort(intervals, (a,b) -> a[0] - b[0]);
        int[] last = intervals[0];

        for (int i=1; i<intervals.length; i++) {
            // overlap ? remove the one ending later
            // ℹ️ then why not sort with end time ?
            if (intervals[i][0] < last[1]) {
                removals++;
                // keep the one ending
                last = intervals[i][1] > last[1] ? last : intervals[i];
            } else {
                last = intervals[i];
            }
        }

        return removals;
    }

    /*
    Sorting by the end time allows us to choose the intervals that end the earliest first,
    which frees up more time for intervals to be included later.
     */
    static int nonOverlappingIntervalsWithEndTimeSort(int[][] intervals) {
        if (intervals.length == 0) return 0;
        // sorting by with end time
        Arrays.sort(intervals, (a,b) -> a[1] - b[1]);
        int noOverlapCount = 1;
        int lastEnd = intervals[0][1];
        for (int i=1; i<intervals.length; i++) {
            // starting before previous ended
            if (intervals[i][0] >= lastEnd) {
                lastEnd = intervals[i][1];
                noOverlapCount++;
            }
        }
        return intervals.length - noOverlapCount;
    }
}

