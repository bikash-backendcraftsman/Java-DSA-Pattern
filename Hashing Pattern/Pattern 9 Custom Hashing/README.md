# Pattern 9: Custom Hashing (Structs/Objects)

The map is the design. Keys are ids, paths, times, or coordinates. The operations are the public methods, and each one has a cost you can name.

The **Status** column is clickable. It opens the problem.

| Badge | Meaning |
| :--- | :--- |
| ![Completed](https://img.shields.io/badge/Completed-2da44e) | Solved. Green is the positive case. |
| ![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a) | Not solved yet. Red is the negative case. |
| ![Revision](https://img.shields.io/badge/Revision-d4a017) | Solved once, and it needs another pass. |

Every row starts as **Not Completed**. GitHub does not store a click in this file. When you finish a problem, replace the red badge with the green one. When you need to revise it, use the yellow badge. Keep the link on the badge.

| # | Problem | Platform | Difficulty | Key Idea | Status |
| ---: | :--- | :--- | :--- | :--- | :--- |

| 1 | [Design HashMap](https://leetcode.com/problems/design-hashmap/) | LeetCode 706 | Easy | Array of buckets | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-hashmap/) |
| 2 | [Design HashSet](https://leetcode.com/problems/design-hashset/) | LeetCode 705 | Easy | Same | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-hashset/) |
| 3 | [My Calendar I](https://leetcode.com/problems/my-calendar-i/) | LeetCode 729 | Medium | Interval map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/my-calendar-i/) |
| 4 | [My Calendar II](https://leetcode.com/problems/my-calendar-ii/) | LeetCode 731 | Medium | Overlap tracking | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/my-calendar-ii/) |
| 5 | [My Calendar III](https://leetcode.com/problems/my-calendar-iii/) | LeetCode 732 | Hard | Sweep-line map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/my-calendar-iii/) |
| 6 | [Design Twitter](https://leetcode.com/problems/design-twitter/) | LeetCode 355 | Medium | User to tweets map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-twitter/) |
| 7 | [Design Phone Directory](https://leetcode.com/problems/design-phone-directory/) | LeetCode 379 | Medium | Available set | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-phone-directory/) |
| 8 | [Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1/) | LeetCode 380 | Medium | Array + HashMap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/insert-delete-getrandom-o1/) |
| 9 | [Insert Delete GetRandom O(1) Duplicates](https://leetcode.com/problems/insert-delete-getrandom-o1-duplicates-allowed/) | LeetCode 381 | Hard | Map of sets | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/insert-delete-getrandom-o1-duplicates-allowed/) |
| 10 | [All O(1) Data Structure](https://leetcode.com/problems/all-oone-data-structure/) | LeetCode 432 | Hard | DLL + bucket map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/all-oone-data-structure/) |
| 11 | [Design Search Autocomplete](https://leetcode.com/problems/design-search-autocomplete-system/) | LeetCode 642 | Hard | Trie + freq | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-search-autocomplete-system/) |
| 12 | [Design In-Memory File System](https://leetcode.com/problems/design-in-memory-file-system/) | LeetCode 588 | Hard | Nested map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-in-memory-file-system/) |
| 13 | [Design Log Storage System](https://leetcode.com/problems/design-log-storage-system/) | LeetCode 635 | Medium | Granularity map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-log-storage-system/) |
| 14 | [Design SQL](https://leetcode.com/problems/design-sql/) | LeetCode 2408 | Medium | Table to rows map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-sql/) |
| 15 | [Design Spreadsheet](https://leetcode.com/problems/design-spreadsheet/) | LeetCode | Medium | Coordinate map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-spreadsheet/) |
| 16 | [Design an ATM](https://leetcode.com/problems/design-an-atm-machine/) | LeetCode 2241 | Medium | Denomination map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-an-atm-machine/) |
| 17 | [Design a Todo List](https://leetcode.com/problems/design-a-todo-list/) | LeetCode 2590 | Medium | User to tasks map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-a-todo-list/) |
| 18 | [Design a Food Rating System](https://leetcode.com/problems/design-a-food-rating-system/) | LeetCode 2353 | Medium | Cuisine to set map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-a-food-rating-system/) |
| 19 | [Design a Number Container System](https://leetcode.com/problems/design-a-number-container-system/) | LeetCode 2349 | Medium | Number to index map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-a-number-container-system/) |
| 20 | [Design Most Recently Used Queue](https://leetcode.com/problems/design-most-recently-used-queue/) | LeetCode 1756 | Medium | Bucket map or BIT | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-most-recently-used-queue/) |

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

