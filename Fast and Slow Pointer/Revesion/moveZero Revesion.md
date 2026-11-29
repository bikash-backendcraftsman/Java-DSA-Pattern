# Move Zeroes (LeetCode 283) — Revision

Documenting how you solved it, and how to remember it, is what turns a solved problem into a pattern you can reuse. This note is the learning breakdown, the pattern guide, and the revision plan for Move Zeroes.

## Part 1: Your Learning Journey

### 1. The false start

You started with `left = 0` and `right = nums.length - 1`.

**The lesson:** left/right pointers are the right tool for searching (Two Sum II) or reversing. They destroy relative order when you swap elements. Move Zeroes must keep the non-zeros in the order they appeared.

### 2. The pivot

Scanning from left to right keeps that order. That is the fast/slow pattern, also called read/write pointers.

- **Read pointer (`start`):** walks every index.
- **Write pointer (`end`):** the next slot where a non-zero belongs.

### 3. The mental block

The non-zeros moved to the front, but the old spots were not becoming zeros. Zeroing a slot immediately overwrote live data when `start` and `end` sat on the same index.

### 4. The breakthrough

Check the state before the cleanup: only write `0` when `start != end`. The two-pass version (copy non-zeros first, then fill the tail with zeros) is often cleaner, and it is the same idea.

## Part 2: Pattern Identification and Keywords

### The core concept

You need to walk a structure (usually an array or a linked list) and filter, modify, or overwrite elements **in place**, without allocating another array.

### Trigger keywords

These phrases in a problem statement point at read/write pointers:

- "In-place", "O(1) extra space", or "do not allocate extra space for another array"
- "Maintain relative order" — the strongest clue; it rules out left/right swapping
- "Remove..." (remove duplicates, remove a specific value)
- "Move... to the end/front" (move zeroes, move negatives)
- "Overwrite..."

### The mental template

```java
int writePointer = 0; // next slot for a valid element

for (int readPointer = 0; readPointer < nums.length; readPointer++) {
    if (nums[readPointer] meetsCondition) {
        nums[writePointer] = nums[readPointer];
        writePointer++;
    }
}
// Optional: clean up the tail if the problem requires it
```

### The solution you landed on

```java
private static int[] moveAllZeros(int[] nums) {
    int start = 0; // read pointer
    int end = 0;   // write pointer (next available slot)

    while (start < nums.length) {
        if (nums[start] != 0) {
            // Only overwrite and clean up when the pointers are on different indexes.
            if (start != end) {
                nums[end] = nums[start];
                nums[start] = 0;
            }
            end++;
        }
        start++;
    }

    return nums;
}
```

`start` always moves. `end` moves only after a non-zero is placed. When they share an index, the value is already in the right slot, so the swap-and-zero step would erase it.

## Part 3: Edge Cases to Always Check

| Input | What happens | Why it is safe |
| --- | --- | --- |
| No zeroes: `{1, 2, 3}` | `start` and `end` move together | `start != end` is false, so nothing is overwritten |
| All zeroes: `{0, 0, 0}` | `end` stays at `0`, `start` walks to the end | No non-zero is written; the array is already zeros |
| One element: `{0}` or `{1}` | The loop runs once | No out-of-bounds access |
| Empty: `{}` | `start < nums.length` is false immediately | The loop never runs |

## Part 4: How to Retain and Revise

### 1. The next-day rule

Do not open this code tomorrow. Solve Move Zeroes from a blank file. If you get stuck, look at the notes above, not the solution.

### 2. Pattern cheat sheet

For every pattern, write four lines:

- **Pattern name** — fast/slow (read/write) pointers
- **3 trigger keywords** — in-place, maintain relative order, move/remove
- **Mental template** — the five-line skeleton in Part 2
- **1–2 gotchas** — do not zero a slot when the read and write pointers share an index; left/right swaps break order

### 3. Feynman check

Explain it out loud to an imaginary junior. You have it when you can say why left/right pointers fail here, and why read/write pointers keep the relative order.

### 4. Chain the pattern

Solve these three in a row. By the third, the template should be automatic.

| Problem | What changes |
| --- | --- |
| [LC 27 — Remove Element](https://leetcode.com/problems/remove-element/) | Same loop. Keep `nums[read] != val` instead of `!= 0`. Return the new length. |
| [LC 26 — Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | Same loop. Write when `nums[read] != nums[write - 1]`. |
| [LC 283 — Move Zeroes](https://leetcode.com/problems/move-zeroes/) | The problem in this note. Non-zeros move forward; vacated slots become `0`. |

## Keywords

fast and slow, read and write, in place, maintain relative order, move zeroes, O(1) extra space, overwrite, `start != end`
