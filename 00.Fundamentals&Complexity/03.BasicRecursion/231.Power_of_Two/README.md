# 231. Power of Two

**Platform:** LeetCode

**Problem Number:** 231

**Difficulty:** Easy

**Topic:** Basic Programming | Recursion | Mathematics

## Problem Description

Given an integer `n`, return `true` if it is a power of two. Otherwise, return `false`.

An integer `n` is a power of two if there exists an integer `x` such that `n == 2^x`.

## Approach

1. Check if `n` is less than or equal to 0. If yes, return `false` because powers of two must be positive.
2. If `n == 1`, return `true` because 1 is equal to 2⁰. This is the base case.
3. Check if `n` is odd using the modulo operator (`%`).
4. If `n` is odd and greater than 1, return `false`.
5. Otherwise, divide `n` by 2 and recursively call the same function.
6. Continue until the base case or a condition returns the result.

## Example 1

**Input:**
```text
n = 16
```

**Output:**
```text
true
```

**Explanation:**
16 = 2⁴, so it is a power of two.

## Example 2

**Input:**
```text
n = 3
```

**Output:**
```text
false
```

## Example 3

**Input:**
```text
n = 1
```

**Output:**
```text
true
```

**Explanation:**
1 = 2⁰.

## Complexity Analysis

- **Time Complexity:** O(log n) — Each recursive call divides `n` by 2.
- **Space Complexity:** O(log n) — Recursive calls use the call stack.

## Key Concepts

- Recursion
- Base Case
- If-Else Conditions
- Modulo Operator (%)
- Integer Division
- Power of Two

## LeetCode Link

https://leetcode.com/problems/power-of-two/