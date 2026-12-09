# 09 - Dynamic Programming (DP)

> DP = **recursion + remembering answers**. If a recursive solution solves the same
> sub-problem again and again, store each answer the first time and reuse it.
> That turns exponential time into polynomial time.

## 1. When is it DP?

A problem is DP when it has both:

1. **Optimal substructure**: the best answer is built from best answers of smaller sub-problems.
2. **Overlapping sub-problems**: the same sub-problem appears many times in the recursion tree.

**Signals in the question:** "count the number of ways", "minimum / maximum cost",
"longest / shortest …", "is it possible to …", with choices at each step (take/skip, go right/down).

(Divide & conquer, like merge sort, also has substructure, but its sub-problems **don't overlap**,
so there is nothing to cache.)

## 2. Two ways to write DP

| | Memoization (top-down) | Tabulation (bottom-up) |
|---|------------------------|------------------------|
| How | recursion + cache (`memo[]`, `HashMap`) | loops filling `dp[]` from base cases |
| Thinking | natural, straight from the recursion | need to know the fill order |
| Computes | only the states actually needed | every state |
| Risk | stack overflow for deep recursion | none |
| Space optimization | hard | easy (keep only the previous row/values) |

**Interview strategy:** write the recursion, add memoization, then (if asked) convert to tabulation
and optimize space. [FibonacciFourWays.java](FibonacciFourWays.java) shows all 4 steps.

## 3. The 4-step recipe (use it on every problem)

1. **State**: define `dp[i]` (or `dp[i][j]`) **in words**. Example: "dp[i] = max money from houses 0..i".
2. **Transition**: how `dp[i]` comes from smaller states. Example: `max(dp[i-1], dp[i-2] + money[i])`.
3. **Base cases**: the smallest states. Example: `dp[0] = money[0]`.
4. **Answer**: where the final answer lives. Example: `dp[n-1]`, `dp[n][m]` or `max(dp)`.

## 4. Pattern map

| Pattern | State idea | Classic problems | Code |
|---------|-----------|------------------|------|
| Fibonacci-style | dp[i] from dp[i-1], dp[i-2] | climbing stairs, house robber, decode ways | [OneDimensionalDP](OneDimensionalDP.java) |
| Min/max over choices | dp[amount] from dp[amount − choice] | coin change (min coins), perfect squares | [OneDimensionalDP](OneDimensionalDP.java) |
| LIS | dp[i] = best ending at i | longest increasing subsequence, Russian dolls | [OneDimensionalDP](OneDimensionalDP.java) |
| Grid | dp[r][c] from top / left | unique paths, min path sum | [TwoDimensionalDP](TwoDimensionalDP.java) |
| Two strings | dp[i][j] on prefixes | LCS, edit distance, distinct subsequences | [TwoDimensionalDP](TwoDimensionalDP.java) |
| 0/1 knapsack | dp[capacity], loop high → low | knapsack, subset sum, partition equal subset, target sum | [KnapsackPatterns](KnapsackPatterns.java) |
| Unbounded knapsack | loop low → high | coin change ways, rod cutting | [KnapsackPatterns](KnapsackPatterns.java) |
| Interval DP | dp[i][j] on a range, try every split k | matrix chain multiplication, burst balloons, palindrome partitioning | sheet |
| DP on trees | answer per node from children | house robber III, tree diameter | sheet |
| Bitmask DP | dp[mask][i] | travelling salesman | sheet |

## 5. Worked example: house robber

`money = [2, 7, 9, 3, 1]`, you can't rob two neighbours.

| i | money[i] | skip (dp[i-1]) | take (dp[i-2] + money[i]) | dp[i] |
|---|----------|----------------|---------------------------|-------|
| 0 | 2 | — | — | 2 |
| 1 | 7 | 2 | 7 | 7 |
| 2 | 9 | 7 | 2 + 9 = 11 | 11 |
| 3 | 3 | 11 | 7 + 3 = 10 | 11 |
| 4 | 1 | 11 | 11 + 1 = 12 | **12** |

## 6. Common mistakes

- Not writing down what `dp[i]` **means**, which is where most bugs come from.
- Wrong loop direction in knapsack: 0/1 goes **high → low**, unbounded goes **low → high**.
- Coin change *ways*: put the coins loop **outside** to count combinations. Amount outside counts permutations.
- Off-by-one with string DP. Use size `n + 1` so that `dp[0]` means "empty prefix".
- Using `Integer.MAX_VALUE` as infinity and then adding 1 → overflow.

## 7. Interview questions

1. **DP vs greedy?** Greedy takes the best local choice and never reconsiders it, which is fast but only correct for some problems. DP tries all choices through sub-problems. Example: coin change with coins {1, 3, 4} and amount 6: greedy gives 4+1+1 (3 coins), DP finds 3+3 (2 coins).
2. **DP vs divide & conquer?** Both split the problem. DP is needed when sub-problems overlap.
3. **Memoization vs tabulation?** Top-down recursion with a cache vs bottom-up loops. Same complexity; tabulation avoids stack overflow and is easier to space-optimize.
4. **How do you reduce space in 2D DP?** If row i only needs row i−1, keep two rows (or one row, updated carefully).
5. **What is the complexity of a DP solution?** (number of states) × (work per state). Example: LCS has n·m states with O(1) work each, so O(n·m).

## 8. Practice

[14-Dynamic-Programming](../../01-DSA-Sheet/14-Dynamic-Programming/) has 54 questions, covering every pattern above.

## 9. Quick revision

- DP = overlapping sub-problems + optimal substructure.
- Recursion → memo → table → space-optimized.
- State, transition, base case, answer.
- 1D (stairs, robber, coins, LIS), 2D (grid, LCS, edit distance), knapsack (0/1 high→low, unbounded low→high).
- Complexity = states × transitions.
