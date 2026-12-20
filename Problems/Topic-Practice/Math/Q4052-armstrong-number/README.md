# [Q4052] Armstrong Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Math-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-CCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q4052` |
| **Level** | Topic Practice |
| **Category** | Math |
| **Difficulty** | Easy |
| **QB Track** | `CCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

Write a program to check if the given number NNN is Armstrong number.

**Note:** Armstrong number is a number that is equal to the sum of its own digits each raised to the power of the number of digits.


Input Format

The first and only line of input contains a single integer, NNN - The number that needs to be checked.


Output Format

Print on a single line:

`YES` if NNN is Armstrong number.
`NO` otherwise.

## Input Format

First line contains an integer T, the number of test cases. Each of the next T lines contains a single integer N (0 ≤ N ≤ 10^6).

## Output Format

For each test case, print "YES" if N is an Armstrong number, otherwise print "NO". Each answer on its own line.

## Examples

### Example 1

**Input:**
```text
3
153
92727
123
```

**Expected Output:**
```text
YES
YES
NO
```

**Explanation:** 153 has 3 digits: 1^3+5^3+3^3=153 → YES. 92727 has 5 digits: 9^5+2^5+7^5+2^5+7^5=92727 → YES. 123: 1^3+2^3+3^3=36 ≠ 123 → NO.

### Example 2

**Input:**
```text
2
0
1
```

**Expected Output:**
```text
YES
YES
```

**Explanation:** 0 is considered Armstrong (0^1=0). 1 has 1 digit: 1^1=1 → YES.

### Example 3

**Input:**
```text
2
9474
548834
```

**Expected Output:**
```text
YES
YES
```

**Explanation:** 9474 is a 4‑digit Armstrong number. 548834 is a 6‑digit Armstrong number.

## Constraints

- `1 <= T <= 100`
- `0 <= N <= 10^6`
- `All values are integers`

## Target Complexity

- **Time Complexity:** `O(T·d) ≤ O(T·7) i.e. linear in the number of test cases`
- **Space Complexity:** `O(1) besides input and output buffers`

## Tags

`Armstrong number` `Digit manipulation` `Power calculation` `Mathematics` 

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
