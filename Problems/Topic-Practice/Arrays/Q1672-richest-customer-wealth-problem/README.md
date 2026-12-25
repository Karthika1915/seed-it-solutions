# [Q1672] Richest Customer Wealth Problem

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Arrays-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q1672` |
| **Level** | Topic Practice |
| **Category** | Arrays |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

You receive an `m x n` integer grid `accounts` where `accounts[i][j]` is the amount of money the `i​​​​​​​​​​​th​​​​` customer has in the `j​​​​​​​​​​​th`​​​​ bank. Output *the **wealth** that the richest customer has.*

A customer's **wealth** is the amount of money they have in all their bank accounts. The richest customer is the customer that has the largest **wealth**.

**Example 1:**

```
Input: accounts = [[1,2,3],[3,2,1]]
Output: 6
Explanation:
1st customer has wealth = 1 + 2 + 3 = 6
2nd customer has wealth = 3 + 2 + 1 = 6
Both customers are considered the richest with a wealth of 6 each, so return 6.
```

**Example 2:**

```
Input: accounts = [[1,5],[7,3],[3,5]]
Output: 10
Explanation: 
1st customer has wealth = 6
2nd customer has wealth = 10 
3rd customer has wealth = 8
The 2nd customer is the richest with a wealth of 10.
```

**Example 3:**

```
Input: accounts = [[2,8,7],[7,1,3],[1,9,5]]
Output: 17
```

**Constraints:**

* `m == accounts.length`
* `n == accounts[i].length`
* `1 <= m, n <= 50`
* `1 <= accounts[i][j] <= 100`

## Input Format

Single line: JSON array of all arguments, e.g. [arg1, arg2, ...]

## Output Format

Single line: JSON-serialised return value

## Examples

### Example 1

**Input:**
```text
[[[1,2,3],[3,2,1]]]
```

**Expected Output:**
```text
6
```

### Example 2

**Input:**
```text
[[[1,5],[7,3],[3,5]]]
```

**Expected Output:**
```text
10
```

### Example 3

**Input:**
```text
[[[2,8,7],[7,1,3],[1,9,5]]]
```

**Expected Output:**
```text
17
```

## Constraints

- `1 <= input.length <= 10^4`
- `1 <= elements <= 10^4`
- `Time complexity must be optimized to run within execution limits.`

## Tags

`array` `matrix` 

## Asked By Companies

`Amazon` `Google` `Meta` `Microsoft` `Bloomberg` `Accenture`

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
