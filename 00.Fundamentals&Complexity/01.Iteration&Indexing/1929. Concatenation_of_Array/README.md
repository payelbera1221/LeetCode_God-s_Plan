# 1929. Concatenation of Array

**Platform:** LeetCode

**Problem Number:** 1929

**Difficulty:** Easy

**Topic:** Array

## Problem Description

Given an integer array `nums` of length `n`, create an array `ans` of length `2n` where:

- `ans[i] = nums[i]`
- `ans[i + n] = nums[i]`

In other words, concatenate the array with itself.

## Approach

1. Find the length of the original array.
2. Create a new array of size `2 * n`.
3. Iterate through the new array.
4. Use the modulo operator (`%`) to access elements from the original array.
5. Return the resulting array.

## Example

**Input:**
```text
nums = [1, 2, 1]
```

**Output:**
```text
[1, 2, 1, 1, 2, 1]
```

## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

## Key Learning

- Array traversal
- Array creation
- Modulo operator (`%`)

## LeetCode Link

https://leetcode.com/problems/concatenation-of-array/