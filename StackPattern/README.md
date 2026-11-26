# Stack Pattern

A stack is last in, first out. You push an item, and the next pop returns that same item. Use it when the current value must wait until a later value arrives, then be resolved in reverse order.

## When this pattern fits

- Matching pairs: parentheses, tags, or any open token that must close later.
- The next greater or next smaller element on the left or the right.
- A monotonic stack: the values inside the stack stay sorted, so each new value can pop the ones it beats.
- A running minimum or maximum that must be available in O(1), as in a min stack.
- Nested ranges, such as the largest rectangle in a histogram.

## Why it works

Each item is stored until the item that "closes" it shows up. Because pop always removes the most recent unmatched item, nested and adjacent pairs stay in the right order. A monotonic stack keeps only the candidates that can still be an answer, so each index is pushed once and popped once.

## Keywords

stack, LIFO, push, pop, monotonic stack, next greater element, next smaller element, valid parentheses, nearest smaller, span

## In this folder

- `easy`
- `medium`
- `hard`
