/*
 * Q3. Range Sum Query - Mutable  (LeetCode 307)
 * Companies: Alibaba
 *
 * Problem : Support update(index, value) and sumRange(l, r) efficiently.
 * Example : [1, 3, 5]: sum(0,2) = 9; update(1, 2); sum(0,2) = 8
 *
 * Approach: Segment tree storing sums.
 *   update: go down to the leaf, change it, recompute sums on the way back up.
 *   query : same 3 cases as RMQ (no overlap -> 0, full -> node value, partial -> both).
 * Time: O(log n) per operation   Space: O(4n)
 */
public class Q03_RangeSumQueryMutable {

    static int[] tree;
    static int n;

    static void build(int[] arr, int node, int start, int end) {
        if (start == end) { tree[node] = arr[start]; return; }
        int mid = (start + end) / 2;
        build(arr, 2 * node, start, mid);
        build(arr, 2 * node + 1, mid + 1, end);
        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    static void update(int node, int start, int end, int index, int value) {
        if (start == end) { tree[node] = value; return; }             // the leaf
        int mid = (start + end) / 2;
        if (index <= mid) update(2 * node, start, mid, index, value);
        else update(2 * node + 1, mid + 1, end, index, value);
        tree[node] = tree[2 * node] + tree[2 * node + 1];             // fix parent sum
    }

    static int query(int node, int start, int end, int l, int r) {
        if (r < start || end < l) return 0;
        if (l <= start && end <= r) return tree[node];
        int mid = (start + end) / 2;
        return query(2 * node, start, mid, l, r) + query(2 * node + 1, mid + 1, end, l, r);
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5};
        n = arr.length;
        tree = new int[4 * n];
        build(arr, 1, 0, n - 1);
        System.out.println(query(1, 0, n - 1, 0, 2)); // 9
        update(1, 0, n - 1, 1, 2);
        System.out.println(query(1, 0, n - 1, 0, 2)); // 8
    }
}
