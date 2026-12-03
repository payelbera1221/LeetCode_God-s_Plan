# 1281. Subtract the Product and Sum of Digits of an Integer

**Platform:** LeetCode

**Problem Number:** 1281

**Difficulty:** Easy

**Topic:** Basic Math | Digit Manipulation

## Problem Description

Given an integer `n`, return the difference between the product of its digits and the sum of its digits.

## Approach: Digit Extraction

1. Initialize `sum = 0` and `product = 1`.
2. Extract the last digit using `n % 10`.
3. Add the digit to `sum`.
4. Multiply the digit with `product`.
5. Remove the last digit using `n / 10`.
6. Repeat until the number becomes zero.
7. Return `product - sum`.

## Example

**Input:**
```text
n = 234
```

**Output:**
```text
15
```

**Explanation:**

- Product = 2 × 3 × 4 = 24
- Sum = 2 + 3 + 4 = 9
- Difference = 24 - 9 = 15

## Complexity Analysis

- **Time Complexity:** O(log n) — Processes each digit once.
- **Space Complexity:** O(1) — Uses constant extra space.

## Key Concepts

- While Loop
- Modulo Operator (%)
- Integer Division (/)
- Digit Extraction
- Basic Arithmetic

## LeetCode Link

https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/