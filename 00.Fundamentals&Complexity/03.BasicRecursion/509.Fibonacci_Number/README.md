# 509. Fibonacci Number

**Platform:** LeetCode

**Problem Number:** 509

**Difficulty:** Easy

**Topic:** Basic Programming | Recursion | Mathematics

## Problem Description

The Fibonacci numbers form a sequence where each number is the sum of the two preceding numbers, starting from 0 and 1.

Given an integer `n`, return the `n`th Fibonacci number.

The Fibonacci sequence is:

```text
0, 1, 1, 2, 3, 5, 8, 13, 21, 34, ...
```

Mathematically:

- F(0) = 0
- F(1) = 1
- F(n) = F(n - 1) + F(n - 2), for n > 1

## Approach

1. Check if `n == 0`. If yes, return `0` (base case).
2. Check if `n == 1`. If yes, return `1` (base case).
3. Otherwise, recursively calculate the sum of the previous two Fibonacci numbers.
4. Return `fib(n - 1) + fib(n - 2)`.
5. Continue making recursive calls until the base cases are reached.

## Example 1

**Input:**
```text
n = 2
```

**Output:**
```text
1
```

**Explanation:**
F(2) = F(1) + F(0) = 1 + 0 = 1.

## Example 2

**Input:**
```text
n