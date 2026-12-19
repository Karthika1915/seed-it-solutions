# [Q0.291] Niven / Harshad Number Divisibility

![Level](https://img.shields.io/badge/Level-1-0f766e?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Beginner-brightgreen?style=flat-square) ![Category](https://img.shields.io/badge/Category-Math-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-CCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q0.291` |
| **Level** | Level 1 |
| **Category** | Math |
| **Difficulty** | Beginner |
| **QB Track** | `CCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

Niven numbers are positive integers greater than 0 that are divisible by the sum of their digits. For
example, 42 is a Niven number, it is divisible by 4 + 2 = 6. You are given a function,
int CheckNivenNumber(int n);
int CheckNivenNumber(int n);
static int CheckNivenNumber(int n);
static int CheckNivenNumber(int n);
def CheckNivenNumber(n)
The function accepts an integer 'n' as its argument. Implement the function to check if 'n' is Niven.
If 'n' Niven, then return the number of times it is divisible by the sum of its digits (i.e. the quotient),
else return 0. Assume that 'n' > 0.

## Input Format

Integers

## Output Format

Integer

## Examples

### Example 1

**Input:**
```text
36
```

**Expected Output:**
```text
4
```

**Explanation:** Example demonstrating If number is divisible by sum of its digits, print N / sum, else 0.

### Example 2

**Input:**
```text
57
```

**Expected Output:**
```text
0
```

**Explanation:** Example demonstrating If number is divisible by sum of its digits, print N / sum, else 0.

## Constraints

- `1 <= N <= 10^9`

## Target Complexity

- **Time Complexity:** `O(D)`
- **Space Complexity:** `O(1)`

## Tags

`cprogram` 

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
