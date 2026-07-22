package com.aashish06.longestvalidparentheses;

import java.util.Stack;

/**
 * Approach 3: Stack (Optimal Stack-Based)
 *
 * Store indices instead of characters. Initially push -1 as a base index
 * before the start of any valid substring.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
public class StackApproach {

    public static int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);

        int max = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();

                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    max = Math.max(max, i - stack.peek());
                }
            }
        }

        return max;
    }

    public static void main(String[] args) {
        System.out.println(longestValidParentheses("(()"));      // 2
        System.out.println(longestValidParentheses(")()())"));   // 4
        System.out.println(longestValidParentheses(""));          // 0
    }
}
