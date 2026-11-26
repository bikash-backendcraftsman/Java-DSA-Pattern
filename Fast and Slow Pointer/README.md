# Fast and Slow Pointer

Two pointers move on the same sequence. The slow pointer moves one step. The fast pointer moves two steps. They are also called the tortoise and the hare.

## When this pattern fits

- Detect a cycle in a linked list.
- Find where that cycle begins.
- Find the middle node of a linked list in one pass.
- Find a duplicate in an array of values that form a cycle, or test a happy number.

## Why it works

If the path has no cycle, the fast pointer reaches the end. If there is a cycle, the fast pointer laps the slow pointer and they land on the same node. Moving one and two steps is enough, because the gap between them shrinks by one node each loop until they meet. Starting one pointer back at the head after they meet gives the node where the cycle begins.

## Keywords

fast and slow, tortoise and hare, Floyd cycle detection, linked list cycle, middle of linked list, cycle start, happy number

## In this folder

- `easy`
- `medium`
- `hard`
