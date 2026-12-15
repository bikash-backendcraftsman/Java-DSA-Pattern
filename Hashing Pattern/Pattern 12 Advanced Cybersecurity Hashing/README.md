# Pattern 12: Advanced / Cybersecurity-Relevant Hashing

A single HashMap answers an exact lookup. These problems use several hashes, a rolling window, or a tree of hashes when the question is membership under a tight memory budget, a near-duplicate, or the same key on many machines.

The **Status** column is clickable. It opens the problem.

| Badge | Meaning |
| :--- | :--- |
| ![Completed](https://img.shields.io/badge/Completed-2da44e) | Solved. Green is the positive case. |
| ![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a) | Not solved yet. Red is the negative case. |
| ![Revision](https://img.shields.io/badge/Revision-d4a017) | Solved once, and it needs another pass. |

Every row starts as **Not Completed**. GitHub does not store a click in this file. When you finish a problem, replace the red badge with the green one. When you need to revise it, use the yellow badge. Keep the link on the badge.

| # | Problem | Platform | Difficulty | Key Idea | Status |
| ---: | :--- | :--- | :--- | :--- | :--- |
| 1 | [Bloom Filter Implementation](https://www.geeksforgeeks.org/python/bloom-filters-introduction-and-python-implementation/) | GFG / Custom | Medium | Multiple hash functions | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://www.geeksforgeeks.org/python/bloom-filters-introduction-and-python-implementation/) |
| 2 | [Consistent Hashing](https://www.geeksforgeeks.org/system-design/consistent-hashing/) | Custom / System Design | Hard | Virtual nodes + ring | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://www.geeksforgeeks.org/system-design/consistent-hashing/) |
| 3 | [Rabin-Karp Algorithm](https://www.geeksforgeeks.org/dsa/rabin-karp-algorithm-for-pattern-searching/) | GFG | Medium | Rolling hash | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://www.geeksforgeeks.org/dsa/rabin-karp-algorithm-for-pattern-searching/) |
| 4 | [String Hashing](https://codeforces.com/blog/entry/60445) | Codeforces | Medium | Polynomial hash | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://codeforces.com/blog/entry/60445) |
| 5 | [Count Distinct Substrings](https://leetcode.com/problems/number-of-distinct-substrings-in-a-string/) | LeetCode 1698 | Medium | Hash set of hashes | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/number-of-distinct-substrings-in-a-string/) |
| 6 | [Longest Duplicate Substring](https://leetcode.com/problems/longest-duplicate-substring/) | LeetCode 1044 | Hard | Binary search + rolling hash | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/longest-duplicate-substring/) |
| 7 | [Find Duplicate File in System](https://leetcode.com/problems/find-duplicate-file-in-system/) | LeetCode 609 | Medium | Path hash map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/find-duplicate-file-in-system/) |
| 8 | [Unique Email Addresses](https://leetcode.com/problems/unique-email-addresses/) | LeetCode 929 | Easy | Normalize + set | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/unique-email-addresses/) |
| 9 | [Password Strength Checker](https://en.wikipedia.org/wiki/Password_strength) | Custom | Easy | Rule-based hash | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://en.wikipedia.org/wiki/Password_strength) |
| 10 | [Detect Fake Reviews](https://en.wikipedia.org/wiki/MinHash) | Custom | Medium | Similarity hashing | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://en.wikipedia.org/wiki/MinHash) |
| 11 | [Malware Detection by Signature](https://en.wikipedia.org/wiki/Antivirus_software) | Custom | Medium | Hash matching | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://en.wikipedia.org/wiki/Antivirus_software) |
| 12 | [Plagiarism Checker](https://en.wikipedia.org/wiki/Winnowing_(algorithm)) | Custom | Medium | N-gram hashing | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://en.wikipedia.org/wiki/Winnowing_(algorithm)) |
| 13 | [Rainbow Table Attack Simulation](https://en.wikipedia.org/wiki/Rainbow_table) | Custom | Hard | Precomputed hash | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://en.wikipedia.org/wiki/Rainbow_table) |
| 14 | [Hash Collision Detection](https://en.wikipedia.org/wiki/Birthday_attack) | Custom | Hard | Birthday paradox | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://en.wikipedia.org/wiki/Birthday_attack) |
| 15 | [Merkle Tree Implementation](https://en.wikipedia.org/wiki/Merkle_tree) | Custom | Hard | Tree of hashes | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://en.wikipedia.org/wiki/Merkle_tree) |
| 16 | [Distributed Hash Table (DHT)](https://en.wikipedia.org/wiki/Chord_(peer-to-peer)) | Custom | Hard | Chord protocol | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://en.wikipedia.org/wiki/Chord_(peer-to-peer)) |
| 17 | [HyperLogLog Cardinality Estimation](https://en.wikipedia.org/wiki/HyperLogLog) | Custom | Hard | Probabilistic counting | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://en.wikipedia.org/wiki/HyperLogLog) |
| 18 | [Count-Min Sketch](https://en.wikipedia.org/wiki/Count%E2%80%93min_sketch) | Custom | Hard | Probabilistic freq | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://en.wikipedia.org/wiki/Count%E2%80%93min_sketch) |
| 19 | [SimHash for Near-Duplicate Detection](https://en.wikipedia.org/wiki/SimHash) | Custom | Hard | Bit similarity | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://en.wikipedia.org/wiki/SimHash) |
| 20 | [Locality-Sensitive Hashing (LSH)](https://en.wikipedia.org/wiki/Locality-sensitive_hashing) | Custom | Hard | Similarity buckets | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://en.wikipedia.org/wiki/Locality-sensitive_hashing) |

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
