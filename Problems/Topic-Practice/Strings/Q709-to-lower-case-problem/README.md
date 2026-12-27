# [Q709] To Lower Case Problem

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Strings-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q709` |
| **Level** | Topic Practice |
| **Category** | Strings |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

With a string `s`, output *the string after replacing every uppercase letter with the same lowercase letter*.

**Example 1:**

```
Input: s = "Hello"
Output: "hello"
```

**Example 2:**

```
Input: s = "here"
Output: "here"
```

**Example 3:**

```
Input: s = "LOVELY"
Output: "lovely"
```

**Constraints:**

* `1 <= s.length <= 100`
* `s` is composed of printable ASCII characters.

## Input Format

Single line: JSON array of all arguments, e.g. [arg1, ...]

## Output Format

Single line: JSON-serialised return value

## Examples

### Example 1

**Input:**
```text
["Hello"]
```

**Expected Output:**
```text
"hello"
```

**Explanation:** Each uppercase ASCII letter is replaced by its lowercase counterpart; other characters are preserved.

### Example 2

**Input:**
```text
["here"]
```

**Expected Output:**
```text
"here"
```

**Explanation:** The input contains no uppercase letters, so it remains unchanged.

### Example 3

**Input:**
```text
["LOVELY"]
```

**Expected Output:**
```text
"lovely"
```

**Explanation:** All uppercase letters are converted to lowercase.

## Constraints

- `1 <= s.length <= 100`
- `s is composed of printable ASCII characters.`

## Target Complexity

- **Time Complexity:** `O(n), where n is the string length.`
- **Space Complexity:** `O(n) for the returned string; O(1) auxiliary space beyond the output.`

## Tags

`string` `ascii` `character-processing` 

## Asked By Companies

`Google` `Meta` `Microsoft`

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
