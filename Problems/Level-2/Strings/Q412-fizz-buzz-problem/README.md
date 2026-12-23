# [Q412] Fizz Buzz Problem

![Level](https://img.shields.io/badge/Level-2-0f766e?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Strings-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q412` |
| **Level** | Level 2 |
| **Category** | Strings |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

With an integer `n`, output *a string array* `answer` *(**1-indexed**) where*:

* `answer[i] == "FizzBuzz"` if `i` is divisible by `3` and `5`.
* `answer[i] == "Fizz"` if `i` is divisible by `3`.
* `answer[i] == "Buzz"` if `i` is divisible by `5`.
* `answer[i] == i` (as a string) if none of the above conditions are true.

**Example 1:**

```
Input: n = 3
Output: ["1","2","Fizz"]
```

**Example 2:**

```
Input: n = 5
Output: ["1","2","Fizz","4","Buzz"]
```

**Example 3:**

```
Input: n = 15
Output: ["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"]
```

**Constraints:**

* `1 <= n <= 10^4`

## Input Format

Single line: JSON array of all arguments, e.g. [arg1, arg2, ...]

## Output Format

Single line: JSON-serialised return value

## Examples

### Example 1

**Input:**
```text
[3]
```

**Expected Output:**
```text
["1","2","Fizz"]
```

**Explanation:** 1 and 2 are not divisible by 3 or 5, while 3 is divisible by 3.

### Example 2

**Input:**
```text
[5]
```

**Expected Output:**
```text
["1","2","Fizz","4","Buzz"]
```

**Explanation:** 3 is divisible by 3, 5 is divisible by 5, and the other values are neither.

### Example 3

**Input:**
```text
[15]
```

**Expected Output:**
```text
["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"]
```

**Explanation:** 15 is divisible by both 3 and 5, so the last element is FizzBuzz.

## Constraints

- `1 <= n <= 10^4`

## Notes

- Check divisibility by 15 before divisibility by 3 or 5 so multiples of both are labeled FizzBuzz.

## Target Complexity

- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(n) for the returned array; O(1) auxiliary space.`

## Tags

`math` `string` `simulation` 

## Asked By Companies

`Amazon` `Google` `Meta` `Microsoft` `Bloomberg` `Apple` `Uber` `Goldman Sachs` `Oracle` `LinkedIn` `Cisco` `PayPal` `Citadel` `JPMorgan Chase` `Nvidia` *+8 more*

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
