# [Q2520] Calculate the Count of the Digits That Divide a Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Math-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q2520` |
| **Level** | Topic Practice |
| **Category** | Math |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

With an integer `num`, output *the number of digits in `num` that divide* `num`.

An integer `val` divides `nums` if `nums % val == 0`.

**Example 1:**

```
Input: num = 7
Output: 1
Explanation: 7 divides itself, hence the answer is 1.
```

**Example 2:**

```
Input: num = 121
Output: 2
Explanation: 121 is divisible by 1, but not 2. Since 1 occurs twice as a digit, we return 2.
```

**Example 3:**

```
Input: num = 1248
Output: 4
Explanation: 1248 is divisible by all of its digits, hence the answer is 4.
```

**Constraints:**

* `1 <= num <= 10^9`
* `num` does not contain `0` as one of its digits.

## Input Format

Single line: JSON array of all arguments, e.g. [arg1, arg2, ...]

## Output Format

Single line: JSON-serialised return value

## Examples

### Example 1

**Input:**
```text
[7]
```

**Expected Output:**
```text
1
```

**Explanation:** 7 divides itself, hence the answer is 1.

### Example 2

**Input:**
```text
[121]
```

**Expected Output:**
```text
2
```

**Explanation:** 121 is divisible by 1, but not 2. Since 1 occurs twice as a digit, we return 2.

### Example 3

**Input:**
```text
[1248]
```

**Expected Output:**
```text
4
```

**Explanation:** 1248 is divisible by all of its digits, hence the answer is 4.

## Constraints

- `1 <= num <= 10^9`
- `num does not contain 0 as one of its digits.`

## Tags

`math` 

## Asked By Companies

`Amazon` `Google` `TCS`

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
