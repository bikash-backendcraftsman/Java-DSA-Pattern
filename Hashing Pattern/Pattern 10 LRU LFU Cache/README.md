# Pattern 10: LRU / LFU Cache

A cache remembers recent or frequent items and forgets the rest. A hash map finds the node in O(1). A list or a frequency bucket keeps the eviction order.

The **Status** column is clickable. It opens the problem.

| Badge | Meaning |
| :--- | :--- |
| ![Completed](https://img.shields.io/badge/Completed-2da44e) | Solved. Green is the positive case. |
| ![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a) | Not solved yet. Red is the negative case. |
| ![Revision](https://img.shields.io/badge/Revision-d4a017) | Solved once, and it needs another pass. |

Every row starts as **Not Completed**. GitHub does not store a click in this file. When you finish a problem, replace the red badge with the green one. When you need to revise it, use the yellow badge. Keep the link on the badge.

| # | Problem | Platform | Difficulty | Key Idea | Status |
| ---: | :--- | :--- | :--- | :--- | :--- |

| 1 | [LRU Cache](https://leetcode.com/problems/lru-cache/) | LeetCode 146 | Medium | HashMap + DLL | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/lru-cache/) |
| 2 | [LFU Cache](https://leetcode.com/problems/lfu-cache/) | LeetCode 460 | Hard | Freq buckets + DLL | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/lfu-cache/) |
| 3 | [Design Browser History](https://leetcode.com/problems/design-browser-history/) | LeetCode 1472 | Medium | DLL or array | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-browser-history/) |
| 4 | [Design a Stack With Increment](https://leetcode.com/problems/design-a-stack-with-increment-operation/) | LeetCode 1381 | Medium | Lazy propagation | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-a-stack-with-increment-operation/) |
| 5 | [Design Front Middle Back Queue](https://leetcode.com/problems/design-front-middle-back-queue/) | LeetCode 1670 | Medium | Two deques | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-front-middle-back-queue/) |
| 6 | [Design Circular Deque](https://leetcode.com/problems/design-circular-deque/) | LeetCode 641 | Medium | Array-based deque | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-circular-deque/) |
| 7 | [Design Bounded Blocking Queue](https://leetcode.com/problems/design-bounded-blocking-queue/) | LeetCode 1188 | Medium | Concurrency + queue | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-bounded-blocking-queue/) |
| 8 | [Design Hit Counter](https://leetcode.com/problems/design-hit-counter/) | LeetCode 362 | Medium | Queue or TreeMap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-hit-counter/) |
| 9 | [Logger Rate Limiter](https://leetcode.com/problems/logger-rate-limiter/) | LeetCode 359 | Easy | Message to timestamp | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/logger-rate-limiter/) |
| 10 | [Cache With TTL](https://www.geeksforgeeks.org/search/?q=cache%20with%20ttl) | GFG | Medium | Expiry map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://www.geeksforgeeks.org/search/?q=cache%20with%20ttl) |
| 11 | [Design a 3D Binary Matrix](https://codeforces.com/problemset) | Codeforces | Hard | Multi-dim cache | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://codeforces.com/problemset) |
| 12 | [Web Crawler Multithreaded](https://leetcode.com/problems/web-crawler-multithreaded/) | LeetCode 1236 | Medium | Concurrent HashSet | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/web-crawler-multithreaded/) |
| 13 | [Design a File Sharing System](https://leetcode.com/problems/design-a-file-sharing-system/) | LeetCode 1500 | Medium | Chunk to users map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-a-file-sharing-system/) |
| 14 | [Design Video Sharing Platform](https://leetcode.com/problems/design-video-sharing-platform/) | LeetCode 2254 | Hard | Video metadata map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-video-sharing-platform/) |
| 15 | [Design Memory Allocator](https://leetcode.com/problems/design-memory-allocator/) | LeetCode 2502 | Medium | Free-block map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-memory-allocator/) |
| 16 | [Simple Bank System](https://leetcode.com/problems/simple-bank-system/) | LeetCode 2043 | Easy | Account map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/simple-bank-system/) |
| 17 | [Design Parking System](https://leetcode.com/problems/design-parking-system/) | LeetCode 1603 | Easy | Slot count map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-parking-system/) |
| 18 | [Design an Expression Tree](https://leetcode.com/problems/design-an-expression-tree-with-evaluate-function/) | LeetCode 1628 | Medium | Node evaluation | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-an-expression-tree-with-evaluate-function/) |
| 19 | [Design an Ordered Stream](https://leetcode.com/problems/design-an-ordered-stream/) | LeetCode 1656 | Easy | Pointer + map | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/design-an-ordered-stream/) |
| 20 | [Seat Manager](https://leetcode.com/problems/seat-reservation-manager/) | LeetCode 1845 | Medium | Min-heap or TreeMap | [![Not Completed](https://img.shields.io/badge/Not%20Completed-d73a4a)](https://leetcode.com/problems/seat-reservation-manager/) |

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

