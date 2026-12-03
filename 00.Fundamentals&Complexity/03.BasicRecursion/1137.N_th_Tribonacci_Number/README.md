# 1137. N-th Tribonacci Number

**Platform:** LeetCode

**Problem Number:** 1137

**Difficulty:** Easy

**Topic:** Dynamic Programming | Recursion | Memoization

## Problem Description

The Tribonacci sequence is defined as follows:

- T(0) = 0
- T(1) = 1
- T(2) = 1
- T(n) = T(n - 1) + T(n - 2) + T(n - 3), for n >= 3.

Given an integer `n`, return the value of T(n).

## Approach: Recursion with Memoization (Top-Down DP)

1. Create an integer array `dp` of size `n + 1` to store previously calculated Tribonacci numbers.
2. Initialize all elements of the `dp` array with `-1` using `Arrays.fill()`.
3. Call the recursive `solve()` function.
4. Define the base cases:
   - If `n == 0`, return `0`.
   - If `n == 1` or `n == 2`, return `1`.
5. Check whether `dp[n]` already contains a calculated value. If yes, return it to avoid repeated calculations.
6. Otherwise, calculate the current Tribonacci number by adding the previous three values.
7. Store the calculated result in `dp[n]`.
8. Return `dp[n]`.

## Example 1

**Input:**
```text
n = 4
```

**Output:**
```text
4
```

**Explanation:**

T(4) = T(3) + T(2) + T(1)

= 2 + 1 + 1 = 4

## Example 2

**Input:**
```text
n = 25
```

**Output:**
```text
1389537
```

## Complexity Analysis

- **Time Complexity:** O(n) — Each Tribonacci value is calculated only once and stored in the DP array.
- **Space Complexity:** O(n) — The DP array requires O(n) space, and the recursion stack can also require O(n) space.

## Key Concepts

- Dynamic Programming
- Recursion
- Memoization
- Top-Down Approach
- Base Cases
- DP Array
- Arrays.fill()

## LeetCode Link

https://leetcode.com/problems/n-th-tribonacci-number/