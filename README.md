# Longest Valid Parentheses

This repository contains multiple Java implementations to solve the "Longest Valid Parentheses" algorithmic problem. It includes various solutions ranging from a basic Brute Force approach to highly optimized Dynamic Programming and Two-Pass Counter methods.

## Problem

Given a string containing just the characters `'('` and `')'`, find the length of the longest substring that forms valid parentheses.

### Examples

| Input       | Output | Explanation              |
|-------------|--------|--------------------------|
| `"(()"`     | `2`    | `"()"` is the longest valid substring |
| `")()())"`  | `4`    | `"()()"` is the longest valid substring |
| `""`        | `0`    | Empty string has no valid substring |

## Project Structure

```
src/main/java/com/aashish06/longestvalidparentheses/
├── BruteForceApproach.java          # O(n³) time, O(n) space
├── DynamicProgrammingApproach.java  # O(n) time, O(n) space
├── StackApproach.java               # O(n) time, O(n) space
└── TwoPassCounterApproach.java      # O(n) time, O(1) space
```

## Approaches

| # | Approach            | Time       | Space  | File                          |
|---|---------------------|------------|--------|-------------------------------|
| 1 | Brute Force         | O(n³)      | O(n)   | `BruteForceApproach.java`     |
| 2 | Dynamic Programming | O(n)       | O(n)   | `DynamicProgrammingApproach.java` |
| 3 | Stack (Indices)     | O(n)       | O(n)   | `StackApproach.java`          |
| 4 | Two-Pass Counter    | O(n)       | O(1)   | `TwoPassCounterApproach.java` |

## How to Run

Compile and run any approach from the project root:

```bash
# Compile
javac -d out src/main/java/com/aashish06/longestvalidparentheses/*.java

# Run (replace with desired class)
java -cp out com.aashish06.longestvalidparentheses.BruteForceApproach
java -cp out com.aashish06.longestvalidparentheses.DynamicProgrammingApproach
java -cp out com.aashish06.longestvalidparentheses.StackApproach
java -cp out com.aashish06.longestvalidparentheses.TwoPassCounterApproach
```

## Approach Summaries

### 1. Brute Force
Generate all substrings, skip odd-length ones, validate each with a stack, and track the maximum valid length.

### 2. Dynamic Programming
Define `dp[i]` as the length of the longest valid parentheses substring ending at index `i`. Handle two cases: adjacent `()` pairs and nested `(...)` structures.

### 3. Stack (Optimal Space for Stack-Based)
Store indices on a stack with an initial `-1` sentinel. On matching `)`, compute substring length using the index below the top of the stack.

### 4. Two-Pass Counter (Most Optimal)
Use left/right counters scanning left-to-right and right-to-left. Reset counters when unmatched parentheses appear. Achieves O(1) extra space.
