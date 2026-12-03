# 412. Fizz Buzz

**Platform:** LeetCode

**Problem Number:** 412

**Difficulty:** Easy

**Topic:** Basic Programming | Loops | Conditional Statements

## Problem Description

Given an integer `n`, return a string array answer (1-indexed) where:

- `answer[i] == "FizzBuzz"` if `i` is divisible by both 3 and 5.
- `answer[i] == "Fizz"` if `i` is divisible by 3.
- `answer[i] == "Buzz"` if `i` is divisible by 5.
- `answer[i] == i` (as a string) if none of the above conditions are true.

## Approach

1. Create an ArrayList to store the results.
2. Iterate from 1 to n.
3. Check divisibility by both 3 and 5 first.
4. Otherwise, check divisibility by 3.
5. Then check divisibility by 5.
6. If none of the conditions match, convert the number into a string.
7. Return the result list.

## Example

**Input:**
```text
n = 15
```

**Output:**
```text
["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"]
```

## Complexity Analysis

- **Time Complexity:** O(n) — One iteration from 1 to n.
- **Space Complexity:** O(n) — Stores n strings in the result list.

## Key Concepts

- For Loop
- If-Else Conditions
- Modulo Operator (%)
- ArrayList
- String.valueOf()

## LeetCode Link

https://leetcode.com/problems/fizz-buzz/