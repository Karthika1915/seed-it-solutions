# [Q1480] Running Sum of 1d Array Problem

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green?style=flat-square) ![Category](https://img.shields.io/badge/Category-Arrays-blue?style=flat-square) ![Track](https://img.shields.io/badge/Track-LCD-6366f1?style=flat-square) ![Platform](https://img.shields.io/badge/Platform-SEED--IT-4f46e5?style=flat-square)

| Field | Value |
| :--- | :--- |
| **Question ID** | `Q1480` |
| **Level** | Topic Practice |
| **Category** | Arrays |
| **Difficulty** | Easy |
| **QB Track** | `LCD` |
| **Limits** | 2000 ms / 256 MB |

## Problem Statement

With an array `nums`. We define a running sum of an array as `runningSum[i] = sum(nums[0]…nums[i])`.

Output the running sum of `nums`.

**Example 1:**

```
Input: nums = [1,2,3,4]
Output: [1,3,6,10]
Explanation: Running sum is obtained as follows: [1, 1+2, 1+2+3, 1+2+3+4].
```

**Example 2:**

```
Input: nums = [1,1,1,1,1]
Output: [1,2,3,4,5]
Explanation: Running sum is obtained as follows: [1, 1+1, 1+1+1, 1+1+1+1, 1+1+1+1+1].
```

**Example 3:**

```
Input: nums = [3,1,2,10,1]
Output: [3,4,6,16,17]
```

**Constraints:**

* `1 <= nums.length <= 1000`
* `-10^6 <= nums[i] <= 10^6`

## Input Format

Single line: JSON array of all arguments, e.g. [arg1, arg2, ...]

## Output Format

Single line: JSON-serialised return value

## Examples

### Example 1

**Input:**
```text
[[1,2,3,4]]
```

**Expected Output:**
```text
[1,3,6,10]
```

**Explanation:** Running sum is obtained as follows: [1, 1+2, 1+2+3, 1+2+3+4].

### Example 2

**Input:**
```text
[[1,1,1,1,1]]
```

**Expected Output:**
```text
[1,2,3,4,5]
```

**Explanation:** Running sum is obtained as follows: [1, 1+1, 1+1+1, 1+1+1+1, 1+1+1+1+1].

### Example 3

**Input:**
```text
[[3,1,2,10,1]]
```

**Expected Output:**
```text
[3,4,6,16,17]
```

**Explanation:** Each output element is the sum of all input elements from the first element through the corresponding position.

## Constraints

- `1 <= nums.length <= 1000`
- `-10^6 <= nums[i] <= 10^6`

## Target Complexity

- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(1) auxiliary space`

## Tags

`array` `prefix-sum` 

## Asked By Companies

`Amazon` `Google` `Meta` `Microsoft` `Bloomberg` `Adobe` `TCS` `Accenture` `Epam Systems`

---
*Solved on [SEED-IT Platform](https://seed-it.com).*
