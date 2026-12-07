# Monotonic Stack — Complete Pattern Documentation

Language for the code: Java. One master template, many dials. No separate template per problem.

## 1. The Foundation — What problem does it actually solve?

### 1.1 Start from the pain

For every index `i`, find the nearest element to the right that is greater than `a[i]`.

Brute force scans right from each `i` until it finds something bigger. That is O(n²).

Watch what is wasted on `a = [2, 1, 1, 1, 5]`:

```text
i = 0 (2): scan 1, 1, 1 → 5    (4 steps)
i = 1 (1): scan 1, 1 → 5       (3 steps)
i = 2 (1): scan 1 → 5          (2 steps)
i = 3 (1): 5                   (1 step)
```

`1, 1, 1` are scanned again and again, and they are nobody's answer. A monotonic stack exists to delete that repeated scan.

```mermaid
flowchart LR
    subgraph wasted [Repeated scans]
        A["i=0 sees 1, 1, 1, 5"]
        B["i=1 sees 1, 1, 5"]
        C["i=2 sees 1, 5"]
    end
    A --> B --> C
```

### 1.2 The one-line intuition

If a newer element dominates an older waiting element, the older one can never be anyone's answer again. Throw it away permanently.

Concrete case. Index 1 holds `1` and is waiting for something greater. Index 2 also holds `1`, and it is to the right. Any future value greater than index 1 is also greater than index 2, and index 2 is closer. Index 1 is useless for everyone from index 2 onward. Index 1 still needs its own answer, so the rule is:

* Elements whose answer is still unknown wait in a stack.
* A new element resolves some waiting elements. Pop them.
* Whatever survives the pop loop, the new element waits behind it.

Each pop is a permanent deletion. Total work is `n` pushes plus at most `n` pops, which is O(n).

### 1.3 Why a stack, and why monotonic?

**Stack.** The most recent unresolved element is the first one the new element can resolve. "Nearest" forces LIFO.

**Monotonic.** You do not force the order as a separate rule. The pop loop produces it. If `x` sits below `y` in the stack, `y` survived while `x` was pushed, so they are in sorted order. Monotonicity is the invariant, not the goal.

**Memorize this sentence.** The stack holds indices whose answer is still pending, in monotonic order.

Every monotonic-stack problem is that sentence with a different meaning of "answer."

### 1.4 Definition

A monotonic stack keeps its elements in non-increasing or non-decreasing order by popping elements that violate the order before each push. Each index is pushed once and popped at most once, so the time is O(n) and the extra space is O(n). It finds, for each element, the nearest greater or smaller element on the left or the right, and anything you can compute from those two boundaries.

## 2. The 4 Atomic Questions

Everything in the pattern is one question with two switches.

| Atomic | Meaning | Sweep | Pop when |
| :--- | :--- | :--- | :--- |
| NGE | Next greater, on the right | left to right | `a[i] > a[top]` |
| NSE | Next smaller, on the right | left to right | `a[i] < a[top]` |
| PGE | Previous greater, on the left | right to left | `a[i] > a[top]` |
| PSE | Previous smaller, on the left | right to left | `a[i] < a[top]` |

* Sweep direction chooses next versus previous.
* The comparison sign chooses greater versus smaller.

**Memory hook.** Sweep from the side you are asking about. Asking about the right means walk left to right. Asking about the left means walk right to left. The element that pops you is your answer.

**Stack shape.**

* Looking for greater: the stack is decreasing from bottom to top.
* Looking for smaller: the stack is increasing from bottom to top.

```mermaid
flowchart TB
    Q["For each index, who is nearest?"]
    Q --> D{"Which side?"}
    D -->|right| LTR["Sweep left to right: NGE or NSE"]
    D -->|left| RTL["Sweep right to left: PGE or PSE"]
    LTR --> S{"Greater or smaller?"}
    RTL --> S
    S -->|greater| G["Pop while a i is greater than a top"]
    S -->|smaller| SM["Pop while a i is smaller than a top"]
```

## 3. How to identify the pattern

### 3.1 Keyword dictionary

Any hit below raises the monotonic-stack flag.

| Category | Trigger words |
| :--- | :--- |
| Nearest / adjacency | next greater, next smaller, previous greater, nearest larger, first element to the left or right, closest, immediately before or after that satisfies |
| Visibility / blocking | can see, visible people or buildings, ocean view, blocked by, line of sight, taller in between, how many can watch |
| Boundaries / spans | span, stretch, consecutive days, widest, longest subarray where `a[i]` is the minimum or maximum, extend left and right while |
| Extremes over ranges | largest rectangle, max area, container, min-product, sum of subarray minimums or maximums or ranges, total strength |
| Waiting / time | days until warmer, wait until, next discount, price drop, how long until |
| Lexicographic greedy | smallest or largest subsequence, remove k digits or characters, most competitive, keep order and drop elements |
| Elimination / dominance | dominated, never useful again, annihilate, collision, remove if a bigger one appears later |
| Structural | Cartesian tree, max tree, min-heap-ordered BST from an array, range where this element is the minimum |

### 3.2 Structural signals, even with no keywords

* The answer is per index, and it depends on the nearest element that satisfies a comparison.
* The brute force is `for i`, then `for j = i ± 1`, with an early break on a comparison.
* A scan keeps re-comparing elements that can no longer win.
* You need the widest window in which `a[i]` is the minimum or the maximum. That window is PSE to NSE, or PGE to NGE.
* You need a sum over all subarrays that cares about the min or the max. That is the contribution technique.
* You are building an optimal subsequence, and a new element makes some chosen elements regrettable.

### 3.3 The six-question drill

Run this on any stack problem.

1. Is the answer per element, or per window, rather than one global value?
2. Does it ask for the nearest element that satisfies a comparison?
3. In brute force, do I rescan the same elements?
4. Can I prove: if `x` is dominated by a newer element, `x` is dead forever?
   * Yes: monotonic stack.
   * No, `x` may become useful again: not a monotonic stack. Think heap, deque, or segment tree.
5. Do I need to remove from the bottom or the front, because of expiry or a sliding window?
   * Yes: monotonic deque, not a stack.
6. Is the stack only recording history for undo, matching, or evaluation?
   * Yes: a plain stack. Parentheses, expressions, DFS, browser history. Not this pattern.

Question 4 decides it. A monotonic stack is legal only when dominance is irreversible.

### 3.4 Other stack families

| Smell | Family |
| :--- | :--- |
| Matching, nesting, balancing, `()[]{}` | Plain stack |
| Evaluate an expression, decode a string, calculator | Plain stack, sometimes with recursion |
| Undo, backtracking, DFS path, browser history | Plain stack |
| Min or max of the whole stack in O(1) | Paired stack, Min Stack |
| Nearest greater or smaller, spans, areas, subarray extremes | Monotonic stack |
| The same, but the window expires | Monotonic deque |
| Remove elements to make the lexicographically best result | Monotonic stack plus greedy |
| k-th largest or a global top-k, with no dominance | Heap |

### 3.5 Do not use a monotonic stack when

* A dominated element can become useful again. "Nearest element with `|a[i] - a[j]| < k`" is not an order-based dominance.
* The comparison is not a total order, or it is not transitive.
* You need arbitrary range queries with updates. Use a segment tree.
* The array is tiny, or one running maximum is enough. Buildings With an Ocean View is a suffix maximum. Do not build a stack for it.

## 4. The master template

One function answers the four atomics and also computes widths, areas, and contributions. It hands you the only three coordinates that matter:

```text
leftNeighbor  <  popped  <  resolver
```

```mermaid
flowchart LR
    L["leftNeighbor"] --> P["popped: the index being answered"]
    P --> R["resolver: the index that popped it"]
```

```java
public final class Mono {

    public static final int NONE = -1;

    @FunctionalInterface
    public interface Beats {
        boolean test(int incoming, int stackTop);
    }

    @FunctionalInterface
    public interface OnPop {
        void accept(int popped, int resolver, int leftNeighbor);
    }

    /**
     * The stack holds indices whose answer is still pending.
     *
     * order  : visit order. Left to right, right to left, or 0..2n-1 for a circle.
     * beats  : beats(incoming, top) means incoming resolves top, so pop top.
     * onPop  : called once per index.
     *          popped       = the index being resolved
     *          resolver     = the index that killed it, or NONE if it survived
     *          leftNeighbor = the index directly under it after the pop, or NONE
     *
     * Time O(n). Each index is pushed once and popped once.
     */
    public static void sweep(int n, int[] order, Beats beats, OnPop onPop) {
        int[] st = new int[n];
        int top = -1;

        for (int i : order) {
            while (top >= 0 && beats.test(i, st[top])) {
                int popped = st[top--];
                int left = (top >= 0) ? st[top] : NONE;
                onPop.accept(popped, i, left);
            }
            st[++top] = i;
        }
        for (int k = top; k >= 0; k--) {
            int left = (k > 0) ? st[k - 1] : NONE;
            onPop.accept(st[k], NONE, left);
        }
    }
}
```

### 4.1 The dial sheet

Same engine. Different settings.

| Want | `order` | `beats(i, top)` | Read the answer from |
| :--- | :--- | :--- | :--- |
| Next greater, strict | `0 .. n-1` | `a[i] > a[top]` | `resolver` |
| Next greater, non-strict | `0 .. n-1` | `a[i] >= a[top]` | `resolver` |
| Next smaller | `0 .. n-1` | `a[i] < a[top]` | `resolver` |
| Previous greater | `n-1 .. 0` | `a[i] > a[top]` | `resolver` |
| Previous smaller | `n-1 .. 0` | `a[i] < a[top]` | `resolver` |
| Distance or span | any | any | `resolver - popped` |
| Width where `a[i]` is the minimum | left to right | `a[i] < a[top]` | `resolver - leftNeighbor - 1` |
| Histogram area | left to right | `a[i] < a[top]`, survivor resolver = `n` | `a[popped] * width` |
| Contribution over subarrays | left to right | one side strict, the other non-strict | `(popped - left) * (resolver - popped)` |
| Circular | `0 .. 2n-1`, use `i % n` | any | `resolver` |

### 4.2 Two ways to read the answer

**Style A, answer on pop.** The popped index gets its answer from the incoming index. Use this for next-element questions, areas, and contributions. That is the engine above.

**Style B, answer on push.** After the pop loop, `st[top]` is the previous greater or previous smaller of `i`. No second sweep.

```java
while (top >= 0 && beats.test(i, st[top])) {
    top--;
}
if (top >= 0) {
    prev[i] = st[top];
}
st[++top] = i;
```

A left-to-right sweep can do both. Previous is available on push. Next is available on pop. One pass, two arrays. Most hard problems are "I need both boundaries."

### 4.3 Strict versus non-strict

This is the highest-frequency bug.

| Goal | Setting |
| :--- | :--- |
| Next strictly greater | pop on `>` |
| Next greater or equal | pop on `>=` |
| Counting subarrays, or sum of minimums | left boundary strict, right boundary non-strict, or the reverse. Pick one convention. Do not mix them. |
| Histogram, maximum area | either works for the maximum. A later duplicate can take the full width. |

Why the counting rule is asymmetric. On `[2, 2]`, strict on both sides leaves the subarray `[2, 2]` with no owner. Non-strict on both sides gives it two owners. One strict side and one loose side assigns exactly one owner.

### 4.4 Boundary defaults

| Situation | Default |
| :--- | :--- |
| No next greater or smaller | `-1` as an index, or `n` as a right boundary for widths |
| No previous greater or smaller | `-1` as a left boundary for widths |
| Histogram | append `0`, or drain the stack with resolver = `n` |

Using `n` and `-1` as virtual boundaries removes the empty-stack special case from the width formula:

```text
width = right - left - 1
right = n when unresolved
left  = -1 when there is no left neighbor
```

That is why the engine passes `NONE`.

## 5. The variations catalogue

Same template. A variation is which dial changes, plus any extra state you carry. Thirty variations, one engine.

### Group A — Atomic and shape

| ID | Variation | What changes | Problems |
| :--- | :--- | :--- | :--- |
| V1 | The four atomics | direction and comparison sign | 496, 1475, 739 |
| V2 | Value stack versus index stack | store the index by default. Store the value only when distance is irrelevant | 496 |
| V3 | Strict versus non-strict | `>` versus `>=` | 907, 2104, 2818 |
| V4 | Distance or span | `resolver - popped` | 739, 901 |
| V5 | Both boundaries in one pass | Style A and Style B together | 84, 907, 1856, 2334 |
| V6 | Drain the survivors | resolver = `n` | 84, 85, 2866 |
| V7 | Circular array | iterate `2n`, use `i % n`, record answers only for the first `n` | 503, 918 |

### Group B — What the cell holds

| ID | Variation | Cell | Why |
| :--- | :--- | :--- | :--- |
| V8 | Index, the default | `int` | distances, widths, boundaries |
| V9 | Value plus count or width | a pair, or a small record | collapse equal runs. 901, 1130, 2281 |
| V10 | Value, index, and a running prefix | three ints | a prefix or DP value rides along. 1124, 862 |
| V11 | Value, `inStack`, and a frequency array | stack plus two helper arrays | lexicographic greedy, V16 in the greedy group |

### Group C — What you compute on pop

| ID | Variation | Formula on pop | Problems |
| :--- | :--- | :--- | :--- |
| V12 | Width and area | `h[popped] * (resolver - leftNeighbor - 1)` | 84, 85, 1793, 2866 |
| V13 | Contribution | `(popped - left) * (resolver - popped)`, times `a[popped]` | 907, 2104, 1856, 2281, 2818, 891 |
| V14 | Water | `width * (min(h[left], h[resolver]) - h[popped])` | 42. 407 is the 2D heap version |
| V15 | Greedy merge cost | `mid * min(left, resolver)` | 1130 |
| V16 | Visibility | a popped element and its resolver can see each other | 1944, 1019 |

### Group D — Greedy sequence building

| ID | Variation | Extra state | Problems |
| :--- | :--- | :--- | :--- |
| V17 | Remove `k` to optimize lexicographic order | a budget `k` | 402, 1673 |
| V18 | Remove duplicates, keep the best order | remaining frequency and `inStack`. Pop only if the character appears again | 316, 1081 |
| V19 | Merge two best subsequences | one monotonic stack per array, then merge | 321 |
| V20 | Reverse scan with a best-so-far | scan right to left, keep `maxSeen` and a stack | 456 |
| V21 | Decreasing stack, then a reverse two-pointer scan | build left to right, consume right to left | 962 |

### Group E — When the structure changes

| ID | Variation | When you are forced | Problems |
| :--- | :--- | :--- | :--- |
| V22 | Monotonic deque, evict the front | a window expires | 239, 1438, 2398 |
| V23 | Deque over prefix sums | the constraint is on a sum, and values may be negative | 862, 1124 |
| V24 | Deque plus DP | `dp[i] = a[i] + max(dp in a window)` | 1425, 1696 |
| V25 | Two monotonic stacks | second next greater, or layered conditions | 2454 |
| V26 | Monotonic stack plus binary search | the stack is sorted, and you need the first element `<= x` inside it | 1856-style, 2281, offline queries |
| V27 | Offline queries sorted by a threshold | many queries of the form "largest area with height at least h" | histogram query variants |
| V28 | Cartesian tree | you need the full hierarchy of who dominates whom | 654 |
| V29 | Compress 2D into 1D | a matrix becomes a histogram per row | 85, 1504 |
| V30 | Collision stack, not strictly monotonic | two directions can destroy each other | 735, 1047 |

### Group F — Same code, different input

* Heights, temperatures, prices, speeds, scores.
* Prefix sums instead of the raw array (V23).
* A linked list copied into an array, then indices (1019).
* A string, compared with `charAt` (V18).
* A derived array, such as a count of prime factors, then a contribution (2818).
* A histogram built per row of a matrix (V29).

The notes you keep are `Mono.sweep`, the dial table, and a checklist of extra state. Do not keep a new file per problem.

## 6. When the stack is not enough

### 6.1 Decision table

| Requirement | Structure | Reason |
| :--- | :--- | :--- |
| Nearest greater or smaller, no window | Array-backed monotonic stack | Dominance is permanent. O(n). |
| The same, plus a sliding window or expiry | Array-backed monotonic deque | You must delete the front. A stack cannot delete its bottom. |
| The same, plus a constraint on a prefix-sum difference | Deque over prefix sums | The monotonic key is the prefix value. |
| A dominated element can revive, or you need the k-th extreme | Heap | There is no permanent dominance. |
| Nearest element whose value lies in a range, not simply greater or smaller | `TreeMap` or an ordered set | You need order statistics. |
| Arbitrary range min or max, with point updates, online | Segment tree or Fenwick | A stack is offline. |
| Static range min or max, many queries, no updates | Sparse table | Precompute, then O(1) query. |
| Next greater, but jumping is allowed | DP: `j = nge[j]` | Amortized, no extra stack. |
| Process the largest first and merge regions | Sort plus union-find | Reverse-order thinking. |
| Only one global extreme on the left or the right | A running variable | A stack is too much. |
| 2D rain water | Heap plus a visited set | Dominance is no longer one-dimensional. |

```mermaid
flowchart TD
    A["Nearest greater or smaller?"] -->|no, and dominance is not permanent| H["Heap, tree, or segment tree"]
    A -->|yes| B{"Does an old index expire?"}
    B -->|yes, window or prefix constraint| D["Monotonic deque"]
    B -->|no| S["Monotonic stack"]
```

### 6.2 Java choices

```java
// 1. Array-backed stack. Default. Fastest.
int[] st = new int[n];
int top = -1;
st[++top] = i;
int peek = st[top];
top--;

// 2. ArrayDeque. Convenient, but every index is boxed. Avoid it in a tight loop.
Deque<Integer> dq = new ArrayDeque<>();
dq.push(i);
int peekDeque = dq.peek();
dq.pop();

// 3. Array-backed deque, for V22 to V24.
int[] window = new int[n];
int head = 0;
int tail = 0;
window[tail++] = i;
int front = window[head];
int back = window[tail - 1];
head++;
tail--;
```

Do not use `java.util.Stack`. It is synchronized and slow. Do not use `LinkedList` as the stack. Pointer chasing wastes cache.

Java notes:

* Store indices, not values. Losing the index causes most of the bugs.
* An array-backed stack allocates nothing during the sweep and does not box.
* Prefer `int[]` over pairs unless you truly need V9 or V10.
* Stay iterative. Recursion can overflow around 10⁵ to 10⁶ frames.
* Accumulate contribution answers in a `long`. Apply `% 1_000_000_007` at the end, not before a multiply, and not inside a comparison.
* Cast before the multiply: `(long) (popped - left) * (resolver - popped)`.

### 6.3 The ladder for "next greater"

| Approach | Time | Space | Note |
| :--- | :--- | :--- | :--- |
| Nested loops | O(n²) | O(1) | Say it, then discard it. |
| Jump DP: `j = i + 1; while (a[j] <= a[i]) j = nge[j]` | about O(n) amortized | O(n) | Rarely the expected answer. |
| Monotonic stack, one pass, answer on pop | O(n) | O(n) | The standard answer. |
| Two passes, previous then next | O(n) | O(n) | Clearer when you need both boundaries. |
| Sort plus union-find, offline | O(n log n) | O(n) | Only when queries force it. |
| Segment tree | O(n log n) | O(n) | Only when there are updates. |

Interview order: brute force, name the repeated scan, prove dominance, monotonic stack, complexity, edge cases. The dominance proof is what separates memory from understanding.

## 7. Eight steps on an unseen problem

1. Restate it per index. "For each `i`, I need ______."
2. Write the brute force in your head and mark which comparisons repeat.
3. Ask whether a newer element permanently kills an older candidate. Formally: if `j > i` and `a[j] >= a[i]`, is `i` ever an answer for some `k > j`? No means a monotonic stack.
4. Choose the two dials: sweep direction, then greater versus smaller.
5. Choose strictness from the duplicate rule. Does an equal value count as an answer?
6. Choose the cell: an index, a value plus a count, or an index plus a prefix.
7. Choose when to compute.
   * Only the nearest element: on push for previous, on pop for next.
   * A width, area, count, or cost: on pop, using left, popped, and resolver.
   * A value over all subarrays: the contribution formula.
8. Drain leftovers with resolver = `n` or `-1`. Check the empty array and the single-element array.

### The leap in step 7

"Sum of minimums of all subarrays."

Enumerating subarrays is O(n²) or O(n³). Flip the question. For each element, how many subarrays have this element as the minimum?

It is the minimum exactly on the open interval from PSE(`i`) to NSE(`i`).

```text
choices on the left  = i - PSE(i)
choices on the right = NSE(i) - i
answer += a[i] * (i - PSE) * (NSE - i)
```

Both boundaries come from one left-to-right sweep. Strictness is asymmetric so each subarray has one owner.

**The unlock.** Stop iterating over ranges. Iterate over elements and count the ranges they own.

## 8. Bug checklist

Read this before you submit.

* Stored values instead of indices, so distance and width are impossible.
* Wrong strictness on duplicates, so a count is doubled or zero.
* Width computed as `i - popped` instead of `resolver - leftNeighbor - 1`.
* Read `leftNeighbor` before the pop instead of after it.
* Forgot to drain survivors, so the tail has no answer.
* Histogram forgot the virtual `0`, or forgot resolver = `n`.
* Circular loop ran `2n` steps but pushed an index that was already answered, or wrote the answer twice.
* Deque forgot the front expiry check `index < i - k + 1`. That check is why you left the stack.
* Lexicographic greedy popped a character that never appears again, or forgot to spend the leftover budget `k` from the end.
* Modulo applied to a count before multiplication, or an `int` overflowed.
* Used `>=` where the problem wanted strictly greater. Warmer is not equal.
* Assumed the stack is sorted by index value. Indices increase because of the sweep. The monotonic part is `a[index]`.
* Used a monotonic stack where dominance is not permanent.

**Canonical trace.** Run `[3, 1, 2, 2, 4]` by hand. The duplicate and the late maximum exercise every dial.

## 9. How to revise and retain

### 9.1 One page, not thirty solutions

Keep this file as the page:

1. The invariant sentence.
2. The dominance proof, in two lines.
3. The compass: four atomics = direction times sign.
4. `Mono.sweep`.
5. The dial sheet.
6. The variation index V1–V30.
7. The formula box.
8. The bug checklist.
9. A dated error log, one line per mistake.

### 9.2 Formula box

```text
left  = PSE(i), or -1
right = NSE(i), or n

width                 = right - left - 1
area                  = a[i] * width
subarrays owned       = (i - left) * (right - i)
water on pop          = (right - left - 1) * (min(a[left], a[right]) - a[i])
next or prev distance = resolver - i
```

### 9.3 Schedule

| When | Task | Time |
| :--- | :--- | :--- |
| Day 0 | Read this note. Write `Mono.sweep` from scratch. Solve all four atomics in one file. | 90 min |
| Day 1 | Blank page: invariant, compass, formula box. Rewrite `Mono.sweep` without looking. | 20 min |
| Day 2 | 739, 901, 84 | 60 min |
| Day 4 | 907 and 2104. Derive the counting formula on paper first. | 60 min |
| Day 7 | 85 and 42. Rewrite the template from a blank file. | 60 min |
| Day 10 | 402 and 316 | 60 min |
| Day 14 | 239, 862, 1425 | 75 min |
| Day 21 | 503, 456, 962, 2454 | 75 min |
| Day 30 | Recognition drill, then 2281, 2818, 1130 | 90 min |
| Monthly | One timed problem from each group A–E, 20 minutes each | 100 min |

### 9.4 Recognition drill

Once a week, open 25 to 30 statements and do not code them. For each, in 30 seconds, write one line:

```text
pattern? | direction | sign | strict? | payload | push or pop | variation id
```

Then check the tags. Target: 25 of 30 correct in 15 minutes.

### 9.5 What actually sticks

* Say the invariant before you code. If you cannot say what is pending, you do not understand the problem yet.
* Solve every practice problem by setting dials on `Mono.sweep`. If you cannot, add a row to section 5. Do not add a new file.
* Explain, in three sentences, why a popped element is never needed again. Do it for greater, then derive it again for smaller.
* Once per group, trace five elements on paper. Columns: `i`, stack, pops, answer.
* Keep an error log, not a solution log. One line: date, problem, the bug, the fix. Reread only that log before an interview.
* For each variation, ask what happens if you sweep the other way, and what happens if you flip the sign. The four atomics collapse into one idea.
* After day 14, mix these problems with sliding window, heap, and DP in the same session. Blocked practice feels fluent and retains poorly.
* Write a ten-line "how I spot this in 30 seconds" note in your own words. Rewrite it monthly from memory.
* Time-box classification at three minutes, then code. If classification took more than five minutes, log a recognition failure and add that statement to next week's drill.

### 9.6 You own the pattern when

* You can write `Mono.sweep` from a blank file in under four minutes.
* You can state the dominance proof for greater and for smaller.
* You can derive `(i - left) * (right - i)` on paper.
* You can say why 239 needs a deque and 739 needs a stack.
* You can state the strict and loose sides for counting, and why they differ.
* You can classify an unseen statement in under 60 seconds using section 3.3.
* You can name three problems where a monotonic stack is the wrong tool.

## 10. Practice ladder

Each stage adds one dial. Use the same template file the whole way.

| Stage | Variation | Problems |
| :--- | :--- | :--- |
| 1 | V1, V2, V4 | 496, 1475, 739 |
| 2 | V9 | 901 |
| 3 | V5, V6, V12 | 84, 1793 |
| 4 | V3, V13 | 907, 2104, 1856 |
| 5 | V14 | 42 |
| 6 | V29 | 85 |
| 7 | V7 | 503 |
| 8 | V17, V18 | 402, 316, 1673 |
| 9 | V22, V23, V24 | 239, 862, 1425, 1696 |
| 10 | V20, V21, V25 | 456, 962, 2454, 1124 |
| 11 | V15, V16, V28 | 1130, 1944, 654 |
| 12 | V13 hard, V26, V27 | 2281, 2818, 2334 |
| 13 | V30, the edge of the pattern | 735, 1047, 321 |
| 14 | Calibration: do not use the stack | 1762 is a suffix maximum. 407 is a heap, not a stack. |

## 11. The 60-second interview script

Brute force is O(n²) because it rescans elements that can no longer be answers. While scanning left to right, if the current element is greater than a pending element, it resolves that element permanently. Any pending element below it is smaller, so it is dominated forever. Pending indices stay in a decreasing stack. Each index is pushed once and popped once, so the time is O(n) and the extra space is O(n). On each pop the triple is left neighbor, popped index, and resolver. Those three coordinates give both boundaries, so width, area, and contribution come from the pop. For a strict next greater, pop on `>`. For counting, keep the left boundary strict and the right boundary loose, so every subarray has one owner. Unresolved indices are drained with a virtual boundary at `n`.

Three sentences to keep:

1. The stack holds indices whose answer is still pending, in monotonic order.
2. A monotonic stack is legal only when dominance is permanent.
3. On pop you get left, popped, and resolver. Every width, area, count, and cost in this pattern comes from those three.
