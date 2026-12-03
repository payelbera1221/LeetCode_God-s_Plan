# 1672. Richest Customer Wealth

**Platform:** LeetCode

**Problem Number:** 1672

**Difficulty:** Easy

**Topic:** Arrays | 2D Arrays

## Problem Description

You are given an `m x n` integer grid `accounts`, where `accounts[i][j]` represents the amount of money the `i-th` customer has in the `j-th` bank account.

Return the wealth that the richest customer has.

A customer's wealth is the total amount of money they have across all their bank accounts.

## Approach: Nested Loops

1. Initialize `maxWealth` to 0.
2. Traverse each customer's bank accounts using an outer loop.
3. Initialize `currentCustomerWealth` to 0 for each customer.
4. Use an inner loop to calculate the total wealth of that customer.
5. After calculating the complete wealth, update `maxWealth`.
6. Return the maximum wealth.

## Example

**Input:**
```text
accounts = [[1,2,3],[3,2,1]]
```

**Output:**
```text
6
```

**Explanation:**
- Customer 1 wealth = 1 + 2 + 3 = 6
- Customer 2 wealth = 3 + 2 + 1 = 6
- Richest customer wealth = 6

## Complexity Analysis

- **Time Complexity:** O(m × n), where m is the number of customers and n is the number of bank accounts per customer.
- **Space Complexity:** O(1), using constant extra space.

## Key Concepts

- 2D Arrays
- Nested Loops
- Array Traversal
- Math.max()

## LeetCode Link

https://leetcode.com/problems/richest-customer-wealth/