# Pattern 4: Grouping / Categorization

Put items that belong together under one key. The key can be a sorted word, a shift pattern, a group size, an email, or a parent in a union-find set. Once the groups exist, the question is about a group, not about a single scan.

The **Status** column is clickable. It opens the problem.

| Badge | Meaning |
| :--- | :--- |
| ![Completed](https://img.shields.io/badge/Completed-2da44e) | Solved. Green is the positive case. |
| ![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a) | Not solved yet. Red is the negative case. |
| ![Revision](https://img.shields.io/badge/Revision-d4a017) | Solved once, and it needs another pass. |

Every row starts as **Not Completed**. GitHub does not store a click in this file. When you finish a problem, replace the red badge with the green one. When you need to revise it, use the yellow badge. Keep the link on the badge.

| # | Problem | Platform | Difficulty | Key Idea | Status |
| ---: | :--- | :--- | :--- | :--- | :--- |
| 1 | [Group Anagrams](https://leetcode.com/problems/group-anagrams/) | LeetCode 49 | Medium | Sorted key or char-count key | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/group-anagrams/) |
| 2 | [Group Shifted Strings](https://leetcode.com/problems/group-shifted-strings/) | LeetCode 249 | Medium | Shift pattern as key | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/group-shifted-strings/) |
| 3 | [Group People by Group Size](https://leetcode.com/problems/group-the-people-given-the-group-size-they-belong-to/) | LeetCode 1282 | Medium | Size-bucket grouping | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/group-the-people-given-the-group-size-they-belong-to/) |
| 4 | [Group Employees by Experience](https://www.geeksforgeeks.org/search/?q=group%20employees%20by%20experience) | GFG | Easy | Bucket grouping | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://www.geeksforgeeks.org/search/?q=group%20employees%20by%20experience) |
| 5 | [Find Anagram Mappings](https://leetcode.com/problems/find-anagram-mappings/) | LeetCode 760 | Easy | Value-to-indices map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/find-anagram-mappings/) |
| 6 | [Sort Items by Groups Respecting Dependencies](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/) | LeetCode 1203 | Hard | Topo sort + grouping | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/) |
| 7 | [Alien Dictionary](https://leetcode.com/problems/alien-dictionary/) | LeetCode 269 | Hard | Order grouping | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/alien-dictionary/) |
| 8 | [Verifying Alien Dictionary](https://leetcode.com/problems/verifying-an-alien-dictionary/) | LeetCode 953 | Easy | Custom order map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/verifying-an-alien-dictionary/) |
| 9 | [Partition Labels](https://leetcode.com/problems/partition-labels/) | LeetCode 763 | Medium | Last occurrence map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/partition-labels/) |
| 10 | [Reorganize String](https://leetcode.com/problems/reorganize-string/) | LeetCode 767 | Medium | Freq + max-heap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/reorganize-string/) |
| 11 | [Task Scheduler](https://leetcode.com/problems/task-scheduler/) | LeetCode 621 | Medium | Freq + greedy | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/task-scheduler/) |
| 12 | [Group Consecutive Numbers](https://www.geeksforgeeks.org/search/?q=group%20consecutive%20numbers) | GFG | Medium | Run-length encoding | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://www.geeksforgeeks.org/search/?q=group%20consecutive%20numbers) |
| 13 | [Sentence Similarity II](https://leetcode.com/problems/sentence-similarity-ii/) | LeetCode 737 | Medium | Union-Find or DFS grouping | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/sentence-similarity-ii/) |
| 14 | [Accounts Merge](https://leetcode.com/problems/accounts-merge/) | LeetCode 721 | Medium | Email graph grouping | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/accounts-merge/) |
| 15 | [Merge Triplets to Form Target](https://leetcode.com/problems/merge-triplets-to-form-target-triplet/) | LeetCode 1899 | Medium | Max grouping | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/merge-triplets-to-form-target-triplet/) |
| 16 | [Largest Component Size by Common Factor](https://leetcode.com/problems/largest-component-size-by-common-factor/) | LeetCode 952 | Hard | Union-Find grouping | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/largest-component-size-by-common-factor/) |
| 17 | [Number of Connected Components](https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/) | LeetCode 323 | Medium | Union-Find | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/) |
| 18 | [Categorize Box by Attributes](https://leetcode.com/problems/categorize-box-according-to-criteria/) | LeetCode 2525 | Easy | Conditional grouping | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/categorize-box-according-to-criteria/) |
| 19 | [Divide Array Into Equal Pairs](https://leetcode.com/problems/divide-array-into-equal-pairs/) | LeetCode 2206 | Easy | Freq grouping | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/divide-array-into-equal-pairs/) |
| 20 | [Minimum Rounds to Complete Tasks](https://leetcode.com/problems/minimum-rounds-to-complete-all-tasks/) | LeetCode 2244 | Medium | Freq-based grouping | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/minimum-rounds-to-complete-all-tasks/) |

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
