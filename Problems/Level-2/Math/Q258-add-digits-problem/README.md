# [Q258] Add Digits Problem

![Level](https://img.shields.io/badge/Level-2-0f766e?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Math-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q258` |
| **Level** | Level 2 |
| **Category** | Math |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

With an integer `num`, repeatedly add all its digits until the result has only one digit, and output it.

**Example 1:**

```
Input: num = 38
Output: 2
Explanation: The process is
38 --> 3 + 8 --> 11
11 --> 1 + 1 --> 2 
Since 2 has only one digit, return it.
```

**Example 2:**

```
Input: num = 0
Output: 0
```

**Constraints:**

* `0 <= num <= 2^31 - 1`

**Follow up:** Could you do it without any loop/recursion in `O(1)` runtime?

## Input Format

Single line: JSON array of all arguments, e.g. [arg1, arg2, ...]

## Output Format

Single line: JSON-serialised return value

## Examples

### Example 1

**Input:**
```text
[38]
```

**Expected Output:**
```text
2
```

**Explanation:** The process is
38 --> 3 + 8 --> 11
11 --> 1 + 1 --> 2 
Since 2 has only one digit, return it.

### Example 2

**Input:**
```text
[0]
```

**Expected Output:**
```text
0
```

## Constraints

- `0 <= num <= 2^31 - 1`

## Target Complexity

- **Time Complexity:** `o(1)`
- **Space Complexity:** `o(1)`

## Tags

`math` `simulation` `number-theory` 

## Asked By Companies

`Amazon` `Google` `Meta` `Microsoft` `Bloomberg` `Uber` `Adobe` `Zoho` `TCS` `Infosys` `American Express` `Visa` `Pega`

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
