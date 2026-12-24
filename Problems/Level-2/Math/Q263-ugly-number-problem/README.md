# [Q263] Ugly Number Problem

![Level](https://img.shields.io/badge/Level-2-0f766e?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Math-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q263` |
| **Level** | Level 2 |
| **Category** | Math |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

An **ugly number** is a *positive* integer which does not have a prime factor other than 2, 3, and 5.

With an integer `n`, output `true` *if* `n` *is an **ugly number***.

**Example 1:**

```
Input: n = 6
Output: true
Explanation: 6 = 2 × 3
```

**Example 2:**

```
Input: n = 1
Output: true
Explanation: 1 has no prime factors.
```

**Example 3:**

```
Input: n = 14
Output: false
Explanation: 14 is not ugly since it includes the prime factor 7.
```

**Constraints:**

* `-2^31 <= n <= 2^31 - 1`

## Input Format

Single line: JSON array of all arguments, e.g. [arg1, arg2, ...]

## Output Format

Single line: JSON-serialised return value

## Examples

### Example 1

**Input:**
```text
[6]
```

**Expected Output:**
```text
true
```

**Explanation:** 6 = 2 × 3

### Example 2

**Input:**
```text
[1]
```

**Expected Output:**
```text
true
```

**Explanation:** 1 has no prime factors.

### Example 3

**Input:**
```text
[14]
```

**Expected Output:**
```text
false
```

**Explanation:** 14 is not ugly since it includes the prime factor 7.

## Constraints

- `-2^31 <= n <= 2^31 - 1`

## Target Complexity

- **Time Complexity:** `o(logn)`
- **Space Complexity:** `o(1)`

## Tags

`math` 

## Asked By Companies

`Amazon` `Google` `Meta` `Microsoft` `Bloomberg` `JPMorgan Chase` `Zoho` `TCS` `GitHub`

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
