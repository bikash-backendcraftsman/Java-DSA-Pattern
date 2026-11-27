# Remove Element (LeetCode 27)

Goal: given an array and a target value, remove every instance of that value in place and return the new length.

The extra memory must stay O(1). The order of the values you keep does not have to match a sorted order, but this solution keeps their original relative order.

## Pattern

- **Core pattern:** two pointers.
- **Variant:** fast and slow, also called reader and writer.
  - **Fast pointer (reader / scanner):** looks at every element.
  - **Slow pointer (writer / placer):** the next index where a kept element is written.

```java
// 'j' reads, 'i' writes.
int i = 0;
for (int j = 0; j < nums.length; j++) {
    if (nums[j] != val) {
        nums[i] = nums[j];
        i++;
    }
}
return i;
```

`i` is the count of kept elements. Everything from `i` to the end is leftover and is outside the new length.

## Trigger keywords

These phrases in a problem point at this variant:

- "modify in place"
- "O(1) extra space" / "no extra memory"
- "remove duplicates" / "remove specific elements"
- "shift elements"
- "overwrite"
- "return the new length"
- "the order of the remaining elements may stay the same"

## When to choose fast and slow

Use the **reader / writer** form when all of these are true:

- The data is an array, a character array, or a string you are allowed to overwrite.
- You are filtering, compacting, or removing, not searching for a pair.
- The kept items can be written into slots you have already scanned.
- A new list or hash map would break the space limit.
- One pass is enough: the reader never needs to look backward.

Use the **tortoise and hare** form instead when the structure is a linked list or a sequence that can loop:

- detect a cycle
- find the start of a cycle
- find the middle node in one pass
- a value sequence such as a happy number, where `f(x)` can return to an earlier value

Same name, two jobs. LC 27 is the reader / writer job. A cycle in a linked list is the tortoise and hare job.

## How to identify it

Ask these before writing code:

1. Must the original array change, and is a second array forbidden?
2. Is the task "keep some elements, drop the others"?
3. Can a kept element safely overwrite an earlier slot, because that slot's value was already read?
4. Do you only need the new length, not a freshly allocated array?

If the answers are yes, start `i` at `0` and let `j` walk the whole array. Write only when `nums[j]` should stay, then move `i`. If `j` can stop early, the problem is usually sorted and the remaining tail is irrelevant. LC 27 is not sorted, so `j` must see every index.

Do not pick this pattern when you need the index of a pair, a frequency count, or a cycle. Those are opposite-ends two pointers, a hash map, and tortoise and hare.

## Mistakes and the lesson

| Mistake | Lesson |
| --- | --- |
| Treating `val == 0` as an edge case that is invalid | `0` can be the target. Guard only `nums == null` or `nums.length == 0`. |
| Stopping the scanner early, or comparing the index `i` to the value `val` | The scanner looks at every element. The placer moves only when a keeper is found. |
| Copying keepers into an `ArrayList` | In place means mutate `nums`. A new list is O(n) extra memory. |

## Why the template works

`j` has already read `nums[j]` before the write. If it is a keeper, slot `i` is either the same slot or an earlier slot whose value was a removed element or an already copied keeper. Overwriting it cannot lose an unread value, because every unread value is still at an index `>= j`, and `i` never runs ahead of `j`.

Each index is read once and written at most once. Time is O(n). Extra space is O(1).

## Variants that use the same model

1. **LC 26 — Remove Duplicates from Sorted Array.** The check becomes `nums[j] != nums[i - 1]` instead of `nums[j] != val`.
2. **LC 283 — Move Zeroes.** Move every non-zero to the front with this pattern, then write `0` into the tail.
3. **LC 1047 — Remove All Adjacent Duplicates in String.** Same overwrite idea on a character buffer or `StringBuilder`. The writer sometimes steps backward when the new character matches the last kept one.

## Where this structure shows up

- **Arrays** are the usual reader / writer case.
- **Strings and character arrays** use it to drop spaces, filter characters, or reverse a chosen set in place.
- **Linked lists** usually want tortoise and hare (middle, cycle), not this overwrite loop. Removing a node there is pointer rewiring, not `nums[i] = nums[j]`.
- **Dynamic arrays, Go slices, C++ vectors** can use the same indexes on the existing buffer. Do not resize until the scan finishes, or the indexes move under you.

## Real-world use

A log shipper receives a byte buffer of records and must drop the ones marked invalid before sending the buffer on. Allocating a second buffer for every batch costs memory and a copy. One index scans the buffer. Another index writes each valid record forward into the same buffer. The returned length is the prefix the next stage is allowed to read. Packet filters, text editors deleting a character class, and compacting a playlist in place are the same loop: read everything, write only what stays.

Tortoise and hare shows up outside interview lists too: a state machine that might be stuck in a loop, a poll that follows "next" forever, or a playlist linked in a circle. Two speeds meet if the path loops. They never meet if it ends.

## How to revise

1. Explain the scanner and the placer out loud. If you can say why `i` is the new length, the pattern is yours.
2. Trace three inputs, not only the happy path: every element equals `val`, no element equals `val`, and a one-element array.
3. **Day 3:** solve LC 27 from a blank file. **Day 7:** solve it again, then write the same loop in Go. **Day 30:** solve Move Zeroes without opening this note.
4. The reason this is not a hash map: a map stores what you have seen and costs O(n) memory. The problem only asks you to compact what remains, and the array itself has room for that.

### Same loop in Go

```go
func removeElement(nums []int, val int) int {
    i := 0
    for j := 0; j < len(nums); j++ {
        if nums[j] != val {
            nums[i] = nums[j]
            i++
        }
    }
    return i
}
```

## Keywords

fast and slow, reader and writer, scanner and placer, in place, overwrite, new length, O(1) extra space, remove element, compact, stable filter
