# Pattern 5: First Unique / Most Frequent

Keep a count, and also keep the order or the rank. First unique means the count is 1 and this value appeared before the other uniques. Most frequent, kth largest, and a running median mean the count or the rank has to stay ordered, usually with a heap, a bucket, or two heaps.

The **Status** column is clickable. It opens the problem.

| Badge | Meaning |
| :--- | :--- |
| ![Completed](https://img.shields.io/badge/Completed-2da44e) | Solved. Green is the positive case. |
| ![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a) | Not solved yet. Red is the negative case. |
| ![Revision](https://img.shields.io/badge/Revision-d4a017) | Solved once, and it needs another pass. |

Every row starts as **Not Completed**. GitHub does not store a click in this file. When you finish a problem, replace the red badge with the green one. When you need to revise it, use the yellow badge. Keep the link on the badge.

| # | Problem | Platform | Difficulty | Key Idea | Status |
| ---: | :--- | :--- | :--- | :--- | :--- |
| 1 | [First Unique Character in String](https://leetcode.com/problems/first-unique-character-in-a-string/) | LeetCode 387 | Easy | Freq + order | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/first-unique-character-in-a-string/) |
| 2 | [First Unique Number](https://leetcode.com/problems/first-unique-number/) | LeetCode 1429 | Medium | DLL + HashMap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/first-unique-number/) |
| 3 | [Kth Distinct String in Array](https://leetcode.com/problems/kth-distinct-string-in-an-array/) | LeetCode 2053 | Easy | Freq + order | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/kth-distinct-string-in-an-array/) |
| 4 | [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | LeetCode 347 | Medium | Bucket sort or heap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/top-k-frequent-elements/) |
| 5 | [Top K Frequent Words](https://leetcode.com/problems/top-k-frequent-words/) | LeetCode 692 | Medium | Freq + trie or heap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/top-k-frequent-words/) |
| 6 | [Kth Largest Element](https://leetcode.com/problems/kth-largest-element-in-an-array/) | LeetCode 215 | Medium | Quickselect or heap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/kth-largest-element-in-an-array/) |
| 7 | [K Closest Points](https://leetcode.com/problems/k-closest-points-to-origin/) | LeetCode 973 | Medium | Partial sort or heap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/k-closest-points-to-origin/) |
| 8 | [Kth Smallest Element in Sorted Matrix](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/) | LeetCode 378 | Medium | Binary search or heap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/) |
| 9 | [Kth Smallest in BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | LeetCode 230 | Medium | Inorder traversal | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) |
| 10 | [Kth Missing Positive](https://leetcode.com/problems/kth-missing-positive-number/) | LeetCode 1539 | Easy / Medium | Binary search | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/kth-missing-positive-number/) |
| 11 | [Median of Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) | LeetCode 295 | Hard | Two heaps | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/find-median-from-data-stream/) |
| 12 | [Sliding Window Median](https://leetcode.com/problems/sliding-window-median/) | LeetCode 480 | Hard | Two multisets | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/sliding-window-median/) |
| 13 | [Find Median from Data Stream](https://www.geeksforgeeks.org/problems/find-median-in-a-stream-1587115620/1) | GFG | Hard | Heaps | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://www.geeksforgeeks.org/problems/find-median-in-a-stream-1587115620/1) |
| 14 | [Maximum Average Pass Ratio](https://leetcode.com/problems/maximum-average-pass-ratio/) | LeetCode 1792 | Medium | Greedy + heap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/maximum-average-pass-ratio/) |
| 15 | [Find K Pairs with Smallest Sums](https://leetcode.com/problems/find-k-pairs-with-smallest-sums/) | LeetCode 373 | Medium | Min-heap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/find-k-pairs-with-smallest-sums/) |
| 16 | [Rearrange String k Distance Apart](https://leetcode.com/problems/rearrange-string-k-distance-apart/) | LeetCode 358 | Medium | Freq + heap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/rearrange-string-k-distance-apart/) |
| 17 | [Least Number of Unique Integers After K Removals](https://leetcode.com/problems/least-number-of-unique-integers-after-k-removals/) | LeetCode 1481 | Medium | Freq + greedy | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/least-number-of-unique-integers-after-k-removals/) |
| 18 | [Most Profitable Path in Tree](https://leetcode.com/problems/most-profitable-path-in-a-tree/) | LeetCode 2467 | Medium | DFS + tracking | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/most-profitable-path-in-a-tree/) |
| 19 | [Most Stones Removed With Same Row/Col](https://leetcode.com/problems/most-stones-removed-with-same-row-or-column/) | LeetCode 947 | Medium | Union-Find | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/most-stones-removed-with-same-row-or-column/) |
| 20 | [Maximum Frequency After Operations](https://www.geeksforgeeks.org/search/?q=maximum%20frequency%20after%20operations) | GFG | Hard | Freq manipulation | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://www.geeksforgeeks.org/search/?q=maximum%20frequency%20after%20operations) |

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
