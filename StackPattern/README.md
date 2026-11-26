# Stack Pattern

Array-based stack. Last in, first out. The implementation lives in `src/main/java/com/technostack/easy/Stack_Using_Array.java`. `medium` and `hard` are ready for the next problems.

## High-level achievement

This is an object-oriented stack built from an array, not from `java.util.Stack`. It follows LIFO: the last value pushed is the first value popped.

## How this was built

The class was refined one step at a time:

1. **State.** An array holds the values. `top` starts at `-1`. That pair is the whole state.
2. **One operation at a time.** `push`, then `pop`, then `peek`.
3. **Boundaries.** Full stack and empty stack were handled before the happy path was trusted.
4. **Fixes along the way.** The fields are instance fields, not locals that disappear when the method returns. `if (isEmpty());` with a semicolon would skip the check; the semicolon is not there.

## Concepts in this class

- **Empty stack.** `top = -1` means there is no element. After a successful push or pop, `top` points at the current top element, not at the next free slot.
- **Overflow.** `top == data.length - 1` means the array is full. Push checks this before it writes, so it does not throw `ArrayIndexOutOfBoundsException`.
- **Underflow.** `isEmpty()` is checked before pop and peek, so the code never reads `data[-1]`.
- **Encapsulation.** `data` and `top` are private. Callers use `push`, `pop`, `peek`, and `isEmpty`.
- **Fail fast.** An illegal operation throws immediately. Full and empty are illegal *states*, so the exception is `IllegalStateException`.

## Complexity

| Operation | Time | Extra space |
| --- | --- | --- |
| `push` | O(1) | none |
| `pop` | O(1) | none |
| `peek` | O(1) | none |
| `isEmpty` | O(1) | none |

The array length is fixed by the constructor. A push on a full stack does not grow the array. It rejects the value.

## Reference code

```java
package com.technostack.easy;

public class Stack_Using_Array {
    private int[] data;
    private int top;

    public Stack_Using_Array(int capacity) {
        this.data = new int[capacity];
        this.top = -1;
    }

    public void push(int value) {
        if (this.top == this.data.length - 1) {
            throw new IllegalStateException("Stack is full. Cant insert more elements.");
        }
        this.top++;
        this.data[this.top] = value;
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is Empty");
        }
        int currentSavedValue = this.data[this.top];
        this.top--;
        return currentSavedValue;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return this.data[this.top];
    }

    public boolean isEmpty() {
        return this.top == -1;
    }
}
```

## Revision

1. In a few days, write this class on a blank file from memory. If you stall, read only the concept list above, then try again.
2. Say it out loud the way you would in an LLD interview: why `top` starts at `-1`, and what push and pop do when the stack is full or empty.
3. The private fields and the public methods are the same split you will use for a Spring service: callers never touch the stored state directly.

## Keywords

stack, LIFO, array stack, top pointer, overflow, underflow, encapsulation, fail fast, `IllegalStateException`
