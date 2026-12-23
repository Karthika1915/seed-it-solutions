# [Q4387] Sum of Array elements

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Arrays-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-CCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q4387` |
| **Level** | Topic Practice |
| **Category** | Arrays |
| **Difficulty** | Easy |
| **QB Track** | `CCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

Given an array AAA, Output the sum of all elements in AAA.


Input Format

The first line of input will contain a single integer NNN denoting the number of elements in AAA.
the second line contains NNN space-separated integers denoting elements of the array AAA.


Output Format
Output a single integer, sum of all the elements in the array AAA.

## Input Format

First line contains an integer T, the number of test cases. Each test case consists of two lines: the first line contains an integer N, the size of the array. The second line contains N space‑separated integers denoting the array elements.

## Output Format

For each test case, output a single line containing the sum of the N integers of that test case.

## Examples

### Example 1

**Input:**
```text
1
5
8 2 4 1 4
```

**Expected Output:**
```text
19
```

**Explanation:** There is a single test case. the array [8,2,4,1,4] sums to 8+2+4+1+4 = 19.

### Example 2

**Input:**
```text
1
3
-1 0 1
```

**Expected Output:**
```text
0
```

**Explanation:** Single test case, sum of [-1,0,1] is 0.

### Example 3

**Input:**
```text
1
1
10
```

**Expected Output:**
```text
10
```

**Explanation:** Single element array [10] sums to 10.

## Constraints

- `1 <= T <= 10`
- `1 <= N <= 1000`
- `-1000 <= A_i <= 1000`

## Target Complexity

- **Time Complexity:** `O(N) per test case, O(total N) over all test cases.`
- **Space Complexity:** `O(1) auxiliary space.`

## Tags

`Array` `Summation` `Searching` 

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
