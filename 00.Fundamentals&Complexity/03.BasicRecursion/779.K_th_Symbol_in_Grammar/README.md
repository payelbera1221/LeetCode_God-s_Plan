# 779. K-th Symbol in Grammar

**Platform:** LeetCode

**Problem Number:** 779

**Difficulty:** Medium

**Topic:** Recursion | Binary Tree | Bit Manipulation

## Problem Description

We build a table of `n` rows (1-indexed).

- In the first row, we write `0`.
- In every subsequent row, each occurrence of `0` is replaced with `01`, and each occurrence of `1` is replaced with `10`.

Given two integers `n` and `k`, return the `k`th (1-indexed) symbol in the `n`th row.

## Approach

1. If `n == 1`, return `0` because the first row contains only one symbol. This is the base case.
2. Check whether `k` is even or odd.
3. If `k` is even:
   - Move to the previous row using `n - 1`.
   - Find the parent position using `k / 2`.
   - Invert the parent's value using `1 - kthGrammar(n - 1, k / 2)`.
4. If `k` is odd:
   - Move to the previous row using `n - 1`.
   - Find the parent position using `(k + 1) / 2`.
   - Return the parent's value without changing it.
5. Continue recursively until the base case is reached.

## Example 1

**Input:**
```text
n = 1, k = 1
```

**Output:**
```text
0
```

## Example 2

**Input:**
```text
n = 2, k = 1
```

**Output:**
```text
0
```

## Example 3

**Input:**
```text
n = 2, k = 2
```

**Output:**
```text
1
```

## Example 4

**Input:**
```text
n = 4, k = 5
```

**Output:**
```text
1
```

**Explanation:**

The rows are:

```text
Row 1: 0
Row 2: 01
Row 3: 0110
Row 4: 01101001
```

The 5th symbol in row 4 is `1`.

## Complexity Analysis

- **Time Complexity:** O(n) — Each recursive call reduces `n` by 1.
- **Space Complexity:** O(n) — Recursive calls use the call stack.

## Key Concepts

- Recursion
- Base Case
- Odd and Even Position
- Parent Position Mapping
- Binary Tree Concept
- Recursive Value Inversion

## LeetCode Link

https://leetcode.com/problems/k-th-symbol-in-grammar/