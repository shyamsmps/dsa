package algo.dp;

import java.util.Arrays;

/*
Write a function that, given an integer n, returns an array dp of size n + 1,
where dp[i] stores the count of '1' bits in the binary form of i.

Input: 6
Output: [0,1,1,2,1,2,2]
Explanation:
0 --> 0
1 --> 1
2 --> 10
3 --> 11
4 --> 100
5 --> 101
6 --> 110
 */
public class CountingBinaryBits {

    static void main() {
        int[] output = {0,1,1,2,1,2,2,3,1,2,2,3,2,3,3,4,1,2,2,3,2,3,3,4,2,3,3,4,3,4,4,5};
        int[] result = count_bits(31);

        String emoji = Arrays.equals(output, result) ? "✅" : "❌";
        System.out.printf("%s expected: %s, actual: %s%n",
                emoji, Arrays.toString(output), Arrays.toString(result));
    }

    /*
    any binary number can be broken down into two parts: the least-significant (rightmost bit), and the rest of the bits.
    The rest of the bits can be expressed as the binary number divided by 2 (rounded down), or i >> 1.
    If we know the number of 1's in the binary representation of i // 2,
    then the number of 1's in the binary representation of i is that number plus 1 if the rightmost bit is 1.
    We can tell if the least significant bit is 1 by checking if i is odd.
     */
    static int[] count_bits(int n) {
        int[] result = new int[n+1];
        for (int i=1; i<=n; i++) {
            result[i] = result[i/2] + i%2;
        }
        return result;
    }

}
