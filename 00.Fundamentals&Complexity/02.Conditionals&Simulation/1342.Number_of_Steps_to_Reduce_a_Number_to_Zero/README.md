# 1342. Number of Steps to Reduce a Number to Zero

**Platform:** LeetCode

**Problem Number:** 1342

**Difficulty:** Easy

**Topic:** Basic Math | Conditional Statements | Loops

## Problem Description

Given an integer `num`, return the number of steps to reduce it to zero.

In each step:
- If the current number is even, divide it by 2.
- If the current number is odd, subtract 1.

Continue until the number becomes zero.

## Approach: While Loop

1. Initialize `count = 0`.
2. Run a while loop until `num` becomes zero.
3. Check whether the number is even using `num % 2 == 0`.
4. If even, divide it by 2.
5. Otherwise, subtract 1.
6. Increment the step counter after every operation.
7. Return the total count.

## Example

**Input:**
```text
num = 14
```

**Output:**
```text
6
```

**Explanation:**

14 → 7 → 6 → 3 → 2 → 1 → 0

Total steps = 6.

## Complexity Analysis

- **Time Complexity:** O(log n) — The number is repeatedly reduced, with at most logarithmically many operations.
- **Space Complexity:** O(1) — Only a counter is used.

## Key Concepts

- While Loop
- If-Else Conditions
- Modulo Operator (%)
- Integer Division
- Counter Variable

## LeetCode Link

https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/