# 16 - Segment Trees & Fenwick Trees

Total questions: **6**

Run any file directly (Java 11+):  `java Q01_FileName.java`

| # | Question | Key Idea | Complexity | Companies |
|---|----------|----------|------------|-----------|
| 1 | [Range Sum Query - Immutable  (LeetCode 303)](Q01_RangeSumQueryImmutable.java) | Prefix sums (no segment tree needed when there are no updates). | Time: O(n) build, O(1) per query   Space: O(n) | - |
| 2 | [Range Minimum Query (Segment Tree)](Q02_RangeMinimumQuery.java) | Segment tree: tree[node] = minimum of its segment. | Time: O(n) build, O(log n) per query   Space: O(4n) | Google |
| 3 | [Range Sum Query - Mutable  (LeetCode 307)](Q03_RangeSumQueryMutable.java) | Segment tree storing sums. update: go down to the leaf, change it, recompute sums on the way back up. | Time: O(log n) per operation   Space: O(4n) | Alibaba |
| 4 | [Create Sorted Array through Instructions  (LeetCode 1649)](Q04_CreateSortedArrayInstructions.java) | Fenwick Tree (Binary Indexed Tree) over values storing counts. | Time: O(n log maxValue)   Space: O(maxValue) | Samsung, Accolite |
| 5 | [Count of Range Sum  (LeetCode 327)](Q05_CountOfRangeSum.java) | Prefix sums P. Need pairs i < j with lower <= P[j] - P[i] <= upper. | Time: O(n log n)   Space: O(n) | Walmart |
| 6 | [Count of Smaller Numbers After Self  (LeetCode 315)](Q06_CountSmallerAfterSelf.java) | Fenwick Tree over value ranks. | Time: O(n log n)   Space: O(n) | Codenation, Google |
