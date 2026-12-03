# 344. Reverse String

**Platform:** LeetCode

**Problem Number:** 344

**Difficulty:** Easy

**Topic:** String | Two Pointers

## Problem Description

Write a function that reverses a string.

The input string is given as an array of characters `s`.

You must reverse the input array in-place with O(1) extra memory.

## Approach: Two Pointers

1. Initialize `left` to 0.
2. Initialize `right` to the last index of the array.
3. Run a loop while `left < right`.
4. Swap the characters at the left and right positions.
5. Increment `left` and decrement `right`.
6. Continue until both pointers meet or cross.

## Example

**Input:**
```text
s = ['h','e','l','l','o']
```

**Output:**
```text
['o','l','l','e','h']
```

## Complexity Analysis

- **Time Complexity:** O(n) — Each pair of characters is swapped once.
- **Space Complexity:** O(1) — Reversal happens in-place.

## Key Concepts

- Two Pointers
- Character Arrays
- Swapping
- In-place Array Manipulation

## LeetCode Link

https://leetcode.com/problems/reverse-string/