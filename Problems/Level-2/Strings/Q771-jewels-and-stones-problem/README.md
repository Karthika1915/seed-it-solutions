# [Q771] Jewels and Stones Problem

![Level](https://img.shields.io/badge/Level-2-0f766e?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Strings-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q771` |
| **Level** | Level 2 |
| **Category** | Strings |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

You're given strings `jewels` representing the types of stones that are jewels, and `stones` representing the stones you have. Each character in `stones` is a type of stone you have. You want to know how many of the stones you have are also jewels.

Letters are case sensitive, so `"a"` is considered a different type of stone from `"A"`.

**Example 1:**

```
Input: jewels = "aA", stones = "aAAbbbb"
Output: 3
```

**Example 2:**

```
Input: jewels = "z", stones = "ZZ"
Output: 0
```

**Constraints:**

* `1 <= jewels.length, stones.length <= 50`
* `jewels` and `stones` consist of only English letters.
* All the characters of `jewels` are **unique**.

## Input Format

Single line: JSON array of all arguments, e.g. [arg1, arg2, ...]

## Output Format

Single line: JSON-serialised return value

## Examples

### Example 1

**Input:**
```text
["aA","aAAbbbb"]
```

**Expected Output:**
```text
3
```

### Example 2

**Input:**
```text
["z","ZZ"]
```

**Expected Output:**
```text
0
```

## Constraints

- `1 <= jewels.length, stones.length <= 50`
- `jewels and stones consist of only English letters.`
- `All the characters of jewels are unique.`

## Notes

- Character matching is case-sensitive.
- Each character in stones is counted independently.
- The suite covers zero matches, all matches, repetition, case sensitivity, ordering, and maximum-length inputs.

## Target Complexity

- **Time Complexity:** `O(j + s)`
- **Space Complexity:** `O(j)`

## Tags

`hash-table` `string` `set` 

## Asked By Companies

`Amazon` `Google` `Meta` `Microsoft` `Bloomberg` `Apple` `Adobe` `Yandex`

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
