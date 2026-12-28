# [Q1523] Calculate the Count of Odd Numbers in an Interval Range

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Arrays-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q1523` |
| **Level** | Topic Practice |
| **Category** | Arrays |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

With two non-negative integers `low` and `high`. Output the *count of odd numbers between* `low` *and* `high`*(inclusive)*.

**Example 1:**

```

Input: low = 3, high = 7
Output: 3
Explanation: The odd numbers between 3 and 7 are [3,5,7].
```

**Example 2:**

```

Input: low = 8, high = 10
Output: 1
Explanation: The odd numbers between 8 and 10 are [9].
```

**Constraints:**

* `0 <= low <= high <= 10^9`

## Input Format

Single line: JSON array of all arguments, e.g. [arg1, arg2, ...]

## Output Format

Single line: JSON-serialised return value

## Examples

### Example 1

**Input:**
```text
[3,7]
```

**Expected Output:**
```text
3
```

**Explanation:** The odd numbers between 3 and 7 are [3,5,7].

### Example 2

**Input:**
```text
[8,10]
```

**Expected Output:**
```text
1
```

**Explanation:** The odd numbers between 8 and 10 are [9].

## Constraints

- `0 <= low <= high <= 10^9`

## Target Complexity

- **Time Complexity:** `O(1)`
- **Space Complexity:** `O(1)`

## Tags

`math` 

## Asked By Companies

`Amazon` `Google` `Meta` `Microsoft` `TCS` `Accenture`

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
