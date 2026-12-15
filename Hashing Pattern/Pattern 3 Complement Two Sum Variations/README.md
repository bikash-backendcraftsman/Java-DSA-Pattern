# Pattern 3: Complement / Two Sum Variations

Fix one value and ask for the partner that completes the target. The partner is `target - current`, a pair of sums, a digit sum, or a distance. A map remembers what you have already seen.

The **Status** column is clickable. It opens the problem.

| Badge | Meaning |
| :--- | :--- |
| ![Completed](https://img.shields.io/badge/Completed-2da44e) | Solved. Green is the positive case. |
| ![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a) | Not solved yet. Red is the negative case. |
| ![Revision](https://img.shields.io/badge/Revision-d4a017) | Solved once, and it needs another pass. |

Every row starts as **Not Completed**. GitHub does not store a click in this file. When you finish a problem, replace the red badge with the green one. When you need to revise it, use the yellow badge. Keep the link on the badge.

| # | Problem | Platform | Difficulty | Key Idea | Status |
| ---: | :--- | :--- | :--- | :--- | :--- |
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | LeetCode 1 | Easy | Classic complement | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/two-sum/) |
| 2 | [Two Sum II (Sorted)](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | LeetCode 167 | Medium | Two pointers or HashMap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) |
| 3 | [Two Sum III (Data Structure)](https://leetcode.com/problems/two-sum-iii-data-structure-design/) | LeetCode 170 | Easy | Design with HashSet | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/two-sum-iii-data-structure-design/) |
| 4 | [3Sum](https://leetcode.com/problems/3sum/) | LeetCode 15 | Medium | Sort + two pointers | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/3sum/) |
| 5 | [3Sum Closest](https://leetcode.com/problems/3sum-closest/) | LeetCode 16 | Medium | Sort + two pointers | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/3sum-closest/) |
| 6 | [4Sum](https://leetcode.com/problems/4sum/) | LeetCode 18 | Medium | Sort + nested two pointers | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/4sum/) |
| 7 | [4Sum II](https://leetcode.com/problems/4sum-ii/) | LeetCode 454 | Medium | HashMap pair sums | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/4sum-ii/) |
| 8 | [Two Sum BSTs](https://leetcode.com/problems/two-sum-bsts/) | LeetCode 1214 | Medium | Inorder + HashSet | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/two-sum-bsts/) |
| 9 | [Max Number of K-Sum Pairs](https://leetcode.com/problems/max-number-of-k-sum-pairs/) | LeetCode 1679 | Medium | HashMap or two pointers | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/max-number-of-k-sum-pairs/) |
| 10 | [Number of Pairs With Target](https://www.geeksforgeeks.org/problems/count-pairs-with-given-sum5022/1) | GFG | Easy | Freq map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://www.geeksforgeeks.org/problems/count-pairs-with-given-sum5022/1) |
| 11 | [Pair Sum Divisible by K](https://www.geeksforgeeks.org/problems/count-pairs-in-array-divisible-by-k/1) | GFG | Medium | Modulo buckets | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://www.geeksforgeeks.org/problems/count-pairs-in-array-divisible-by-k/1) |
| 12 | [Count Pairs With Sum Less Than Target](https://www.geeksforgeeks.org/problems/count-pairs-whose-sum-is-less-than-target/1) | GFG | Medium | Sort + two pointers | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://www.geeksforgeeks.org/problems/count-pairs-whose-sum-is-less-than-target/1) |
| 13 | [Two Sum Less Than K](https://leetcode.com/problems/two-sum-less-than-k/) | LeetCode 1099 | Easy | Sort + two pointers | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/two-sum-less-than-k/) |
| 14 | [Minimize Product Sum](https://leetcode.com/problems/minimize-product-sum-of-two-arrays/) | LeetCode 1874 | Medium | Greedy + sort | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/minimize-product-sum-of-two-arrays/) |
| 15 | [Find Two Non-overlapping Subarrays With Target Sum](https://leetcode.com/problems/find-two-non-overlapping-sub-arrays-each-with-target-sum/) | LeetCode 1477 | Medium | Prefix + HashMap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/find-two-non-overlapping-sub-arrays-each-with-target-sum/) |
| 16 | [Max Sum of Pair With Equal Digit Sum](https://leetcode.com/problems/max-sum-of-a-pair-with-equal-sum-of-digits/) | LeetCode 2342 | Medium | Group by digit sum | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/max-sum-of-a-pair-with-equal-sum-of-digits/) |
| 17 | [Count Pairs That Form Complete Set](https://codeforces.com/problemset/tags/bitmasks) | Codeforces | Hard | Bitmask + HashMap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://codeforces.com/problemset/tags/bitmasks) |
| 18 | [Number of Boomerangs](https://leetcode.com/problems/number-of-boomerangs/) | LeetCode 447 | Medium | Distance HashMap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/number-of-boomerangs/) |
| 19 | [Count Good Meals](https://leetcode.com/problems/count-good-meals/) | LeetCode 1711 | Medium | Power of 2 complements | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/count-good-meals/) |
| 20 | [Minimum Index Sum of Two Lists](https://leetcode.com/problems/minimum-index-sum-of-two-lists/) | LeetCode 599 | Easy | String HashMap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/minimum-index-sum-of-two-lists/) |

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
