package com.aashish06.longestvalidparentheses;

import java.util.Stack;

/**
 * Approach 1: Brute Force
 *
 * Algorithm:
 * 1. Generate all substrings.
 * 2. Ignore odd-length substrings.
 * 3. Check if the substring is valid using a stack.
 * 4. Update the maximum valid length.
 *
 * Time Complexity: O(n³) — O(n²) substrings × O(n) validation each
 * Space Complexity: O(n) — stack
 */
public class BruteForceApproach {

    public static int longestValidParentheses(String s) {
        int maxLength = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if ((j - i + 1) % 2 == 0 && isValid(s.substring(i, j + 1))) {
                    maxLength = Math.max(maxLength, j - i + 1);
                }
            }
        }

        return maxLength;
    }

    private static boolean isValid(String str) {
        Stack<Character> stack = new Stack<>();

        for (char ch : str.toCharArray()) {
            if (ch == '(') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                stack.pop();
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(longestValidParentheses("(()"));      // 2
        System.out.println(longestValidParentheses(")()())"));   // 4
        System.out.println(longestValidParentheses(""));          // 0
    }
}
