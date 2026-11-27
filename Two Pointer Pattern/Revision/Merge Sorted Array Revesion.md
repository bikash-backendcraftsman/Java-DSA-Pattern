# Two Pointer Pattern

LC 88, Merge Sorted Array, is the backward-merge form of two pointers. `easy`, `medium`, and `hard` in this folder are for the problems that follow.

## LC 88 — Merge Sorted Array

### 1. Pattern identification

| | |
| --- | --- |
| Pattern | Two pointers |
| Variation | Backward / reverse merge (fill from the end) |
| Also called | Three-pointer merge: 2 read heads + 1 write head |
| Family | The merge step of merge sort, done in place |

**Keyword triggers**

| Phrase in the problem | What it points to |
| --- | --- |
| "sorted" / "non-decreasing" | Two pointers, not hashing and not nested loops |
| "in-place" / "O(1) extra space" | Pointer indexes, no new array |
| "merge" / "combine" | Merge-step logic |
| "nums1 has length m + n" / trailing zeros | The backward variation specifically |

**The 3 flavors of two pointers**

| Flavor | Start | Move | Examples |
| --- | --- | --- | --- |
| Opposite ends | `0`, `len - 1` | toward each other | LC 125, 167, 11 |
| Same direction (fast / slow) | `0`, `0` | forward, different speeds | LC 26, 283, 141 |
| Backward / merge (this one) | `m - 1`, `n - 1` | toward the front | LC 88, 977 |

### 2. Problem in one line

Merge sorted `nums2` (`n` elements) into sorted `nums1` (`m` real elements plus `n` padding slots at the end). Do it in place. Time is O(m + n). Extra space is O(1).

```text
nums1 = [ 1 , 3 , 5 , 0 , 0 , 0 ]    m = 3
index     0   1   2   3   4   5
          └─ real ─┘  └─ padding ─┘
          0 .. m-1     m .. m+n-1
```

### 3. Why the brute force failed

| Bug | Lesson |
| --- | --- |
| Returned `int[]` instead of `void` | LeetCode inspects the original `nums1`. Mutate it in place. |
| `if (nums1[i] != 0)` | Values lie. A real element can be `0`. |
| `new int[m + n]` | Breaks the O(1) space limit. |
| `Arrays.sort()` | O((m + n) log(m + n)). It ignores that both inputs are already sorted. |

### 4. The six core rules

Memorize the rules. The code is only one way to write them.

**Rule 1 — Trust metadata, never values**

`m` is the trust boundary. The same `0` can be real data or padding. Only `m` tells you which.

**Rule 2 — Count becomes index**

The last index is `count - 1`. In a 0-indexed array, `count` items occupy `0 .. count - 1`.

| Pointer | What it counts | Start |
| --- | --- | --- |
| `p1` | `m` real values in `nums1` | `m - 1` |
| `p2` | `n` values in `nums2` | `n - 1` |
| `p` | `m + n` total slots | `m + n - 1` |

**Rule 3 — Read is not placed**

Read means you looked at a value. It is still needed. Placed means it has been written into its final slot. Only then is it safe to overwrite the old copy.

**Rule 4 — The safety rule**

A write is safe only when the slot's current occupant is padding, or a leftover whose value is already placed at a higher index. The incoming value does not decide safety. The occupant does.

**Rule 5 — Direction**

Filling backward means the larger candidate wins. A forward merge means the smaller candidate wins. Free space is at the right end, and the largest values belong at the right end. That alignment is the trick.

**Rule 6 — Movement**

Only the winner's read pointer moves. The loser stays. The write pointer moves on every iteration. Compare again from scratch each step. Last round's winner does not win the next comparison by default. Copy. Do not swap.

### 5. Why backward is safe

Forward is fatal. Writing `2` into index `1` evicts `3`. That `3` was read and never placed, so it is gone. An in-place array has no backup.

Backward is safe. Every write target is padding (index `>= m`) or a stale leftover whose value already sits at a higher index.

The guarantee: `p = p1 + p2 + 1`, so `p > p1` for as long as `p2 >= 0`. The write head is never at or behind `nums1`'s read head. Unread `nums1` data is never touched.

### 6. Final code

```java
public void merge(int[] nums1, int m, int[] nums2, int n) {
    int p1 = m - 1;        // read head: last real element of nums1
    int p2 = n - 1;        // read head: last element of nums2
    int p  = m + n - 1;    // write head: last slot of nums1

    while (p2 >= 0) {                          // nums2 exhausted → done
        if (p1 >= 0 && nums1[p1] > nums2[p2]) { // guard first, so && can short-circuit
            nums1[p] = nums1[p1];
            p1--;
        } else {
            nums1[p] = nums2[p2];
            p2--;
        }
        p--;                                    // every iteration
    }
}
```

Stop when `p2 < 0`. Any leftover `nums1` values are the smallest ones, already sitting at the front. They are already home.

Check `p1 >= 0` first. When `m = 0`, `p1` is `-1`. `&&` stops before `nums1[-1]` is evaluated. `p1 = -1` means `nums1` is exhausted. It is not a bad index you still read.

Time O(m + n). Space O(1).

### 7. Dry run

Input: `nums1 = [1, 3, 5, 0, 0, 0]`, `m = 3`, `nums2 = [2, 4, 6]`, `n = 3`.

| Iter | p1 | p2 | p | nums1[p1] | nums2[p2] | Winner | Array after | Occupant was | Rule |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| 1 | 2 | 2 | 5 | 5 | 6 | nums2 | `[1, 3, 5, 0, 0, 6]` | `0` | (a) padding |
| 2 | 2 | 1 | 4 | 5 | 4 | nums1 | `[1, 3, 5, 0, 5, 6]` | `0` | (a) padding |
| 3 | 1 | 1 | 3 | 3 | 4 | nums2 | `[1, 3, 5, 4, 5, 6]` | `0` | (a) padding |
| 4 | 1 | 0 | 2 | 3 | 2 | nums1 | `[1, 3, 3, 4, 5, 6]` | `5`, already home at index 4 | (b) stale |
| 5 | 0 | 0 | 1 | 1 | 2 | nums2 | `[1, 2, 3, 4, 5, 6]` | `3`, already home at index 2 | (b) stale |

`p2` becomes `-1` and the loop stops. `nums1[0]` stays `1`. It was already correct.

The winner alternates: nums2, nums1, nums2, nums1, nums2. Do not assume the same array keeps winning.

### 8. Edge cases

| Case | Expected | What it tests |
| --- | --- | --- |
| `[0]`, `m = 0`, `[1]`, `n = 1` | `[1]` | `p1 >= 0` must guard the read |
| `[1]`, `m = 1`, `[]`, `n = 0` | `[1]` | the loop must not run |
| `[4, 5, 6, 0, 0, 0]`, `m = 3`, `[1, 2, 3]`, `n = 3` | `[1, 2, 3, 4, 5, 6]` | `p1` runs out early, later writes are stale leftovers |
| `[1, 2, 3, 0, 0, 0]`, `m = 3`, `[4, 5, 6]`, `n = 3` | `[1, 2, 3, 4, 5, 6]` | `p2` runs out early |
| `[0, 0, 0]`, `m = 2`, `[1]`, `n = 1` | `[0, 0, 1]` | real zeros must survive |

### 9. Mistake log

| Error | Root cause | Fix |
| --- | --- | --- |
| `!= 0` filter | trusted values | trust `m` |
| returned an array | missed the in-place requirement | `void`, mutate `nums1` |
| called index 2 "the 2nd index" | count versus index | say `nums1[2]` |
| "interchange" | imagined a swap | copy only |
| picked nums2 by habit | did not compare again | compare every step |
| used `nums1[1]` instead of `nums1[2]` | moved the loser's pointer | only the winner moves |
| "smallest wins" | forward-merge habit | backward means the larger value wins |
| compared `nums1[p]` | mixed the write head with a read head | the destination is not a candidate |
| no `p1--` / `p2--` | forgot movement | that is an infinite loop |
| no `p1 >= 0` | forgot empty `nums1` | put the guard first in the `&&` |

### 10. Checklist for the next in-place pointer problem

1. Where is the free space? Which end?
2. Which values belong at that end, the largest or the smallest?
3. That answer decides the direction.
4. Set each read head and the write head to `count - 1`.
5. Write pointer movement first. Write the comparison second.
6. Guard the array that can run out first.
7. Which variable in the `while` condition changes inside the body? If none does, the loop never ends.
8. Dry-run on paper before typing. Two rows is the minimum.

### 11. Next problems and revision

| Order | Problem | What it adds |
| --- | --- | --- |
| 1 | LC 977 Squares of a Sorted Array | backward fill, negatives sit at the front |
| 2 | LC 26 Remove Duplicates | forward in-place overwrite |
| 3 | LC 283 Move Zeroes | in place, and the relative order must stay |
| 4 | LC 21 Merge Two Sorted Lists | the same merge, on a linked list |

- **Day 2:** blank paper. Re-derive the safety rule and why backward works. No code and no notes.
- **Day 7:** code LC 88 from scratch, then LC 977.
- **Day 21:** explain the pattern out loud in 60 seconds, as if teaching it.

The line to be able to say from memory: backward is safe because every slot you write into is padding, or a stale leftover whose value already lives further right.

### Same pattern in Go

The logic does not depend on Java.

```go
func merge(nums1 []int, m int, nums2 []int, n int) {
    p1, p2, p := m-1, n-1, m+n-1
    for p2 >= 0 {
        if p1 >= 0 && nums1[p1] > nums2[p2] {
            nums1[p] = nums1[p1]
            p1--
        } else {
            nums1[p] = nums2[p2]
            p2--
        }
        p--
    }
}
```

## Keywords

two pointers, backward merge, fill from the end, three pointers, read head, write head, in place, sorted, `m` as the trust boundary, larger value wins
