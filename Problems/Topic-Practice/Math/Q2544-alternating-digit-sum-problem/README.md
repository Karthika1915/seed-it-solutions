# [Q2544] Alternating Digit Sum Problem

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Math-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q2544` |
| **Level** | Topic Practice |
| **Category** | Math |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

You receive a positive integer `n`. Each digit of `n` has a sign according to the following rules:

* The **most significant digit** is assigned a **positive** sign.
* Each other digit has an opposite sign to its adjacent digits.

Output *the sum of all digits with their corresponding sign*.

**Example 1:**

```
Input: n = 521
Output: 4
Explanation: (+5) + (-2) + (+1) = 4.
```

**Example 2:**

```
Input: n = 111
Output: 1
Explanation: (+1) + (-1) + (+1) = 1.
```

**Example 3:**

```
Input: n = 886996
Output: 0
Explanation: (+8) + (-8) + (+6) + (-9) + (+9) + (-6) = 0.
```

**Constraints:**

* `1 <= n <= 10^9`

## Input Format

Single line: JSON array of all arguments, e.g. [arg1, arg2, ...]

## Output Format

Single line: JSON-serialised return value

## Examples

### Example 1

**Input:**
```text
[521]
```

**Expected Output:**
```text
4
```

**Explanation:** (+5) + (-2) + (+1) = 4.

### Example 2

**Input:**
```text
[111]
```

**Expected Output:**
```text
1
```

**Explanation:** (+1) + (-1) + (+1) = 1.

### Example 3

**Input:**
```text
[886996]
```

**Expected Output:**
```text
0
```

**Explanation:** (+8) + (-8) + (+6) + (-9) + (+9) + (-6) = 0.

## Constraints

- `1 <= n <= 10^9`

## Tags

`math` 

## Asked By Companies

`Amazon` `eBay` `Capital One` `Visa`

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
