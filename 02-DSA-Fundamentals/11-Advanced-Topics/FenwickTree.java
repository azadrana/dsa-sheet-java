/*
 * Fenwick Tree / Binary Indexed Tree (BIT)
 * Same job as a segment tree for prefix sums (point update + prefix/range sum), but
 * much shorter code and less memory (array of size n+1).
 *
 * Trick: i & (-i) = the lowest set bit of i = how many elements tree[i] is responsible for.
 *   update(i, delta): i += i & (-i)   (move to the next responsible node)
 *   prefixSum(i)    : i -= i & (-i)   (move to the previous disjoint block)
 * Both O(log n). 1-indexed!
 * Limitation: works for invertible operations like sum (range = prefix(r) - prefix(l-1)),
 *             not for range min/max -> use a segment tree for those.
 */
public class FenwickTree {

    private final int[] tree;

    FenwickTree(int size) { tree = new int[size + 1]; }   // index 0 unused

    void add(int index, int delta) {          // index is 1-based
        for (int i = index; i < tree.length; i += i & (-i)) {
            tree[i] += delta;
        }
    }

    int prefixSum(int index) {                // sum of elements 1..index
        int sum = 0;
        for (int i = index; i > 0; i -= i & (-i)) {
            sum += tree[i];
        }
        return sum;
    }

    int rangeSum(int left, int right) {       // 1-based, inclusive
        return prefixSum(right) - prefixSum(left - 1);
    }

    public static void main(String[] args) {
        int[] numbers = {1, 3, 5, 7, 9, 11};
        FenwickTree bit = new FenwickTree(numbers.length);
        for (int i = 0; i < numbers.length; i++) bit.add(i + 1, numbers[i]);   // build O(n log n)

        System.out.println(bit.rangeSum(2, 4));   // 15 (3 + 5 + 7)
        System.out.println(bit.prefixSum(6));     // 36
        bit.add(2, 7);                            // element 2: 3 -> 10
        System.out.println(bit.rangeSum(2, 4));   // 22
    }
}
