package com.aashish06.longestvalidparentheses;

/**
 * Approach 2: Dynamic Programming
 *
 * Let dp[i] = length of the longest valid parentheses substring ending at index i.
 *
 * Case 1 — adjacent pair ...():
 *   If s[i] == ')' && s[i-1] == '('
 *   Then dp[i] = dp[i-2] + 2
 *
 * Case 2 — nested pair ...)):
 *   If s[i] == ')' && s[i-1] == ')'
 *   Find matching '(' at previousIndex = i - dp[i-1] - 1
 *   If valid, dp[i] = dp[i-1] + 2 + dp[previousIndex-1]
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
public class DynamicProgrammingApproach {

    public static int longestValidParentheses(String s) {
        int n = s.length();
        int[] dp = new int[n];
        int max = 0;

        for (int i = 1; i < n; i++) {
            if (s.charAt(i) == ')') {
                if (s.charAt(i - 1) == '(') {
                    dp[i] = 2;
                    if (i >= 2) {
                        dp[i] += dp[i - 2];
                    }
                } else {
                    int prev = i - dp[i - 1] - 1;

                    if (prev >= 0 && s.charAt(prev) == '(') {
                        dp[i] = dp[i - 1] + 2;
                        if (prev > 0) {
                            dp[i] += dp[prev - 1];
                        }
                    }
                }

                max = Math.max(max, dp[i]);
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
