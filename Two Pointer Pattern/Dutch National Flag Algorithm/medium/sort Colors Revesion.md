# Sort Colors — Dutch National Flag Learning Card

LeetCode 75. Sort an array that contains only `0`, `1`, and `2` so every `0` comes first, then every `1`, then every `2`.

```text
Input:  [2, 0, 2, 1, 1, 0]
Output: [0, 0, 1, 1, 2, 2]
```

Preferred constraints: in place, `O(1)` extra space, one pass.

This note is the thinking framework: what you tried, where it broke, how to correct it, and how to recognize the pattern later. The runnable solution lives beside this file as `SortColors.java`.

## 1. Problem summary

The array is not a general sort. There are exactly three categories, and the job is to group them:

```text
all 0s | all 1s | all 2s
```

Relative order inside a category does not matter. Dutch National Flag (DNF) is not a stable sort.

## 2. Your learning journey

| Stage | Your thinking | Where it failed | Correct thinking | How to retain it |
| --- | --- | --- | --- | --- |
| First thought | Normal two pointers: `start` and `end` walk toward each other | That shape fits reverse-array and two-sum on a sorted array. It does not partition three categories | Sort Colors needs three zones, not an outside-in comparison | Two pointers does not always mean left-right comparison. Sometimes it means boundaries |
| Equality confusion | If `nums[start] == nums[end]`, which pointer moves? | Comparing the two ends does not say which zone a value belongs to | Scan the unknown region with a middle pointer. Place each value into a zone | Ask: "Am I comparing two values, or placing values into regions?" |
| First code | Swap when `nums[start] > nums[end]` | When the condition is false, neither pointer moves, so the loop never ends | Every iteration must shrink the unknown region | If this branch is false, does the loop still progress? |
| First code | After one swap, do both `start++` and `end--` | Unprocessed values get skipped | Only the boundary that owns the current value moves | Do not blindly move both pointers |
| Concept gap | Sort by comparing pairs | This is not comparison sorting | Category placement: `0` left, `1` middle, `2` right | "0 left, 1 middle, 2 right." |
| After the tutorial | Three pointers: `start`, `idx`, `end` | This is the correct DNF structure | `start` is the next `0` slot, `end` is the next `2` slot, `idx` scans unknown values | Revise the invariant, not only the code |
| Subtle rule | When the value is `2`, swap with `end` and only do `end--` | Many people also do `idx++` here and skip the new value | The value that arrived from the right is unknown. Inspect it again | "Swap with right? Stay and inspect again." |

## 3. The core DNF concept

Dutch National Flag splits one array into three bands, the same way a flag has three colors.

```text
0-zone | 1-zone | unknown-zone | 2-zone
```

| Pointer | Meaning | Zone it owns |
| --- | --- | --- |
| `start` / `low` | Next index where a `0` should be written | Left boundary |
| `idx` / `mid` | Element currently being inspected | Scanner over the unknown region |
| `end` / `high` | Next index where a `2` should be written, from the right | Right boundary |

## 4. The invariant to memorize

This is the algorithm. The code is only how you keep the picture true.

```text
[0 ... start - 1]     -> all 0s
[start ... idx - 1]   -> all 1s
[idx ... end]         -> unknown
[end + 1 ... n - 1]   -> all 2s
```

The loop runs while `idx <= end`, because `idx == end` is still one unknown element. `idx < end` would leave that last value unexamined.

## 5. Decision table

| Value at `idx` | Action | Pointer movement | Why | Retention hook |
| --- | --- | --- | --- | --- |
| `0` | Swap with `start` | `start++`, `idx++` | A `0` belongs on the left. The value that lands at `idx` is already known to be safe | "0 goes left, both move." |
| `1` | Leave it | `idx++` | A `1` already belongs in the middle | "1 stays, scan next." |
| `2` | Swap with `end` | `end--` only. Do not move `idx` | A `2` belongs on the right. The value that arrived from the right has not been classified | "2 goes right, stay and inspect." |

## 6. Why `idx` stays put after a swap with `end`

```text
[1, 2, 0]
start = 0, idx = 1, end = 2
```

`nums[idx]` is `2`. Swap with `end`:

```text
[1, 0, 2]
```

Then `end--`. `idx` still points at `0`.

If you also do `idx++`, that `0` is never seen again, and the array can stay `[1, 0, 2]`.

```text
Right swap brings an unknown value.
An unknown value must be inspected.
```

## 7. Why `idx` may advance after a swap with `start`

Everything from `start` through `idx - 1` is already known to be `1`. The value swapped in from `start` is either a `1`, or it is the same cell because `start == idx`. Either way it has been classified.

```text
Left swap brings a known safe value.
Right swap brings an unknown value.
```

That one contrast is the whole algorithm.

## 8. Your final approach

| Case | Your action | Verdict | Reason |
| --- | --- | --- | --- |
| `nums[idx] == 0` | Swap `idx` with `start`, then `start++`, `idx++` | Correct | `0` enters the left zone |
| `nums[idx] == 2` | Swap `idx` with `end`, then `end--` | Correct | `2` enters the right zone; the new current value is still unknown |
| Otherwise (`1`) | `idx++` | Correct | `1` already sits in the middle zone |
| Loop `while (idx <= end)` | Unknown region is `idx ... end` | Correct | One unknown element remains when the pointers meet |

Time is `O(n)`. Extra space is `O(1)`. Each index is swapped a constant number of times, and the unknown span shrinks on every iteration.

### Dry run of the example

`[2, 0, 2, 1, 1, 0]`

| Step | Array | `start` | `idx` | `end` | Why |
| --- | --- | --- | --- | --- | --- |
| Start | `[2, 0, 2, 1, 1, 0]` | 0 | 0 | 5 | Everything is unknown |
| See `2` | `[0, 0, 2, 1, 1, 2]` | 0 | 0 | 4 | Swap with the right, stay on `idx` |
| See `0` | `[0, 0, 2, 1, 1, 2]` | 1 | 1 | 4 | Swap with the left (same cell), then both move |
| See `0` | `[0, 0, 2, 1, 1, 2]` | 2 | 2 | 4 | Same-cell swap again, then both move |
| See `2` | `[0, 0, 1, 1, 2, 2]` | 2 | 2 | 3 | Swap with the right, stay on `idx` |
| See `1` | `[0, 0, 1, 1, 2, 2]` | 2 | 3 | 3 | Middle value, scan forward |
| See `1` | `[0, 0, 1, 1, 2, 2]` | 2 | 4 | 3 | `idx` has passed `end`. Stop |

## 9. Approaches, from brute force to the one-pass partition

| Approach | Idea | Time | Space | When it is useful | Drawback |
| --- | --- | --- | --- | --- | --- |
| Library sort | Call the built-in sort | `O(n log n)` | Depends on the sort | A quick practical answer | Ignores that only three values exist |
| Bubble or insertion sort | Compare neighbors until ordered | `O(n²)` | `O(1)` | Learning basic sorts | Too slow for an interview answer here |
| Counting sort | Count the `0`s, `1`s, and `2`s, then overwrite the array | `O(n)` | `O(1)` | A clean fallback when two passes are allowed | Two passes: one to count, one to write |
| Frequency array of size 3 | Same idea, stored in a fixed array | `O(n)` | `O(1)` | Values are a tiny integer range | Still two passes |
| Hash map of frequencies | Count categories, then rebuild | `O(n)` | `O(k)` | Categories are not a fixed tiny set | Extra space you do not need for three values |
| Three lists | Append each value to its own list, then copy back | `O(n)` | `O(n)` | Readable code, or objects you do not want to swap | Not in place |
| Dutch National Flag | Three-way partition with `low`, `mid`, `high` | `O(n)` | `O(1)` | This problem: three categories, in place, one pass | Pointer movement is the part people get wrong |

Choose counting sort when the interviewer accepts two passes and wants the simpler story. Choose DNF when they ask for one pass.

## 10. Template thinking

| Concept | How to think about it | Use it when | Skip it when | How to retain it |
| --- | --- | --- | --- | --- |
| Three-way partition | Left category, middle category, right category | Exactly three groups: `0/1/2`, red/white/blue, low/medium/high | More than three groups. Count or bucket those | "Three groups, one scan." |
| Boundary pointers | `low` is the next left slot. `high` is the next right slot | In-place grouping | Extra space is allowed and a list per group is clearer | Draw the zones before writing anything |
| Scanner | `mid` only looks at unknown cells | There is an unprocessed span inside an array | The data is a stream with no indexes | The unknown span shrinks every iteration |
| Right-side caution | After a swap with `high`, do not move `mid` | DNF and 3-way quicksort partition | A simple two-way partition, where both sides are already classified | "Right swap = unknown incoming value." |
| Stability | DNF swaps, so equal items can change order | Order inside a category does not matter | Equal elements must keep their original order. Use queues or lists | Ask: "Do equals need their original order?" |

## 11. Pattern recognition keywords

| Phrase in the question | What it suggests | Pattern |
| --- | --- | --- |
| "Sort an array of 0s, 1s, and 2s" | Exactly three categories | Dutch National Flag |
| "In-place" | No second array | Pointers or partitioning |
| "One pass" | A count-then-rewrite may be rejected | DNF |
| "Group elements" | Partition, not a general sort | Two pointers |
| "Move all X before Y" | Two groups | Two-way partition |
| "Three categories" | Three groups | DNF |
| "Red, white, blue" | The classic wording of this problem | DNF |
| "Low, medium, high priority" | Three ranks | DNF-style partition |
| "Without using a library sort" | You must place the values yourself | Counting or DNF |
| "Only three possible values" | The range is the hint | Counting sort or DNF |

## 12. Which two-pointer shape is this?

Two pointers is a family. DNF is one member of it.

| Problem type | Pointer style | Example |
| --- | --- | --- |
| Reverse | Left and right swap, both move inward | Reverse a string |
| Pair with a target | Compare the sum, move the side that fixes it | Two sum on a sorted array |
| Compact or filter | One writer, one scanner, same direction | Move Zeroes, Remove Element |
| Two groups | One boundary between the two groups | Evens before odds |
| Three groups | Left boundary, scanner, right boundary | Sort Colors |
| Duplicates around a pivot | Less than, equal, greater than | 3-way quicksort partition |

Move Zeroes, which you just did, is the same-direction reader/writer. Sort Colors is three boundaries. Same family, different job. A left/right swap that worked for reversing will either loop forever or scramble the three zones here.

## 13. Other structures, and when they win

| Structure | How it helps | Time | Space | Use it when | Skip it when |
| --- | --- | --- | --- | --- | --- |
| `int[3]` frequency array | Count, then rewrite | `O(n)` | `O(1)` | Two passes are acceptable | The interviewer wants one pass |
| `HashMap` | Count arbitrary categories | `O(n)` | `O(k)` | Many category types | There are only three values |
| Three `ArrayList`s | One list per group, then merge | `O(n)` | `O(n)` | The items are objects and readability matters | The array must be sorted in place |
| Three queues | Preserve order inside each group | `O(n)` | `O(n)` | The partition must be stable | Memory is tight |
| `PriorityQueue` | Order by a changing priority | `O(n log n)` | `O(n)` | Priorities are not three fixed ranks | The values are only `0`, `1`, `2` |
| `EnumMap` | Count enum categories such as `LOW` / `MEDIUM` / `HIGH` | `O(n)` | `O(k)` | Business categories are enums | The input is a primitive LeetCode array |

For this problem the winning constraints are one pass, in place, `O(n)` time, `O(1)` extra space. That is DNF.

## 14. Business use cases

The array indexes are the interview costume. The idea is: one scan, three buckets, no second buffer.

### Warehouse packages

Packages arrive as `SMALL`, `MEDIUM`, `LARGE` and must leave the belt as small, then medium, then large.

| Category | Rank |
| --- | --- |
| `SMALL` | 0 |
| `MEDIUM` | 1 |
| `LARGE` | 2 |

A scanner sees one package. Small goes to the left zone, medium stays in the middle, large goes to the right. One pass, no second conveyor.

### Request priority

| Request | Rank |
| --- | --- |
| `CRITICAL` | 0 |
| `NORMAL` | 1 |
| `LOW` | 2 |

After the partition, critical work sits in a contiguous prefix. A worker pool can take that prefix without searching the whole queue.

### Content moderation

| Status | Rank |
| --- | --- |
| `SAFE` | 0 |
| `NEEDS_REVIEW` | 1 |
| `BLOCKED` | 2 |

Each downstream pipeline reads one slice of the buffer instead of filtering the full list again.

### Delivery tasks

| Task | Rank |
| --- | --- |
| `URGENT` | 0 |
| `STANDARD` | 1 |
| `DELAYED` | 2 |

Urgent stops are planned from the front of the list. Standard stops are batched from the middle. Delayed stops are handled from the tail.

If the items are real objects and the original order inside a rank must survive, use three lists or queues. The zones stay the same. Only the storage changes. DNF swaps are the right tool when the container is an array and order inside a rank does not matter.

## 15. Mistakes to catch before they ship

| Mistake | Why it happens | Fix | Drill |
| --- | --- | --- | --- |
| Outside-in comparison | "Two pointers" got memorized as left and right only | Ask whether this is a comparison or a partition | Name the problem type before writing a loop |
| Infinite loop | One branch moves no pointer | Every branch must shrink the unknown span | Ask what happens when the `if` is false |
| `idx++` after a swap with `end` | The swapped-in value looks finished | Leave `idx` where it is | Say "right swap brings unknown" |
| Moving both boundaries every time | Copied from reverse-array | Move only the boundary that owns this value | Draw the four zones |
| Loop written as `idx < end` | Meeting in the middle feels like "done" | `idx == end` is still unknown | Test a one-element unknown region |
| Memorizing the tutorial | The code is short and fades | Memorize the invariant and the three pointer jobs | Explain the zones with no code in front of you |

## 16. Revision plan

### Day 0 — today, no code

Draw:

```text
0-zone | 1-zone | unknown | 2-zone
```

Say what `start`, `idx`, and `end` own. Then say why a `0` advances `idx`, a `1` advances `idx`, and a `2` does not. Dry-run `[2, 0, 2, 1, 1, 0]` on paper and check it against the table in section 8.

### Day 1 — blank file

Write the three meanings before any code:

```text
low  = next slot for a 0
mid  = current unknown value
high = next slot for a 2, from the right
```

Then implement. If you get stuck, reopen this note, not `SortColors.java`.

### Day 3 — neighboring problems

| Problem | What it trains |
| --- | --- |
| Move Zeroes | Same-direction partition. One writer, one scanner |
| Remove Element | In-place overwrite. Return the new length |
| Sort Array By Parity | Two-way partition. Two groups, not three |
| Partition Labels | Greedy intervals. A different kind of boundary |
| 3-way quicksort partition | DNF with a pivot: less, equal, greater |

### Day 7 — teach it in one pass

> Sort Colors is a three-way partition. I keep three processed zones and one unknown zone. `low` is where the next `0` goes. `high` is where the next `2` goes. `mid` scans unknown values. A `0` swaps with `low`, and both `low` and `mid` move. A `1` only moves `mid`. A `2` swaps with `high`, and only `high` moves, because the value that came from the right is still unknown.

If that comes out cleanly, the pattern is yours.

### Keep the streak

A streak dies when a day has zero contact with the pattern. It does not die because the solution was imperfect. Use the smallest version that still counts, then stop.

| Rule | What counts as the day | What breaks the streak |
| --- | --- | --- |
| Touch it once | Ten minutes: draw the four zones and say what `low`, `mid`, and `high` own | Closing the laptop with no trace of the problem |
| Same slot | One fixed time. Morning, before other work, is enough | Waiting for a free evening that never arrives |
| Blank-file days stay blank | Day 1 and Day 7: write from memory. If you stall, open this note, not `SortColors.java` | Reading the solution and calling it practice |
| One line in a log | Date, what you did, and the one mistake you almost made | A perfect session you cannot remember tomorrow |
| Missed day | Next morning, only the four zones. Then the normal task | "I already broke it" and skipping the rest of the week |
| Chain forward | The day you can teach section 16 out loud, start Move Zeroes or Sort Array By Parity the same day | Parking the pattern because this one problem feels finished |
| Stop while it is clear | End on a successful dry run of `[2, 0, 2, 1, 1, 0]` | Grinding extra problems until the invariant is fuzzy again |

The daily minimum, if the full plan is too much:

```text
1. Draw: 0-zone | 1-zone | unknown | 2-zone
2. Say: 0 moves both, 1 moves mid, 2 moves only high
3. Write one line in the log
```

That is a kept day.

## 17. Active recall

| Question | Answer you should be able to give |
| --- | --- |
| Why is a general sort not the target answer? | Only three values exist, so comparison sorting does extra work |
| Why is counting sort acceptable but not the one-pass answer? | It is `O(n)` time and `O(1)` space, and it needs a second write pass |
| What is `low`? | The next index for a `0` |
| What is `mid`? | The unknown value under inspection |
| What is `high`? | The next index for a `2`, scanning from the right |
| Why `mid <= high`? | When they are equal, that cell is still unknown |
| Why no `mid++` after swapping with `high`? | The incoming value has not been classified |
| Is DNF stable? | No |
| When should you avoid DNF? | Stability is required, or there are more than three categories |
| Which words should trigger it? | In-place, one pass, three categories, partition, `0/1/2` |

## 18. Five lines to keep

```text
0 left, 1 middle, 2 right.
0 goes left, both move.
1 stays, scan next.
2 goes right, stay and inspect.
Left swap brings a known value. Right swap brings an unknown value.
```

The lesson from the first attempt:

```text
Two pointers is a family. Sort Colors is not "compare the two ends."
It is "place this value into a zone, then shrink the unknown span."
```

That is the difference between recognizing the words "two pointers" and recognizing which member of the family the problem actually is.
