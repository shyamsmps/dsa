package algo.arrays_and_strings;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 Given a string containing just the characters '(' and ')',
 find the length of the longest valid (well-formed) parentheses substring.
 A well-formed parentheses string is one that follows these rules:

 Open brackets must be closed by a matching pair in the correct order.
 For example, given the string "(()", the longest valid parentheses substring is "()",
 which has a length of 2. Another example is the string ")()())",
 where the longest valid parentheses substring is "()()", which has a length of 4.

 Example 1:
 Input: "())))"
 Output:  2
 (Explanation: The longest valid parentheses substring is "()")

 Example 2:
 Input: "((()()())"
 Output: 8
 (Explanation: The longest valid parentheses substring is "(()()())" with a length of 8)

 Example 3:
 Input: ""
 Output: 0
 */
public class Stack_longest_valid_parentheses_substring {

    public static void main(String[] args) {
        String[] inputs = {
                "())))", "((()()())", "", "()(())", "()(()", ")((((()()((()()))", "()", "(", "))", ")()", "()())()"};
        int[] outputs = {2,8,0,6,2,12,2,0,0,2,4};

        for (int i=0; i<inputs.length; i++) {
            String input = inputs[i];
            int expected = outputs[i];
//            String result = decodeStringFirstVersion(input);
            int result = longest_valid_parentheses_standard(input);

            System.out.println(
                    (expected == result ? "✅" :"🔴") +
                            ". input: " + input +
                            ". expected: " + expected +
                            ". actual: " + result
            );
            }

    }

    static int longest_valid_parentheses_standard(String s) {
        int result = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        // first element in the stack is always the boundary that needs to be excluded
        stack.push(-1);
        for (int i=0; i<s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.addLast(i);
            } else {
                stack.pollLast();
                if (stack.isEmpty()) {
                    // no open bracket found, so start the legal string AFTER this point onwards
                    stack.push(i);
                } else {
                    // meaning an open bracket was found, so a valid string found excluding the boundary
                    result = Math.max(result, i-stack.peekLast());
                }

            }
        }

        return result;
    }

    /*
    - Keep track of open brackets' indices in a stack
    - Keep track of valid strings' history with start and end indices
    - If a valid string is found, merge with history entries if it's a continuation
     */
    static int longest_valid_parentheses_own_solution(String s){
        int result = 0;
        // index of open brackets
        Deque<Integer> open_index = new ArrayDeque<>();
        // keep track of valid strings start and end
        Deque<int[]> history = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                open_index.addLast(i);
            }

            // valid
            else if (c == ')' && !open_index.isEmpty()) {
                int start = open_index.pollLast();
                // merge with all previous valid strings
                while (history.peekLast() != null && history.peekLast()[1] >= start - 1) {
                    int[] last = history.pollLast();
                    start = Math.min(last[0], start);
                }
                history.addLast(new int[]{start, i});
                result = Math.max(result, (i - start + 1));
            }

            // invalid, clear everything
            else {
                open_index = new ArrayDeque<>();
                history = new ArrayDeque<>();
            }
        }
        return result;
    }

}
