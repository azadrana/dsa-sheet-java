/*
 * Q2. Range Minimum Query (Segment Tree)
 * Companies: Google
 *
 * Problem : Answer queries "minimum of arr[l..r]".
 * Example : [1, 3, 2, 7, 9, 11]: min(1, 5) = 2, min(0, 3) = 1
 *
 * Approach: Segment tree: tree[node] = minimum of its segment.
 *   Build: leaves = elements, parent = min(left child, right child).
 *   Query: if the node's segment is fully inside [l, r] return it; if outside return
 *          infinity; otherwise combine both children.
 * Time: O(n) build, O(log n) per query   Space: O(4n)
 */
public class Q02_RangeMinimumQuery {

    static int[] tree;
    static int n;

    static void build(int[] arr, int node, int start, int end) {
        if (start == end) { tree[node] = arr[start]; return; }       // leaf
        int mid = (start + end) / 2;
        build(arr, 2 * node, start, mid);
        build(arr, 2 * node + 1, mid + 1, end);
        tree[node] = Math.min(tree[2 * node], tree[2 * node + 1]);
    }

    static int query(int node, int start, int end, int l, int r) {
        if (r < start || end < l) return Integer.MAX_VALUE;           // no overlap
        if (l <= start && end <= r) return tree[node];                // full overlap
        int mid = (start + end) / 2;                                  // partial overlap
        return Math.min(query(2 * node, start, mid, l, r), query(2 * node + 1, mid + 1, end, l, r));
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 7, 9, 11};
        n = arr.length;
        tree = new int[4 * n];
        build(arr, 1, 0, n - 1);
        System.out.println(query(1, 0, n - 1, 1, 5)); // 2
        System.out.println(query(1, 0, n - 1, 0, 3)); // 1
    }
}
