# Pattern 6: Subarray Sum with HashMap (Prefix Sum + HashMap)

Turn the subarray question into a prefix. Store prefixes you have already seen. The complement of the current prefix is the start of a valid subarray.

The **Status** column is clickable. It opens the problem.

| Badge | Meaning |
| :--- | :--- |
| ![Completed](https://img.shields.io/badge/Completed-2da44e) | Solved. Green is the positive case. |
| ![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a) | Not solved yet. Red is the negative case. |
| ![Revision](https://img.shields.io/badge/Revision-d4a017) | Solved once, and it needs another pass. |

Every row starts as **Not Completed**. GitHub does not store a click in this file. When you finish a problem, replace the red badge with the green one. When you need to revise it, use the yellow badge. Keep the link on the badge.

| # | Problem | Platform | Difficulty | Key Idea | Status |
| ---: | :--- | :--- | :--- | :--- | :--- |

| 1 | [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) | LeetCode 560 | Medium | Prefix sum map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/subarray-sum-equals-k/) |
| 2 | [Contiguous Array](https://leetcode.com/problems/contiguous-array/) | LeetCode 525 | Medium | 0 as -1, then prefix sum | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/contiguous-array/) |
| 3 | [Longest Subarray Equal 0 and 1](https://www.geeksforgeeks.org/problems/largest-subarray-of-0s-and-1s/1) | GFG | Medium | Same as above | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://www.geeksforgeeks.org/problems/largest-subarray-of-0s-and-1s/1) |
| 4 | [Longest Turbulent Subarray](https://leetcode.com/problems/longest-turbulent-subarray/) | LeetCode 978 | Medium | State tracking | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/longest-turbulent-subarray/) |
| 5 | [Maximum Size Subarray Sum Equals K](https://leetcode.com/problems/maximum-size-subarray-sum-equals-k/) | LeetCode 325 | Medium | First occurrence map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/maximum-size-subarray-sum-equals-k/) |
| 6 | [Subarray Sums Divisible by K](https://leetcode.com/problems/subarray-sums-divisible-by-k/) | LeetCode 974 | Medium | Modulo prefix | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/subarray-sums-divisible-by-k/) |
| 7 | [Make Sum Divisible by P](https://leetcode.com/problems/make-sum-divisible-by-p/) | LeetCode 1590 | Medium | Modulo complement | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/make-sum-divisible-by-p/) |
| 8 | [Continuous Subarray Sum](https://leetcode.com/problems/continuous-subarray-sum/) | LeetCode 523 | Medium | Modulo + index map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/continuous-subarray-sum/) |
| 9 | [Find Longest Awesome Substring](https://leetcode.com/problems/find-longest-awesome-substring/) | LeetCode 1542 | Hard | Bitmask prefix | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/find-longest-awesome-substring/) |
| 10 | [Substrings That Begin and End With Same Letter](https://leetcode.com/problems/substrings-that-begin-and-end-with-the-same-letter/) | LeetCode 2083 | Medium | Freq-based count | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/substrings-that-begin-and-end-with-the-same-letter/) |
| 11 | [Number of Divisible Triplet Sums](https://codeforces.com/problemset) | Codeforces | Hard | Pair-sum map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://codeforces.com/problemset) |
| 12 | [Max Sum of Rectangle No Larger Than K](https://leetcode.com/problems/max-sum-of-rectangle-no-larger-than-k/) | LeetCode 363 | Hard | 2D prefix + BST | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/max-sum-of-rectangle-no-larger-than-k/) |
| 13 | [Number of Submatrices That Sum to Target](https://leetcode.com/problems/number-of-submatrices-that-sum-to-target/) | LeetCode 1074 | Hard | 2D prefix + HashMap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/number-of-submatrices-that-sum-to-target/) |
| 14 | [Count Number of Nice Subarrays](https://leetcode.com/problems/count-number-of-nice-subarrays/) | LeetCode 1248 | Medium | Odd-count prefix | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/count-number-of-nice-subarrays/) |
| 15 | [Find Pivot Index](https://leetcode.com/problems/find-pivot-index/) | LeetCode 724 | Easy | Prefix sum | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/find-pivot-index/) |
| 16 | [Range Sum Query Immutable](https://leetcode.com/problems/range-sum-query-immutable/) | LeetCode 303 | Easy | Prefix sum array | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/range-sum-query-immutable/) |
| 17 | [Range Sum Query 2D](https://leetcode.com/problems/range-sum-query-2d-immutable/) | LeetCode 304 | Medium | 2D prefix | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/range-sum-query-2d-immutable/) |
| 18 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | LeetCode 238 | Medium | Prefix + suffix | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/product-of-array-except-self/) |
| 19 | [Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) | LeetCode 209 | Medium | Sliding window | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/minimum-size-subarray-sum/) |
| 20 | [Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/) | LeetCode 862 | Hard | Monotonic deque | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/) |

## Badge swap

Not completed, the starting state:

```markdown
[![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](PROBLEM_URL)
```

Completed, green:

```markdown
[![Completed](https://img.shields.io/badge/Completed-2da44e)](PROBLEM_URL)
```

Revision, yellow:

```markdown
[![Revision](https://img.shields.io/badge/Revision-d4a017)](PROBLEM_URL)
```

