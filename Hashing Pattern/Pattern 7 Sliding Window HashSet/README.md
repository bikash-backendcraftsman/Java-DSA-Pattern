# Pattern 7: Sliding Window + HashSet

Grow a window until it breaks the rule, then shrink it until the rule holds. A set or a frequency map tells you what is inside the window.

The **Status** column is clickable. It opens the problem.

| Badge | Meaning |
| :--- | :--- |
| ![Completed](https://img.shields.io/badge/Completed-2da44e) | Solved. Green is the positive case. |
| ![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a) | Not solved yet. Red is the negative case. |
| ![Revision](https://img.shields.io/badge/Revision-d4a017) | Solved once, and it needs another pass. |

Every row starts as **Not Completed**. GitHub does not store a click in this file. When you finish a problem, replace the red badge with the green one. When you need to revise it, use the yellow badge. Keep the link on the badge.

| # | Problem | Platform | Difficulty | Key Idea | Status |
| ---: | :--- | :--- | :--- | :--- | :--- |

| 1 | [Longest Substring Without Repeating](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | LeetCode 3 | Medium | Sliding window + set | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/longest-substring-without-repeating-characters/) |
| 2 | [Permutation in String](https://leetcode.com/problems/permutation-in-string/) | LeetCode 567 | Medium | Fixed window + freq | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/permutation-in-string/) |
| 3 | [Find All Anagrams in String](https://leetcode.com/problems/find-all-anagrams-in-a-string/) | LeetCode 438 | Medium | Sliding freq | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/find-all-anagrams-in-a-string/) |
| 4 | [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) | LeetCode 76 | Hard | Expand-shrink window | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/minimum-window-substring/) |
| 5 | [Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | LeetCode 424 | Medium | Max freq in window | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/longest-repeating-character-replacement/) |
| 6 | [Fruits Into Baskets](https://leetcode.com/problems/fruit-into-baskets/) | LeetCode 904 | Medium | At-most-2 types | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/fruit-into-baskets/) |
| 7 | [Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/) | LeetCode 1004 | Medium | At-most-K zeros | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/max-consecutive-ones-iii/) |
| 8 | [Binary Subarrays With Sum](https://leetcode.com/problems/binary-subarrays-with-sum/) | LeetCode 930 | Medium | AtMost(K) - AtMost(K-1) | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/binary-subarrays-with-sum/) |
| 9 | [Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/) | LeetCode 992 | Hard | Same trick | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/subarrays-with-k-different-integers/) |
| 10 | [Count Number of Nice Subarrays](https://leetcode.com/problems/count-number-of-nice-subarrays/) | LeetCode 1248 | Medium | Odd count window | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/count-number-of-nice-subarrays/) |
| 11 | [Longest K-Unique Characters Substring](https://www.geeksforgeeks.org/problems/longest-k-unique-characters-substring0853/1) | GFG | Medium | Generic sliding | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://www.geeksforgeeks.org/problems/longest-k-unique-characters-substring0853/1) |
| 12 | [Maximum Erasure Value](https://leetcode.com/problems/maximum-erasure-value/) | LeetCode 1695 | Medium | Max sum unique window | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/maximum-erasure-value/) |
| 13 | [Get Equal Substrings Within Budget](https://leetcode.com/problems/get-equal-substrings-within-budget/) | LeetCode 1208 | Medium | Cost-based window | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/get-equal-substrings-within-budget/) |
| 14 | [Maximum Points from Cards](https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/) | LeetCode 1423 | Medium | Complement window | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/) |
| 15 | [Count Complete Substrings](https://leetcode.com/problems/count-complete-substrings/) | LeetCode 2953 | Hard | Multi-window | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/count-complete-substrings/) |
| 16 | [Minimum Number of Flips to Make Binary Grid Palindrome](https://leetcode.com/problems/minimum-number-of-flips-to-make-binary-grid-palindromic-i/) | LeetCode 3239 | Medium | 2D window | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/minimum-number-of-flips-to-make-binary-grid-palindromic-i/) |
| 17 | [Maximum Sum of Almost Unique Subarray](https://leetcode.com/problems/maximum-sum-of-almost-unique-subarray/) | LeetCode 2841 | Medium | Window + freq | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/maximum-sum-of-almost-unique-subarray/) |
| 18 | [Count Substrings With K-Frequency](https://www.geeksforgeeks.org/search/?q=count%20substrings%20with%20k%20frequency) | GFG | Medium | Freq window | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://www.geeksforgeeks.org/search/?q=count%20substrings%20with%20k%20frequency) |
| 19 | [Minimum Swaps to Sort Binary Array](https://www.geeksforgeeks.org/problems/minimum-swaps-required-to-group-all-1s-together2451/1) | GFG | Medium | Window with 1s | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://www.geeksforgeeks.org/problems/minimum-swaps-required-to-group-all-1s-together2451/1) |
| 20 | [Number of Equal Numbers Blocks](https://codeforces.com/problemset) | Codeforces | Hard | Block decomposition | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://codeforces.com/problemset) |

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

