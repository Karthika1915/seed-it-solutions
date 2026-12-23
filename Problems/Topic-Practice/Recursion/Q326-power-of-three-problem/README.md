# [Q326] Power of Three Problem

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Recursion-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q326` |
| **Level** | Topic Practice |
| **Category** | Recursion |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

With an integer `n`, output *`true` if it is a power of three. Otherwise, output `false`*.

An integer `n` is a power of three, if there exists an integer `x` such that `n == 3^x`.

**Example 1:**

```
Input: n = 27
Output: true
Explanation: 27 = 3^3
```

**Example 2:**

```
Input: n = 0
Output: false
Explanation: There is no x where 3^x = 0.
```

**Example 3:**

```
Input: n = -1
Output: false
Explanation: There is no x where 3^x = (-1).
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
[27]
```

**Expected Output:**
```text
true
```

**Explanation:** 27 = 3^3.

### Example 2

**Input:**
```text
[0]
```

**Expected Output:**
```text
false
```

**Explanation:** There is no integer x for which 3^x equals 0.

### Example 3

**Input:**
```text
[-1]
```

**Expected Output:**
```text
false
```

**Explanation:** Every integer power of three is positive, so -1 is not a power of three.

## Constraints

- `-2^31 <= n <= 2^31 - 1`

## Notes

- For this 32-bit signed integer range, 1162261467 (3^19) is the largest power of three representable. Any positive power of three must divide this value.

## Target Complexity

- **Time Complexity:** `O(1)`
- **Space Complexity:** `O(1)`

## Tags

`math` `recursion` 

## Asked By Companies

`Amazon` `Google` `Meta` `Microsoft` `Bloomberg` `Goldman Sachs`

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
