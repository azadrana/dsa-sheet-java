# 02 - Searching Algorithms

> Searching = finding where (or whether) a value exists. The most important one by far is
> **binary search**. Its idea ("throw away half each step") shows up in many interview problems.

## 1. Which search to use?

```
Is the data sorted?
 ├── No  → Linear search O(n)   (or put it in a HashSet for O(1) lookups)
 └── Yes → Binary search O(log n)
            ├── duplicates, need first/last?        → First/Last occurrence, lower/upper bound
            ├── size unknown / infinite?            → Exponential search
            ├── values evenly spread (1,2,3...)?    → Interpolation search (O(log log n) avg)
            └── array not sorted but ANSWER range is → Binary search on answer
```

## 2. All algorithms at a glance

| Algorithm | Needs sorted? | Time (worst) | Space | One-line idea | Code |
|-----------|---------------|--------------|-------|---------------|------|
| Linear | No | O(n) | O(1) | check every element | [LinearSearch](LinearSearch.java) |
| Binary | Yes | O(log n) | O(1) | compare with middle, drop half | [BinarySearch](BinarySearch.java) |
| First / Last / Lower / Upper bound | Yes | O(log n) | O(1) | on a match, keep searching left/right | [FirstLastOccurrence](FirstLastOccurrence.java) |
| Binary search on answer | answer range is monotonic | O(log range × check) | O(1) | binary search over possible answers | [BinarySearchOnAnswer](BinarySearchOnAnswer.java) |
| Jump | Yes | O(√n) | O(1) | jump √n steps, then linear scan | [JumpSearch](JumpSearch.java) |
| Interpolation | Yes + uniform | O(n) (avg O(log log n)) | O(1) | guess position by value | [InterpolationSearch](InterpolationSearch.java) |
| Exponential | Yes | O(log n) | O(1) | double the bound, then binary search | [ExponentialSearch](ExponentialSearch.java) |
| Ternary | unimodal | O(log n) | O(1) | two midpoints, drop a third | [TernarySearch](TernarySearch.java) |
| Java built-ins | depends | — | — | `Arrays.binarySearch`, `TreeSet.floor` ... | [JavaBuiltInSearch](JavaBuiltInSearch.java) |

## 3. Binary search: dry run

Find `23` in `[2, 5, 8, 12, 16, 23, 38, 56, 72, 91]`

| Step | left | right | mid | arr[mid] | Decision |
|------|------|-------|-----|----------|----------|
| 1 | 0 | 9 | 4 | 16 | 16 < 23 → go right, left = 5 |
| 2 | 5 | 9 | 7 | 56 | 56 > 23 → go left, right = 6 |
| 3 | 5 | 6 | 5 | 23 | found at index 5 |

10 elements, 3 steps. For 1 million elements it takes only ~20 steps.

## 4. The binary search template (memorize this)

```java
int left = 0, right = n - 1;
while (left <= right) {
    int mid = left + (right - left) / 2;   // never (left + right) / 2 → can overflow
    if (arr[mid] == target) return mid;
    else if (arr[mid] < target) left = mid + 1;
    else right = mid - 1;
}
return -1;
```

**"Find the first position where a condition becomes true" template** (lower bound, search on answer):

```java
int left = low, right = high;          // answer is somewhere in [low, high]
while (left < right) {
    int mid = left + (right - left) / 2;
    if (condition(mid)) right = mid;   // mid may be the answer, keep it
    else left = mid + 1;               // mid is definitely not the answer
}
return left;                           // left == right == first true
```

## 5. How to spot "binary search on answer"

The question asks for a **minimum of a maximum** or **maximum of a minimum**
("minimum capacity", "minimum speed", "maximum minimum distance"), and you can write a
`isPossible(x)` check in O(n). Practice in the sheet:

- [Koko / book allocation / aggressive cows / painter's partition](../../01-DSA-Sheet/04-Searching-Sorting/)

## 6. Common mistakes

- `mid = (left + right) / 2` overflows when `left + right > 2³¹-1`. Use `left + (right - left) / 2`.
- Mixing templates: `while (left <= right)` goes with `right = mid - 1`, and
  `while (left < right)` goes with `right = mid`. Mixing them gives infinite loops.
- Forgetting the array must be **sorted**.
- `Arrays.binarySearch` returns a **negative** number when not found, not always `-1`.

## 7. Interview questions

1. **Why is binary search O(log n)?** The range halves every step: n → n/2 → … → 1, which is log₂ n steps.
2. **Binary search on a linked list?** Possible but pointless: reaching the middle is O(n), so the total is O(n).
3. **Iterative or recursive?** Iterative uses O(1) space, recursive O(log n) stack. Prefer iterative.
4. **Search in a rotated sorted array?** At each mid, one half is always sorted. Check whether the target lies in that sorted half, and go there or to the other half.
5. **When is linear search better?** Small or unsorted data that you search once. Sorting first costs O(n log n).
6. **Interpolation vs binary?** Interpolation guesses the position from the value, so it is O(log log n) on uniform data but O(n) on skewed data.

## 8. Quick revision

- Unsorted → linear O(n). Sorted → binary O(log n).
- `mid = left + (right - left) / 2`.
- First/last occurrence: on a match, save the index and keep going left/right.
- lowerBound = first `>= x`, upperBound = first `> x`, count = upper − lower.
- Monotonic yes/no answer → binary search on the answer.
- Java: `Arrays.binarySearch`, `Collections.binarySearch`, `TreeSet.floor/ceiling`.
