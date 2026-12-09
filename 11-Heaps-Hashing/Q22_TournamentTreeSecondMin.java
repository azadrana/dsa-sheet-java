/*
 * Q22. Tournament Tree and Binary Heap (find second minimum)
 * Companies: Amazon, Ola Cabs, Samsung, Synopsys, Walmart, Microsoft
 *
 * Problem : Find the minimum and second minimum using a Tournament Tree
 *           (n - 1 + log n comparisons — fewer than a simple 2n scan).
 * Example : [61, 6, 100, 9, 10, 12, 17]  ->  min = 6, second min = 9
 *
 * Approach: Build a complete binary tree in an array where leaves hold the elements and
 *           each internal node holds the INDEX of the winner (smaller) of its two children.
 *           The root holds the overall minimum. The second minimum must have lost directly
 *           to the minimum, so check only the opponents on the winner's path (log n of them).
 * Time: O(n) build + O(log n) second min   Space: O(n)
 */
public class Q22_TournamentTreeSecondMin {

    static int[] arr, tree;
    static int size;

    static void build(int[] input) {
        arr = input;
        size = 1;
        while (size < arr.length) size *= 2;                 // leaves count (power of 2)
        tree = new int[2 * size];
        for (int i = 0; i < size; i++) tree[size + i] = (i < arr.length) ? i : -1;   // leaves
        for (int i = size - 1; i >= 1; i--) tree[i] = winner(tree[2 * i], tree[2 * i + 1]);
    }

    static int winner(int a, int b) {                        // index of the smaller element
        if (a == -1) return b;
        if (b == -1) return a;
        return arr[a] <= arr[b] ? a : b;
    }

    public static void main(String[] args) {
        build(new int[]{61, 6, 100, 9, 10, 12, 17});
        int minIndex = tree[1];

        int secondMin = Integer.MAX_VALUE;
        int pos = size + minIndex;                          // leaf of the champion
        while (pos > 1) {
            int sibling = tree[pos ^ 1];                    // opponent at this level
            if (sibling != -1) secondMin = Math.min(secondMin, arr[sibling]);
            pos /= 2;                                       // go up
        }
        System.out.println("min = " + arr[minIndex] + ", second min = " + secondMin); // 6, 9
    }
}
