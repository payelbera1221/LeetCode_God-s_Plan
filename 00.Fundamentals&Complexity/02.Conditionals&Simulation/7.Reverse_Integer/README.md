# 7. Reverse Integer

**Platform:** LeetCode

**Problem Number:** 7

**Difficulty:** Medium

**Topic:** Math | Digit Manipulation | Overflow Handling

## Problem Description

Given a signed 32-bit integer `x`, return `x` with its digits reversed.

If reversing the integer causes the value to go outside the signed 32-bit integer range, return `0`.

Assume the environment does not allow storing 64-bit integers.

## Approach: Digit Extraction and Overflow Checking

1. Initialize `rev = 0`.
2. Extract the last digit using `x % 10`.
3. Check whether appending the digit would cause integer overflow.
4. If overflow is possible, return `0`.
5. Otherwise, update the reversed number using `rev * 10 + d`.
6. Remove the last digit using `x / 10`.
7. Repeat until `x` becomes zero.
8. Return the reversed integer.

## Example 1

**Input:**
```text
x = 123
```

**Output:**
```text
321
```

## Example 2

**Input:**
```text
x = -123
```

**Output:**
```text
-321
```

## Example 3

**Input:**
```text
x = 120
```

**Output:**
```text
21
```

## Overflow Handling

Java's signed integer range is:

- Maximum: `2147483647`
- Minimum: `-2147483648`

Before calculating `rev * 10 + d`, check:

- Whether `rev` exceeds `Integer.MAX_VALUE / 10`.
- Whether the last digit exceeds `7` when the positive boundary is reached.
- Whether `rev` is below `Integer.MIN_VALUE / 10`.
- Whether the last digit is below `-8` when the negative boundary is reached.

Return `0` if overflow would occur.

## Complexity Analysis

- **Time Complexity:** O(log |x|) — Each digit is processed once.
- **Space Complexity:** O(1) — Uses only a few variables.

## Key Concepts

- Digit Extraction
- Modulo Operator (%)
- Integer Division (/)
- Integer Overflow
- Integer.MAX_VALUE
- Integer.MIN_VALUE

## LeetCode Link

https://leetcode.com/problems/reverse-integer/