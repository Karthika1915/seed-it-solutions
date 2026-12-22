# [Q1281] Subtract the Product and Sum of Digits of an Integer Problem

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Math-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q1281` |
| **Level** | Topic Practice |
| **Category** | Math |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

With an integer number `n`, output the difference between the product of its digits and the sum of its digits.

**Example 1:**

```
Input: n = 234
Output: 15 
Explanation: 
Product of digits = 2 * 3 * 4 = 24 
Sum of digits = 2 + 3 + 4 = 9 
Result = 24 - 9 = 15
```

**Example 2:**

```
Input: n = 4421
Output: 21
Explanation: 
Product of digits = 4 * 4 * 2 * 1 = 32 
Sum of digits = 4 + 4 + 2 + 1 = 11 
Result = 32 - 11 = 21
```

**Constraints:**

* `1 <= n <= 10^5`

## Input Format

Single line: JSON array of all arguments, e.g. [arg1, arg2, ...]

## Output Format

Single line: JSON-serialised return value

## Examples

### Example 1

**Input:**
```text
[234]
```

**Expected Output:**
```text
15
```

**Explanation:** Product of digits = 2 * 3 * 4 = 24 
Sum of digits = 2 + 3 + 4 = 9 
Result = 24 - 9 = 15

### Example 2

**Input:**
```text
[4421]
```

**Expected Output:**
```text
21
```

**Explanation:** Product of digits = 4 * 4 * 2 * 1 = 32 
Sum of digits = 4 + 4 + 2 + 1 = 11 
Result = 32 - 11 = 21

## Constraints

- `1 <= n <= 10^5`

## Target Complexity

- **Time Complexity:** `O(logn)`
- **Space Complexity:** `O(1)`

## Tags

`math` 

## Asked By Companies

`Amazon` `Google` `Meta` `Microsoft` `Bloomberg` `TCS` `Quora`

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
