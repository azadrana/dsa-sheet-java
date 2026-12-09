/*
 * Q17. Given n Appointments, Find all Conflicting Appointments
 * Companies: Samsung
 *
 * Problem : Appointments arrive in order. Print every appointment that conflicts with
 *           any EARLIER appointment.
 * Example : [1,5] [3,7] [2,6] [10,15] [5,6] [4,100]
 *           -> [3,7] conflicts with [1,5], [2,6] with [1,5], [5,6] with [3,7], [4,100] with [1,5]
 *
 * Approach: Interval Tree = BST ordered by start time, where every node also stores
 *           'max' = largest end time in its subtree.
 *           To find an overlap for [lo, hi]: if node overlaps -> found.
 *           Else if left child's max >= lo, an overlap may be on the left -> go left; else go right.
 * Time: O(n * h)   Space: O(n)
 */
public class Q17_ConflictingAppointments {

    static class Node {
        int low, high, max;
        Node left, right;
        Node(int low, int high) { this.low = low; this.high = high; this.max = high; }
    }

    static Node insert(Node root, int low, int high) {
        if (root == null) return new Node(low, high);
        if (low < root.low) root.left = insert(root.left, low, high);
        else root.right = insert(root.right, low, high);
        root.max = Math.max(root.max, high);              // update subtree max
        return root;
    }

    static Node findOverlap(Node root, int low, int high) {
        while (root != null) {
            if (root.low < high && low < root.high) return root;    // intervals overlap
            if (root.left != null && root.left.max > low) root = root.left;
            else root = root.right;
        }
        return null;
    }

    public static void main(String[] args) {
        int[][] appointments = {{1, 5}, {3, 7}, {2, 6}, {10, 15}, {5, 6}, {4, 100}};
        Node root = null;
        for (int[] a : appointments) {
            Node conflict = findOverlap(root, a[0], a[1]);   // check against earlier ones
            if (conflict != null) {
                System.out.println("[" + a[0] + "," + a[1] + "] conflicts with [" + conflict.low + "," + conflict.high + "]");
            }
            root = insert(root, a[0], a[1]);
        }
    }
}
