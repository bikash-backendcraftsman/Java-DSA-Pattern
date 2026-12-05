# Check If N and Its Double Exist (LeetCode 1346) — Revision

Given an array of integers, return true when two **different indices** `i` and `j` satisfy `arr[i] == 2 * arr[j]`.

The Java for all three approaches is `Two Pointer Pattern/easy/CheckIfNAndItsDoubleExist.java`.

## 1. What this question is actually asking you to notice

Read the sentence again: *check if there <span style="color:red">exist</span> two indices, and one value is the <span style="color:red">double</span> of the other.*

Those two words are the real trigger. They say "I need to remember a value I already passed, then ask if its pair is here." That is <span style="color:red">Hashing</span>, specifically a <span style="color:red">HashSet</span>.

This statement does **not** say the array is sorted. It does **not** ask for O(1) extra memory. So <span style="color:red">Two Pointers</span> is not the pattern the words select. It is a second solution you choose when you are willing to sort and spend O(N log N) to avoid the set.

| Words in a future problem | Pattern they select | Do they appear in **this** problem? |
| :--- | :--- | :--- |
| <span style="color:red">exist</span>, <span style="color:red">pair</span>, <span style="color:red">two elements</span>, <span style="color:red">double</span>, seen before | <span style="color:red">Hashing</span> | Yes, except "seen before". That phrase is your thought, not the problem text. |
| <span style="color:red">sum equals</span> | <span style="color:red">Hashing</span>, usually Two Sum | No. Do not treat this question as a sum. The relation is `x == 2 * y`, not `x + y == target`. |
| <span style="color:red">sorted array</span>, <span style="color:red">O(1) space</span> | <span style="color:red">Two Pointers</span> | No. If you wait for those words here, you will miss the HashSet. |

Use the table this way: highlight the words that are printed in the problem. Name the pattern those words belong to. Only after that ask "do I have a reason to sort?"

## 2. Edge cases you must be able to say before you code

1. **One zero.** `[0]` is false. `0 == 2 * 0` needs a second index.
2. **Two zeros.** `[0, 0]` is true.
3. **Negatives.** `[-8, -4]` is true because `-8 == 2 * -4`. In Java, `-4 % 2 == 0`, so the even check still works. The array `[-2, 0, 10, -19, 4, 6, -8]` is **false**. `-4` and `-1` are not in it, so nothing in that array is twice another value. Do not invent a partner that the input does not contain.
4. **One element.** `[5]` is false. There is no second index.
5. **All odds.** `[1, 3, 5]` is false. An odd integer is never twice another integer. `5 / 2` in integer division is `2`, which is why the code may ask "is this even?" before it looks for the half.
6. **Overflow.** `Integer.MAX_VALUE * 2` does not fit in an `int`. Guard the multiply, or the set can match a wrapped negative and lie.

## 3. Which structure, and why

| Structure | Why it is used here | Why you would not use it |
| :--- | :--- | :--- |
| <span style="color:red">HashSet</span> | The question asks only "does it exist?". A set answers "have I seen this number?" in O(1) average time. One pass is O(N) time and O(N) space. This is the default. | The set does not keep the index. If the question changes to "return `i` and `j`", the set is the wrong tool. |
| <span style="color:red">HashMap</span> | Same lookup, plus the index. Pass 1 stores `value -> index`. Pass 2 checks that the double's index is not the current index. This is the Two Sum shape. | You pay for an index you never return. For a boolean, the set is enough. A map also keeps only one index per value, so two equal numbers collapse to the later index. That still works for "is there another index?", and it is a bad map if you needed every index. |
| Sorted array and <span style="color:red">Two Pointers</span> | After the array is ordered, the partner of `arr[i]` lies in one direction, so a pointer walks forward and never restarts. Extra memory can stay small. | The problem did not give you a sorted array. You sort it, which is O(N log N), slower than the set, and you change the caller's array. Java's `Arrays.sort` on an `int[]` also uses a little stack space. It is not a free O(1). |

## 4. Why two pointers are used here

They are used only after you decide to sort. The reason is the order, not a keyword in the prompt.

- Sorting makes the values monotonic. If you are looking for a **larger** double (`2 * arr[i]` when `arr[i] > 0`), that partner is somewhere to the right. Once `j` has passed a value that is too small, that index is useless for every later `i`, because later base values are even bigger. `j` only moves forward. The scan after the sort is O(N).
- A **negative** number's double is more negative, so it sits to the **left**. One pointer that only walks right cannot see it. A second pointer walks the left side, and it also only moves forward. That is why the code has `left` and `right`, not one pointer for every sign.
- **Zero** is its own double. Two zeros next to each other after the sort are the pair. You still require two indexes.
- You pick this when the constraint is memory, or when a later problem already hands you a sorted array. You do not pick it because the sentence says "exist" or "double". Those words belong to the set.

If the array can contain negatives and you only write `j` moving right looking for a larger value, `[-8, -4]` returns false. That is a wrong two-pointer solution. Say that out loud when you revise.

## 5. Approach 1 — one-pass HashSet

<span style="color:red">Pattern:</span> <span style="color:red">Hashing</span>. Time O(N). Space O(N).

As you walk, ask two questions before you store the current number: is `2 * num` already in the set, or is `num` even and is `num / 2` already in the set? If neither, store `num` for a later element.

```java
Set<Integer> seen = new HashSet<>();
for (int num : arr) {
    if (seen.contains(num * 2) || (num % 2 == 0 && seen.contains(num / 2))) {
        return true;
    }
    seen.add(num);
}
return false;
```

The multiply in that sketch can overflow. The method in the Java file refuses the multiply when `2 * num` does not fit in an `int`.

## 6. Approach 2 — two-pass HashMap

<span style="color:red">Pattern:</span> <span style="color:red">Hashing</span> with indexes. Time O(N). Space O(N).

Pass 1 stores each value and one index. Pass 2 looks up `arr[i] * 2` and rejects the case where that index is `i`. This is the same shape as Two Sum. Use it when the return value becomes the indexes, not when the return value is only true or false.

## 7. Approach 3 — sort, then two pointers

<span style="color:red">Pattern:</span> <span style="color:red">Two Pointers</span> after a sort you perform yourself. Time O(N log N). Extra space is the sort's own workspace.

`right` hunts a larger double and never moves backward. `left` hunts a smaller double on the negative side and never moves backward. See section 4 before you memorize the loops.

## 8. How to revise this until it sticks

1. Cover the code. Write the problem in one line, then say which **two words** selected the pattern: <span style="color:red">exist</span> and <span style="color:red">double</span>. Say the pattern name: <span style="color:red">HashSet</span>.
2. On paper, run `[0]`, `[0, 0]`, `[5]`, `[1, 3, 5]`, and `[-8, -4]` through the set. For each number, say "double already seen?" and "half already seen?" before you insert.
3. Say why the half check demands an even number. `5 / 2` is `2` in integer division, and `5` is not `2 * 2`.
4. Only then write the two-pointer version from memory, and say why `j` is allowed to move forward: the array is sorted, which **you** did, and the problem did not.
5. Next day, do not reopen this note first. Write the HashSet method. If you stall, reread only section 1, then try again.
6. Chain it: Two Sum (HashMap, return indexes), then a problem whose statement already says <span style="color:red">sorted</span> (that one starts as two pointers, with no set).
