# Kadens Pattern

Kadane's algorithm finds a contiguous subarray with the largest sum. Walk the array once. Keep the best sum that ends at the current index, and the best sum seen anywhere.

## When this pattern fits

- Maximum sum of a contiguous subarray.
- The same idea on a circular array, by combining the total sum with the minimum subarray.
- Maximum product subarray, where you also track the minimum product because a negative value can flip the sign.

## Why it works

At each index the best subarray either starts fresh at this value, or extends the best subarray that ended at the previous index. Extending is only useful when the running sum is still positive. If the running sum drops below zero, it cannot help any later index, so reset it. One pass is enough because every ending position is considered exactly once.

## Keywords

Kadane, maximum subarray, contiguous sum, running sum, reset when negative, maximum product subarray

## Edge cases

- All values are negative: the answer is the largest single value, not zero.
- An empty array has no subarray.
- A single element is already the answer.

## In this folder

- `easy`
- `medium`
- `hard`
