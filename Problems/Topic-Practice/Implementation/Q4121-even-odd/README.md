# [Q4121] Even odd

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Implementation-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-CCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q4121` |
| **Level** | Topic Practice |
| **Category** | Implementation |
| **Difficulty** | Easy |
| **QB Track** | `CCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

Write a program that Accepts the count of test cases t, then for each test case, reads an integer num, checks if it's even using the isEven function, and outputs "Even" or "Odd" accordingly

## Input Format

First line contains T, the number of test cases. Each of the next T lines contains a single integer num.

## Output Format

For each test case, print "Even" if num is even, otherwise print "Odd". Each answer is printed on its own line.

## Examples

### Example 1

**Input:**
```text
3
2
6
5
```

**Expected Output:**
```text
Even
Even
Odd
```

**Explanation:** 2 and 6 are divisible by 2, therefore "Even". 5 leaves a remainder of 1, therefore "Odd".

### Example 2

**Input:**
```text
2
10
20
```

**Expected Output:**
```text
Even
Even
```

**Explanation:** Both 10 and 20 are multiples of 2, so the answer for each test case is "Even".

### Example 3

**Input:**
```text
1
7
```

**Expected Output:**
```text
Odd
```

**Explanation:** 7 is not divisible by 2, hence the output is "Odd".

## Constraints

- `1 <= T <= 10`
- `1 <= num <= 1000`
- `All values are integers`

## Target Complexity

- **Time Complexity:** `O(T) total, O(1) per test case`
- **Space Complexity:** `O(1) – only a few primitive variables are used.`

## Tags

`Even` `Odd` `Modulo` `Functions & Scope` 

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
