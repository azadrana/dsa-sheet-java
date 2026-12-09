/*
 * Segment Tree (range queries + updates, both O(log n))
 * Problem: an array with many operations of two kinds:
 *     update(i, value)    -> change one element
 *     query(l, r)         -> sum (or min/max/gcd) of elements l..r
 * Prefix sums make queries O(1) but updates O(n). A segment tree makes BOTH O(log n).
 *
 * Each tree node stores the answer for a range. Root = whole array, children = halves.
 *                 [0..5] sum=36
 *               /              \
 *         [0..2]=9            [3..5]=27
 *         /     \             /      \
 *     [0..1]=4  [2]=5     [3..4]=16  [5]=11
 *     /   \               /    \
 *   [0]=1 [1]=3         [3]=7  [4]=9
 * Stored in an array of size 4n. Node i has children 2i+1 and 2i+2.
 * Build O(n), query O(log n), update O(log n), space O(n).
 */
public class SegmentTree {

    private final int[] tree;
    private final int n;

    SegmentTree(int[] numbers) {
        n = numbers.length;
        tree = new int[4 * n];
        build(numbers, 0, 0, n - 1);
    }

    private void build(int[] numbers, int node, int start, int end) {
        if (start == end) {                       // leaf = single element
            tree[node] = numbers[start];
            return;
        }
        int mid = (start + end) / 2;
        build(numbers, 2 * node + 1, start, mid);
        build(numbers, 2 * node + 2, mid + 1, end);
        tree[node] = tree[2 * node + 1] + tree[2 * node + 2];   // combine children
    }

    int query(int left, int right) { return query(0, 0, n - 1, left, right); }

    private int query(int node, int start, int end, int left, int right) {
        if (right < start || end < left) return 0;              // no overlap
        if (left <= start && end <= right) return tree[node];   // fully inside the query
        int mid = (start + end) / 2;                            // partial overlap -> ask both children
        return query(2 * node + 1, start, mid, left, right)
             + query(2 * node + 2, mid + 1, end, left, right);
    }

    void update(int index, int value) { update(0, 0, n - 1, index, value); }

    private void update(int node, int start, int end, int index, int value) {
        if (start == end) {
            tree[node] = value;                   // reached the leaf
            return;
        }
        int mid = (start + end) / 2;
        if (index <= mid) update(2 * node + 1, start, mid, index, value);
        else update(2 * node + 2, mid + 1, end, index, value);
        tree[node] = tree[2 * node + 1] + tree[2 * node + 2];   // fix sums on the way back up
    }

    public static void main(String[] args) {
        SegmentTree segmentTree = new SegmentTree(new int[]{1, 3, 5, 7, 9, 11});
        System.out.println(segmentTree.query(1, 3));   // 15 (3 + 5 + 7)
        System.out.println(segmentTree.query(0, 5));   // 36
        segmentTree.update(1, 10);                     // array becomes [1, 10, 5, 7, 9, 11]
        System.out.println(segmentTree.query(1, 3));   // 22
        System.out.println(segmentTree.query(4, 4));   // 9
    }
}
