# [Q3099] Harshad Number Problem

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Math-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q3099` |
| **Level** | Topic Practice |
| **Category** | Math |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

An integer divisible by the **sum** of its digits is said to be a **Harshad** number. You receive an integer `x`. Output *the sum of the digits* of`x`if`x`is a **Harshad** number, otherwise, output`-1`*.*

**Example 1:**

**Input:** x = 18

**Output:** 9

**Explanation:**

The sum of digits of `x` is `9`. `18` is divisible by `9`. So `18` is a Harshad number and the answer is `9`.

**Example 2:**

**Input:** x = 23

**Output:** -1

**Explanation:**

The sum of digits of `x` is `5`. `23` is not divisible by `5`. So `23` is not a Harshad number and the answer is `-1`.

**Constraints:**

* `1 <= x <= 100`

## Input Format

Single line: JSON array of all arguments, e.g. [arg1, arg2, ...]

## Output Format

Single line: JSON-serialised return value

## Examples

### Example 1

**Input:**
```text
[18]
```

**Expected Output:**
```text
9
```

**Explanation:** Verified sample testcase.

### Example 2

**Input:**
```text
[23]
```

**Expected Output:**
```text
-1
```

**Explanation:** Verified sample testcase.

## Constraints

- `None`

## Tags

`math` 

## Asked By Companies

`Google` `Microsoft`

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
