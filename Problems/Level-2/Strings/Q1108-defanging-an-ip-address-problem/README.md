# [Q1108] Defanging an IP Address Problem

![Level](https://img.shields.io/badge/Level-2-0f766e?style=flat-square) ![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Strings-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q1108` |
| **Level** | Level 2 |
| **Category** | Strings |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

With a valid (IPv4) IP `address`, output a defanged version of that IP address.

A *defanged IP address* replaces every period `"."` with `"[.]"`.

**Example 1:**

```
Input: address = "1.1.1.1"
Output: "1[.]1[.]1[.]1"
```

**Example 2:**

```
Input: address = "255.100.50.0"
Output: "255[.]100[.]50[.]0"
```

**Constraints:**

* The given `address` is a valid IPv4 address.

## Input Format

Single line: JSON array of all arguments, e.g. [arg1, arg2, ...]

## Output Format

Single line: JSON-serialised return value

## Examples

### Example 1

**Input:**
```text
["1.1.1.1"]
```

**Expected Output:**
```text
"1[.]1[.]1[.]1"
```

**Explanation:** Each of the three periods is replaced by the three-character sequence [.] while every digit stays unchanged.

### Example 2

**Input:**
```text
["255.100.50.0"]
```

**Expected Output:**
```text
"255[.]100[.]50[.]0"
```

**Explanation:** The replacement is applied independently to all three periods, including periods next to maximum and zero-valued octets.

## Constraints

- `The given address is a valid IPv4 address.`

## Notes

- A valid IPv4 address contains exactly four decimal octets separated by three periods, with each octet from 0 through 255.
- Only the period characters are replaced; all digits remain unchanged.

## Target Complexity

- **Time Complexity:** `O(n) time`
- **Space Complexity:** `O(n) space for the returned string`

## Tags

`string` `string-manipulation` 

## Asked By Companies

`Amazon` `Google` `Meta` `Microsoft` `Bloomberg` `Zoho` `Robinhood`

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
