# 01 - Time & Space Complexity (Big-O)

> Big-O tells you **how the running time (or memory) grows when the input gets bigger**.
> It is the first thing an interviewer asks after you write a solution.

## 1. What is it? (simple words)

Imagine searching for a friend's name:

- In an **unsorted list of 1,000 names** you may have to read all 1,000 → work grows with `n` → **O(n)**.
- In a **sorted phone book** you open the middle, throw away half, repeat → about 10 steps for 1,000 names → **O(log n)**.
- Looking up a **saved contact by exact name** in your phone is instant → **O(1)**.

Big-O ignores the exact machine speed and only keeps the **growth rate**.

## 2. Rules for calculating Big-O

| Rule | Example | Result |
|------|---------|--------|
| Drop constants | `2n + 5` | O(n) |
| Keep only the biggest term | `n² + n + 100` | O(n²) |
| Loops one after another → **add** | loop n, then loop m | O(n + m) |
| Loop inside loop → **multiply** | loop n inside loop n | O(n²) |
| Input halves each step | binary search | O(log n) |
| Different inputs → different letters | loop over `a` then `b` | O(a + b), not O(n) |

## 3. Common complexities (fastest → slowest)

| Big-O | Name | Typical example | n = 10⁶ steps (approx.) |
|-------|------|-----------------|-------------------------|
| O(1) | Constant | array index, HashMap get | 1 |
| O(log n) | Logarithmic | binary search | 20 |
| O(n) | Linear | one loop | 10⁶ |
| O(n log n) | Linearithmic | merge sort, `Arrays.sort` | 2·10⁷ |
| O(n²) | Quadratic | two nested loops | 10¹² (too slow) |
| O(2ⁿ) | Exponential | all subsets | impossible |
| O(n!) | Factorial | all permutations | impossible |

**Rule of thumb for interviews / online judges:** about **10⁸ simple operations ≈ 1 second**.

| Input size `n` | Complexity that fits |
|----------------|----------------------|
| ≤ 10 | O(n!) |
| ≤ 20 | O(2ⁿ) |
| ≤ 500 | O(n³) |
| ≤ 10⁴ | O(n²) |
| ≤ 10⁶ | O(n log n) |
| ≤ 10⁸ | O(n) |
| bigger | O(log n) or O(1) |

So **read the constraints first**. They tell you which approach is expected.

## 4. Space complexity

Extra memory your algorithm uses **apart from the input**.

- A few variables → O(1)
- A new array/HashMap of size n → O(n)
- A 2D dp table n × m → O(n·m)
- **Recursion uses stack space**: depth `d` → O(d). Recursive binary search is O(log n) space; iterative is O(1).

## 5. Best, average, worst case

| Case | Meaning | Quick sort example |
|------|---------|--------------------|
| Best (Ω) | luckiest input | O(n log n) |
| Average (Θ) | typical input | O(n log n) |
| Worst (O) | unluckiest input | O(n²) (already sorted + bad pivot) |

In interviews, "complexity" usually means **worst case** unless you say otherwise.

**Amortized O(1):** `ArrayList.add` is usually O(1), but sometimes it copies the whole array (O(n)).
Averaged over many adds it is still O(1) per add.

## 6. Code

[ComplexityExamples.java](ComplexityExamples.java) has one small method for each complexity class,
and counts the steps so you can see the growth.

```bash
java 02-DSA-Fundamentals/01-Complexity/ComplexityExamples.java
```

## 7. Common mistakes

- Saying a loop of `i = i * 2` is O(n). It is **O(log n)**.
- Forgetting that `String +` inside a loop is O(n²) in total (each `+` copies the string). Use `StringBuilder`.
- Forgetting hidden costs: `list.contains()` on an ArrayList is O(n), `substring` is O(length).
- Forgetting recursion stack space.

## 8. Interview questions

1. **Complexity of nested loops where the inner runs `i` times (`j < i`)?**
   1 + 2 + … + n = n(n+1)/2 → O(n²).
2. **Why is binary search O(log n)?** Each step halves the range: n → n/2 → n/4 … → 1, which takes log₂ n steps.
3. **Is O(2n) faster than O(n)?** Both are O(n). Big-O drops constants; in practice 2n is about twice as slow.
4. **HashMap get complexity?** O(1) average. Worst case O(log n) in Java 8+, because a bucket with many collisions turns into a red-black tree.
5. **Complexity of recursive Fibonacci?** O(2ⁿ) time, O(n) stack space. With memoization it becomes O(n).

## 9. Quick revision

- Big-O = growth rate; drop constants and smaller terms.
- Sequential → add, nested → multiply, halving → log n.
- 10⁸ operations ≈ 1 second; the constraints hint at the approach.
- Space counts extra memory, **including the recursion stack**.
- Know the complexity of common Java operations (see table below).

| Java operation | Complexity |
|----------------|------------|
| `array[i]`, `ArrayList.get(i)` | O(1) |
| `ArrayList.add(x)` | O(1) amortized |
| `ArrayList.add(0, x)` / `remove(0)` | O(n) |
| `LinkedList.addFirst / removeFirst` | O(1) |
| `HashMap / HashSet get, put, contains` | O(1) average |
| `TreeMap / TreeSet get, put, floor, ceiling` | O(log n) |
| `PriorityQueue offer / poll` | O(log n), `peek` O(1) |
| `Arrays.sort`, `Collections.sort` | O(n log n) |
| `String.charAt` | O(1) |
| `String.substring`, `indexOf`, `equals` | O(n) |
