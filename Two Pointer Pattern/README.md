# Two Pointer Pattern

Keep two indexes in the same array or string and move them according to a rule. They either start at opposite ends and walk toward each other, or start together and walk in the same direction at different speeds of progress.

## When this pattern fits

- The array is sorted and you need a pair with a target sum.
- You compare the ends, as in a palindrome or the container with the most water.
- You compact the array in place, such as removing duplicates from a sorted array.
- One pointer reads every element and the other writes only the elements you keep.

## Why it works

A sorted array makes the move obvious: if the sum is too small, advance the left pointer; if it is too large, retreat the right pointer. Each step throws away a whole row of pairs that cannot be better, so you do not check every combination. The same idea works in place when one pointer is the reader and the other is the writer.

## Keywords

two pointers, left and right, sorted array, pair sum, opposite ends, in place, reader and writer, palindrome

## In this folder

- `easy`
- `medium`
- `hard`
