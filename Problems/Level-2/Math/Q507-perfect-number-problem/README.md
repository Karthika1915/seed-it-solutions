# [Q507] Perfect Number Problem

![Level](https://img.shields.io/badge/Level-2-0f766e?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Math-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q507` |
| **Level** | Level 2 |
| **Category** | Math |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

A [**perfect number**](https://en.wikipedia.org/wiki/Perfect_number) is a **positive integer** that is equal to the sum of its **positive divisors**, excluding the number itself. A **divisor** of an integer `x` is an integer that can divide `x` evenly.

With an integer `n`, output `true` *if* `n` *is a perfect number, otherwise output* `false`.

**Example 1:**

```
Input: num = 28
Output: true
Explanation: 28 = 1 + 2 + 4 + 7 + 14
1, 2, 4, 7, and 14 are all divisors of 28.
```

**Example 2:**

```
Input: num = 7
Output: false
```

**Constraints:**

* `1 <= num <= 10^8`

## Input Format

Single line: JSON array of all arguments, e.g. [arg1, arg2, ...]

## Output Format

Single line: JSON-serialised return value

## Examples

### Example 1

**Input:**
```text
[28]
```

**Expected Output:**
```text
true
```

**Explanation:** 28 = 1 + 2 + 4 + 7 + 14
1, 2, 4, 7, and 14 are all divisors of 28.

### Example 2

**Input:**
```text
[7]
```

**Expected Output:**
```text
false
```

**Explanation:** The positive divisors of 7 excluding 7 contain only 1, so their sum is 1, not 7.

## Constraints

- `1 <= num <= 10^8`

## Target Complexity

- **Time Complexity:** `O(sqrt(n))`
- **Space Complexity:** `O(1)`

## Tags

`math` 

## Asked By Companies

`Amazon` `Google` `Meta` `Microsoft` `Bloomberg` `Accenture` `Grammarly` `Fallible`

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
