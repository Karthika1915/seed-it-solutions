# [Q4113] Print factorial

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Math-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-CCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q4113` |
| **Level** | Topic Practice |
| **Category** | Math |
| **Difficulty** | Easy |
| **QB Track** | `CCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

Write a program that uses a do-while loop to find the factorial of a given number.

## Input Format

First line contains an integer T (1 ≤ T ≤ 10), the number of test cases. Each of the next T lines contains a single integer N (1 ≤ N ≤ 100).

## Output Format

For each test case, output the factorial of N on its own line without leading zeros.

## Examples

### Example 1

**Input:**
```text
1
8
```

**Expected Output:**
```text
40320
```

**Explanation:** 8! = 8×7×6×5×4×3×2×1 = 40320.

### Example 2

**Input:**
```text
1
9
```

**Expected Output:**
```text
362880
```

**Explanation:** 9! = 9×8×7×6×5×4×3×2×1 = 362880.

### Example 3

**Input:**
```text
1
11
```

**Expected Output:**
```text
39916800
```

**Explanation:** 11! = 11×10×9×8×7×6×5×4×3×2×1 = 39916800.

## Constraints

- `1 <= T <= 10`
- `1 <= N <= 100`

## Target Complexity

- **Time Complexity:** `O(N) per test case, O(T·N) total (N ≤ 100, T ≤ 10).`
- **Space Complexity:** `O(1) auxiliary space (the BigInteger grows with the size of the answer).`

## Tags

`Factorial` `BigInteger` `Do-while loop` `Control Flow` 

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
