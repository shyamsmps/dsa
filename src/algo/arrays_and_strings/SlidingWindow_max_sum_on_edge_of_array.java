package algo.arrays_and_strings;

import java.util.Arrays;

/*
Given an array of integers representing card values,
write a function to calculate the maximum score you can achieve by picking exactly k cards.

You must pick cards in order from either end.
You can take some cards from the beginning,
then switch to taking cards from the end,
but you cannot skip cards or pick from the middle.

Only starting + ending cards in continuation, nothing in between, no skipping.
 */
public class SlidingWindow_max_sum_on_edge_of_array {

    static void main() {
        int[][] inputs = {
                {1,2,3,4,5,6,1},
                {2,2,2},
                {1,79,80,1,1,1,200,1},
                {1,2,3,4,5,6,7,8,9,10},
                {2,5},
                {5},
                {11,49,100,20,86,29,72}
        };
        int[] ks = {3, 2, 3, 5, 2, 1, 4};
        int [] outputs = {12, 4, 202, 40, 7, 5, 232};

        for (int i=0; i<inputs.length; i++) {
            int[] input = inputs[i];
            int k = ks[i];
            int output = outputs[i];

            int result = maxScoreWithSlidingWindow(input, k);
            System.out.println(
                    (output==result ? "✅" :"🔴") +
                            ". [maxScoreWithSlidingWindow]" +
                            ". input: " + Arrays.toString(input) +
                            ". k:" + k +
                            ". expected: " + output +
                            ". actual: " + result
            );

            result = maxScoreWithSlidingWindowOptimized(input, k);
            System.out.println(
                    (output==result ? "✅" :"🔴") +
                            ". [maxScoreWithSlidingWindowOptimized]" +
                            ". input: " + Arrays.toString(input) +
                            ". k:" + k +
                            ". expected: " + output +
                            ". actual: " + result
            );

            result = maxScoreFromHelloInterview(input, k);
            System.out.println(
                    (output==result ? "✅" :"🔴") +
                            ". [maxScoreFromHelloInterview]" +
                            ". input: " + Arrays.toString(input) +
                            ". k:" + k +
                            ". expected: " + output +
                            ". actual: " + result
            );

            result = maxScoreWithHelloInterviewOptimized(input, k);
            System.out.println(
                    (output==result ? "✅" :"🔴") +
                            ". [maxScoreWithHelloInterviewOptimized]" +
                            ". input: " + Arrays.toString(input) +
                            ". k:" + k +
                            ". expected: " + output +
                            ". actual: " + result
            );

        }
    }

    static int maxScoreWithSlidingWindow(int[] cards, int k) {
        if (cards.length < k) {
            return 0;
        }

        int maxSum = Integer.MIN_VALUE;
        // starting from last k and moving the window until first k
        int start = cards.length - k;

        // ℹ️ trick: total number of combinations we need to try, which is k+1
        int count = (k == cards.length) ? 1 : k + 1;

        while (count > 0) {
            int sum = 0;

            // ⚠️ there is no need to iterate over it again as window has shifter by just one
            for (int i = 0; i < k; i++) {
                int x = start + i;
                int index = (x < cards.length) ? x : (x - cards.length);
                sum += cards[index];
            }

            if (sum > maxSum) {
                maxSum = sum;
            }

            start++;
            count--;
        }

        return maxSum;
    }

    static int maxScoreWithSlidingWindowOptimized(int[] cards, int k) {
        int len = cards.length;
        if (len < k) {
            return 0;
        }
        int max_sum = 0;
        int start = len-k;
        int current_sum = 0;

        // last k cards
        for (int i=start; i<start+k; i++) {
            current_sum += cards[i];
        }

        // optional optimization
        if (len == k) {
            return current_sum;
        }

        // keep moving start from -k to 0
        for (int i=start; i<=len; i++) {
            max_sum = Math.max(max_sum, current_sum);

            current_sum -= cards[(start >= len) ? (start-len) : start];
            start++;
            int end = start+k-1;
            current_sum += cards[(end >= len) ? (end-len) : end];
        }
        return max_sum;
    }

    /*
    When you pick k cards from either end of the array,
    you're actually leaving behind n - k consecutive cards in the middle that you didn't pick.
    So you start with leaving behind first n-k and then move the window that you leave behind.
     */
    static int maxScoreFromHelloInterview(int[] cards, int k) {
        int total = 0;
        for (int card : cards) {
            total += card;
        }

        if (k == cards.length) {
            return total;
        }
        int state = 0;
        int maxPoints = 0;
        int start = 0;
        for (int end = 0; end < cards.length; end++) {
            state += cards[end];
            if (end - start + 1 == cards.length - k) {
                maxPoints = Math.max(total - state, maxPoints);
                state -= cards[start];
                start++;
            }
        }
        return maxPoints;
    }

    /*
    Use a fixed-length sliding window of size n - k to find the minimum sum of any consecutive n - k cards.
    For each window position, calculate total - window_sum to get the corresponding score, and track the maximum.
    This runs in O(n) time and O(1) space.
    When k is much smaller than n, you can skip the middle of the array entirely.
    Start with the first k cards as your pick.
    Then, one step at a time, give back the innermost card from the front and take the next card from the back.
    After k steps you've tried all k + 1 splits, so the work is O(k):
     */
    static Integer maxScoreWithHelloInterviewOptimized(int[] cards, Integer k) {
        int n = cards.length;
        int state = 0;
        for (int i = 0; i < k; i++) {
            state += cards[i];
        }
        int maxPoints = state;
        for (int i = 1; i <= k; i++) {
            state += cards[n - i] - cards[k - i];
            maxPoints = Math.max(maxPoints, state);
        }
        return maxPoints;
    }

}
