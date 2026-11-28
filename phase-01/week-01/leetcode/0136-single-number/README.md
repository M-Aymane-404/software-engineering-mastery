# LeetCode 136 — Single Number

## Problem Information

- **Difficulty:** Easy
- **Topic:** Bit Manipulation, Arrays
- **Language:** Java
- **Status:** Accepted — 61/61 test cases passed
- **Learning phase:** Phase 01 — Week 01 — Day 03
- **LeetCode:** https://leetcode.com/problems/single-number/

## 1. Problem Description

Given a non-empty array of integers `nums`, every element appears exactly twice except for one element that appears only once.

The goal is to find and return that unique element.

The solution must run in **O(n) time** and use **O(1) extra space**.

### Example

**Input:**
```text
nums = [4, 1, 2, 1, 2]
```

**Output:**
```text
4
```

## 2. Approach — Bitwise XOR

The solution uses the XOR (`^`) operator.

Important properties:

- `a ^ a = 0` — two identical values cancel each other.
- `a ^ 0 = a` — XOR with zero leaves a value unchanged.
- XOR is commutative and associative, so the order of the elements does not matter.

### Algorithm

1. Initialize a variable `result` to `0`.
2. Traverse the array using one loop.
3. Apply XOR between `result` and each array element.
4. Return `result`.

All duplicated values cancel each other, leaving the unique value.

### Example Walkthrough

For `nums = [5, 3, 5, 7, 3]`:

| Step | Operation | Result |
|---|---|---|
| Initial | `result = 0` | 0 |
| 1 | `0 ^ 5` | 5 |
| 2 | `5 ^ 3` | 6 |
| 3 | `6 ^ 5` | 3 |
| 4 | `3 ^ 7` | 4 |
| 5 | `4 ^ 3` | 7 |

**Final result: 7**

## 3. Implementation

The accepted Java implementation is available in `Solution.java`.

## 4. Complexity Analysis

**Time Complexity: O(n)**

The algorithm traverses the input array once. The number of operations grows linearly with the number of elements.

**Auxiliary Space Complexity: O(1)**

The algorithm uses a fixed number of additional variables, regardless of the input size.

## 5. Learning Notes

- Learned how XOR can cancel duplicate values without sorting the array.
- Practiced the use of a single loop to accumulate an XOR result.
- Understood why XOR is suitable for this problem, unlike AND or OR.
- Reviewed the differences between O(n) time complexity and O(1) auxiliary space complexity.
- Solved the problem with progressive hints and explanations.

## 6. Final Result

- **Submission:** Accepted
- **Test cases:** 61/61 passed
- **Runtime observed:** 1 ms
- **Assistance level:** Guided solution
- **Next objective:** Solve a similar bit-manipulation problem independently, without hints.