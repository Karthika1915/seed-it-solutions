# [Q202] Happy Number Problem

![Level](https://img.shields.io/badge/Level-2-0f766e?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Math-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q202` |
| **Level** | Level 2 |
| **Category** | Math |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

Write an algorithm to determine if a number `n` is happy.

A **happy number** is a number defined by the following process:

* Starting with any positive integer, replace the number by the sum of the squares of its digits.
* Repeat the process until the number equals 1 (where it will stay), or it **loops endlessly in a cycle** which does not include 1.
* Those numbers for which this process **ends in 1** are happy.

Output `true` *if* `n` *is a happy number, and* `false` *if not*.

**Example 1:**

```
Input: n = 19
Output: true
Explanation:
1^2 + 9^2 = 82
8^2 + 2^2 = 68
6^2 + 8^2 = 100
1^2 + 0^2 + 0^2 = 1
```

**Example 2:**

```
Input: n = 2
Output: false
```

**Constraints:**

* `1 <= n <= 2^31 - 1`

## Input Format

Single line: JSON array of all arguments, e.g. [arg1, arg2, ...]

## Output Format

Single line: JSON-serialised return value

## Examples

### Example 1

**Input:**
```text
[19]
```

**Expected Output:**
```text
true
```

**Explanation:** 1^2 + 9^2 = 82
8^2 + 2^2 = 68
6^2 + 8^2 = 100
1^2 + 0^2 + 0^2 = 1

### Example 2

**Input:**
```text
[2]
```

**Expected Output:**
```text
false
```

**Explanation:** 2 repeatedly transforms through values that eventually repeat, so the process never reaches 1.

## Constraints

- `1 <= n <= 2^31 - 1`

## Notes

- The digit-square transformation is repeated until the value becomes 1 or a previously seen value is reached.
- A repeated value proves that the process has entered a cycle that does not contain 1.

## Target Complexity

- **Time Complexity:** `O(log n) per transformation; the number of transformations is bounded for the given 32-bit constraint.`
- **Space Complexity:** `O(log n) auxiliary space for the set of seen transformed values; for this constraint the set remains small.`

## Tags

`hash-table` `math` `two-pointers` 

## Asked By Companies

`Amazon` `Google` `Meta` `Microsoft` `Bloomberg` `Apple` `Uber` `Adobe` `TikTok` `Oracle` `Cisco` `PayPal` `Twitter (X)` `JPMorgan Chase` `Airbnb` *+18 more*

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
