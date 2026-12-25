package algo.arrays_and_strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
You're given a list of intervals intervals that is already sorted by start time and has no overlaps,
plus a single interval newInterval.
Write a function that returns a new list containing all the intervals after newInterval has been inserted.
The returned list must stay sorted by start time and have no overlaps,
so any intervals that overlap once newInterval is added should be merged together.
You don't need to modify intervals in place; just build and return the result.

Two intervals are considered overlapping if they share any common time,
including if one ends exactly when another begins (e.g., [1,4] and [4,7] overlap and should be merged into [1,7]).

Input:
intervals = [[1,3],[6,9]]
newInterval = [2,5]
Output:
[[1,5],[6,9]]
Explanation: The new interval [2,5] overlaps with [1,3], so they are merged into [1,5].

Input:
intervals = [[1,2],[3,5],[6,7],[8,10]]
newInterval = [5,6]
Output:
[[1,2],[3,7],[8,10]]
Explanation: The new interval [5,6] touches [3,5] and [6,7], so all three are merged into [3,7].
 */
public class Intervals_insert_new_interval {

    static void main(String[] args) {
        int[][][] inputs = {
                {{1,3},{6,9}},
                {{1,2},{3,5},{6,7},{8,10},{12,16}},
                {},
                {{1,5}},
                {{1,5},{6,8}}
        };

        int[][] newIntervals = {{2,5}, {4,8}, {5,7}, {2,3}, {0,9}};

        int[][][] expected = {
                {{1,5},{6,9}},
                {{1,2},{3,10},{12,16}},
                {{5,7}},
                {{1,5}},
                {{0,9}}
        };

        for (int i=0; i<inputs.length; i++) {
            int[][] intervals = inputs[i];
            int[] newInterval = newIntervals[i];
            int[][] expectedResult = expected[i];
            int[][] actualResult = insertIntervals(intervals, newInterval);
            String expectedString = Arrays.deepToString(expectedResult);
            String actualString = Arrays.deepToString(actualResult);
            System.out.printf("%s intervals: %s, expected: %s, actual: %s%n",
                    (expectedString.equals(actualString) ? "✅" :"🔴"), Arrays.deepToString(intervals), expectedString, actualString);
        }
    }

    /*
        1. add all intervals ending before it
        2. Add the new interval with merge logic
        3. Add any remaining intervals that start after it
     */
    static int[][] insertIntervals(int[][] intervals, int[] newInterval) {
        List<int[]> merged = new ArrayList<>();
        int i = 0;
        int n = intervals.length;
        while (i < n && intervals[i][1] < newInterval[0]) {
            merged.add(intervals[i]);
            i++;
        }
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(intervals[i][0], newInterval[0]);
            newInterval[1] = Math.max(intervals[i][1], newInterval[1]);
            i++;
        }
        merged.add(newInterval);
        for (int j = i; j < n; j++) {
            merged.add(intervals[j]);
        }
        return merged.toArray(new int[merged.size()][]);
    }

}
