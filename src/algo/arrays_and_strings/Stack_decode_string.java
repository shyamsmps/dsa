package algo.arrays_and_strings;

import java.util.ArrayDeque;
import java.util.Deque;

/*
Given an encoded string s, write a function to return its decoded string.

The encoding rule is k[encoded_string],
where the encoded_string inside the square brackets is repeated exactly k times.
k is always a positive integer, and the brackets can be nested.

You can assume the input is always well-formed:
there are no extra spaces,
every square bracket is properly matched,
and digits only ever appear to specify a repeat count k (so you won't see input like 3a or 2[4]).

Constraints:
1 <= s.length
s consists of lowercase English letters, digits, and the square brackets [ and ].
All repeat counts k are positive integers and may have more than one digit (for example, 10[a]).
The input string is guaranteed to be valid.

Example 1:
Inputs: "3[a]2[bc]"
Output: "aaabcbc"
(Explanation: 3[a] decodes to "aaa" and 2[bc] decodes to "bcbc".)

Example 2:
Inputs: "3[a2[c]]"
Output: "accaccacc"
(Explanation: the inner 2[c] becomes "cc", so a2[c] is "acc", which is then repeated 3 times.)

Example 3:
Inputs: "2[abc]3[cd]ef"
Output: "abcabccdcdcdef"
 */
public class Stack_decode_string {

    static boolean debug = true;

    static void main() {
        String[] inputs = {
                "3[a]2[bc]",
                "3[a2[c]]",
                "2[abc]3[cd]ef",
                "abc3[cd]xyz",
                "10[a]",
                "2[3[a]b]",
                "3[z2[xy]]",
                "2[a2[b3[c]]]"

        };
        String[] outputs = {
                "aaabcbc",
                "accaccacc",
                "abcabccdcdcdef",
                "abccdcdcdxyz",
                "aaaaaaaaaa",
                "aaabaaab",
                "zxyxyzxyxyzxyxy",
                "abcccbcccabcccbccc"
        };

        for (int i=0; i<inputs.length; i++) {
            String input = inputs[i];
            String expected = outputs[i];
//            String result = decodeStringFirstVersion(input);
            String result = decodeStringOptimized(input);

            System.out.println(
                    (expected.equals(result) ? "✅" :"🔴") +
                            ". input: " + input +
                            ". expected: " + expected +
                            ". actual: " + result
            );

        }
    }

    static String decodeStringFirstVersion(String s) {

        String output = "";

        // a bit too much to convert char to string, string back to char etc
        // maybe have two stacks ? one for calculated string ?
        Deque<String> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == ']') {

                // get string
                String temp = "";
                while (!stack.isEmpty() && !"[".equals(stack.peekLast())) {
                    temp = stack.pollLast() + temp;
                }
                stack.pollLast();

                // get number
                String number = "";
                while (!stack.isEmpty() && stack.peekLast().charAt(0) >= '0' && stack.peekLast().charAt(0) <= '9') {
                    number = stack.pollLast() + number;
                }

                String temp1 = "";
                for (int i=0; i< Integer.parseInt(number); i++) {
                    temp1 += temp;
                }

                if (!stack.isEmpty()) {
                    stack.addLast(temp1);
                } else {
                    output += temp1;
                }

            } else {
                stack.addLast(String.valueOf(c));
            }
        }


        while (!stack.isEmpty()) {
            output += stack.pollFirst();
        }


        return output;
    }

    static String decodeStringOptimized(String s) {

        if (debug) {
            System.out.printf("input: %s%n", s);
        }

        String current_s = "", current_n = "";

        Deque<Integer> listInt = new ArrayDeque<>();
        Deque<String> listString = new ArrayDeque<>();

        //"aa3[a2[c]]"

        for (char c : s.toCharArray()) {
            if (debug) {
                System.out.printf("c: %c, current_s: %s, current_n: %s, int statck: %s, string stack: %s%n",
                        c, current_s, current_n,
                        listInt.toString(), listString.toString());
            }
            if (c == '[') {
                // add string calculated so far to the stack, it may even be empty that is fine
                // we will append it current in next closing bracket
                listString.addLast(current_s);
                // add number to the stack, we will pop it when corresponding bracket closes
                listInt.addLast(Integer.parseInt(current_n));
                // reset both after pushing
                current_s = "";
                current_n = "";
            } else if (c == ']') {
                current_s = listString.pollLast() + current_s.repeat(listInt.pollLast());
            } else if (Character.isDigit(c)) {
                current_n += c;
            } else {
                current_s += c;
            }
        }

        return current_s;
    }

}
