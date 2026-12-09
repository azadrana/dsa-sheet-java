# 04 - Recursion & Backtracking

> Recursion = solve a problem using the answer to a **smaller version of the same problem**.
> Backtracking = recursion that **tries a choice, explores, then undoes it** to try the next.
> Trees, graphs (DFS), divide & conquer and DP are all built on recursion.

## 1. How to think recursively (3 steps)

1. **Base case**: what is the smallest input whose answer I know directly? (`n == 0`, empty string, leaf node)
2. **Assume** the function already works for a smaller input (trust it, don't trace it).
3. **Build** the answer for `n` from the smaller answer.

```
factorial(4) = 4 * factorial(3)
                   = 3 * factorial(2)
                         = 2 * factorial(1)
                               = 1          ← base case
               then results return upward: 1 → 2 → 6 → 24
```

## 2. The call stack

Each call gets its own **stack frame** (its own copy of local variables). Frames pile up until a
base case is reached, then pop off one by one. Recursion depth `d` → **O(d) extra space**.
Too deep (about 10⁴ to 10⁵ frames in Java) → `StackOverflowError`.

**Head vs tail position:**
- Work **before** the recursive call runs on the way down (`printDescending`: 5 4 3 2 1).
- Work **after** the call runs on the way back up (`printAscending`: 1 2 3 4 5).

## 3. Recursion patterns

| Pattern | Recurrence | Calls | Example |
|---------|-----------|-------|---------|
| Linear | f(n) → f(n-1) | n | factorial, sum of digits |
| Halving | f(n) → f(n/2) | log n | fast power, binary search |
| Two branches | f(n) → f(n-1) + f(n-2) | 2ⁿ | naive Fibonacci (fix with DP) |
| Divide & conquer | f(n) → 2·f(n/2) + O(n) | n log n work | merge sort |
| Pick / skip | for each element 2 choices | 2ⁿ | subsets |
| Choose unused | n, n-1, n-2 … choices | n! | permutations |

## 4. Backtracking template

```java
void backtrack(state) {
    if (isComplete(state)) { result.add(copy(state)); return; }
    for (choice : choices) {
        if (!isValid(choice)) continue;   // pruning
        make(choice);
        backtrack(nextState);
        undo(choice);                     // restore state for the next choice
    }
}
```

**Always add a copy** (`new ArrayList<>(current)`). `current` keeps changing after you add it.

## 5. Code in this folder

| File | What it teaches |
|------|-----------------|
| [RecursionBasics](RecursionBasics.java) | print, factorial, sum of digits, fast power, reverse, palindrome, sorted check, GCD |
| [TowerOfHanoi](TowerOfHanoi.java) | trusting the recursion, 2ⁿ − 1 moves |
| [SubsetsPermutations](SubsetsPermutations.java) | pick/skip subsets, permutations with `used[]`, combinations with `start` |
| [BacktrackingTemplate](BacktrackingTemplate.java) | template + pruning (combination sum) |

Harder problems (N-Queens, Sudoku, word search, rat in a maze …):
[01-DSA-Sheet/05-Backtracking](../../01-DSA-Sheet/05-Backtracking/)

## 6. Common mistakes

- Missing or wrong base case → infinite recursion → `StackOverflowError`.
- Not making progress (calling `f(n)` from `f(n)`).
- Forgetting to undo the choice in backtracking.
- Adding `current` itself instead of a copy, which leaves the result full of empty lists.
- Recomputing the same sub-problem (Fibonacci). If sub-problems repeat, add memoization (DP).

## 7. Interview questions

1. **Recursion vs iteration?** Recursion is shorter for tree-like problems but uses O(depth) stack and has call overhead. Any recursion can be turned into a loop with an explicit stack.
2. **What is tail recursion?** The recursive call is the last thing the method does. Some languages optimize it into a loop; **Java does not**.
3. **How many subsets / permutations?** 2ⁿ subsets, n! permutations.
4. **Backtracking vs brute force?** Both explore choices, but backtracking **prunes** invalid branches early, so it does far less work in practice.
5. **When does recursion become DP?** When the same sub-problems are solved again and again (overlapping sub-problems). Cache their results.

## 8. Quick revision

- Base case + smaller problem + combine.
- Stack space = recursion depth.
- Subsets: pick/skip → 2ⁿ. Permutations: `used[]` → n!. Combinations: `start` index.
- Backtracking: choose → explore → **undo**. Add a **copy** of the answer.
- Overlapping sub-problems → memoize → DP.
