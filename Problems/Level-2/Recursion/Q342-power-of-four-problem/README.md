# [Q342] Power of Four Problem

![Level](https://img.shields.io/badge/Level-2-0f766e?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Recursion-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q342` |
| **Level** | Level 2 |
| **Category** | Recursion |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

With an integer `n`, output *`true` if it is a power of four. Otherwise, output `false`*.

An integer `n` is a power of four, if there exists an integer `x` such that `n == 4^x`.

**Example 1:**

```
Input: n = 16
Output: true
```

**Example 2:**

```
Input: n = 5
Output: false
```

**Example 3:**

```
Input: n = 1
Output: true
```

**Constraints:**

* `-2^31 <= n <= 2^31 - 1`

**Follow up:** Could you solve it without loops/recursion?

## Input Format

Single line: JSON array of all arguments, e.g. [arg1, arg2, ...]

## Output Format

Single line: JSON-serialised return value

## Examples

### Example 1

**Input:**
```text
[16]
```

**Expected Output:**
```text
true
```

### Example 2

**Input:**
```text
[5]
```

**Expected Output:**
```text
false
```

### Example 3

**Input:**
```text
[1]
```

**Expected Output:**
```text
true
```

## Constraints

- `-2^31 <= n <= 2^31 - 1`

## Target Complexity

- **Time Complexity:** `O(1)`
- **Space Complexity:** `O(1)`

## Tags

`math` `bit-manipulation` `recursion` 

## Asked By Companies

`Amazon` `Google` `Meta` `Microsoft` `Bloomberg` `Two Sigma` `Qualcomm` `Wix`

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
