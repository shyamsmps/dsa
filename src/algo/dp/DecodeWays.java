package algo.dp;

import java.util.Arrays;

/*
You are given a string s containing only digits.
Write a function to return the number of ways to decode using the following mapping:

'1' -> "A"
'2' -> "B"
'3' -> "C"
...
'26' -> "Z"

There may be multiple ways to decode a string.
For example, "14" can be decoded as "AD" or "N".

Input: 101
Output: 1
Explanation: The only way to decode it is "JA".
"01" cannot be decoded into "A" as "1" and "01" are different.
 */
public class DecodeWays {

    static void main() {
        String[] inputs = {
            "12", "226", "0", "06", "30", "100", "1111", "1126"
        };
        int[] outputs = {
            2, 3, 0, 0, 0, 0, 5, 5
        };

        for (int i=0; i<inputs.length; i++) {
            String input = inputs[i];
            int expected = outputs[i];
            int actual = num_decodings(input);
            String emoji = expected == actual ? "✅" : "❌";
            System.out.printf("%s input: %s, expected: %s, actual: %s%n",
                    emoji, input, expected, actual);
        }


    }

    static int num_decodings(String s) {
        if (s == null || s.isEmpty()) return 0;
        int prev = 1;
        int current = s.charAt(0) == '0' ? 0 : 1;
        for (int i=1; i<s.length(); i++) {
            char c = s.charAt(i);
            char p = s.charAt(i-1);

            int result = 0;

            // only two ways to include this current char until this string:
            // individual (single digit) or previous+this one (two digit)

            // with individual
            if (c != '0') {
                result += current;
            }
            // with combining previous one
            if ( (p=='1') || (p=='2' && c<'7') ) {
                result += prev;
            }

            prev = current;
            current = result;

        }
        return current;
    }

    static int numDecodings_FromHelloInterview(String s) {
        if (s == null || s.length() == 0 || s.charAt(0) == '0') {
            return 0;
        }
        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            int digit = Character.getNumericValue(s.charAt(i - 1));
            if (digit != 0) {
                dp[i] += dp[i - 1];
            }

            digit = Integer.parseInt(s.substring(i - 2, i));
            if (digit >= 10 && digit <= 26) {
                dp[i] += dp[i - 2];
            }
        }
        return dp[n];
    }

}
