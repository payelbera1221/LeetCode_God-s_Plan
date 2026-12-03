# 1920. Build Array from Permutation

**Platform:** LeetCode

**Problem Number:** 1920

**Difficulty:** Easy

**Topic:** Arrays

## Problem Description

Given a zero-based permutation array `nums`, build an array `ans` of the same length where:

`ans[i] = nums[nums[i]]`

Return the resulting array.

## Approach

1. Create a new array of the same length as `nums`.
2. Traverse the original array using a loop.
3. For each index `i`, access `nums[i]`.
4. Use that value as an index to access another element: `nums[nums[i]]`.
5. Store the result in the new array.
6. Return the result.

## Example

**Input:**
```text
nums = [0, 2, 1, 5, 3, 4]
```

**Output:**
```text
[0, 1, 2, 4, 5, 3]
```

## Complexity Analysis

- **Time Complexity:** O(n) — One traversal of the array.
- **Space Complexity:** O(n) — A new result array is created.

## Key Concepts

- Array traversal
- Nested array indexing
- Permutations

## LeetCode Link

https://leetcode.com/problems/build-array-from-permutation/