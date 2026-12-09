import java.util.ArrayList;
import java.util.List;

/*
 * Q33. Print all k-Sum Paths in a Binary Tree
 * Companies: Accolite, Amazon, Goldman Sachs
 *
 * Problem : Print every DOWNWARD path (any start node, any end node) whose sum is k.
 * Example : [1, 3, -1, 2, 1, 4, 5, null, null, 1, null, 1, 2, null, 6], k = 5
 *           -> [3, 2] [3, 1, 1] [1, 3, 1] [4, 1] [1, -1, 4, 1] [-1, 4, 2] [5] [1, -1, 5]
 *
 * Approach: DFS keeping the current root-to-node path in a list.
 *           At each node, walk BACKWARDS from it towards the root, adding values;
 *           whenever the running sum equals k, print that part of the path.
 * Time: O(n * h)   Space: O(h)
 */
public class Q33_PrintKSumPaths {

    static void kSumPaths(Node node, int k, List<Integer> path) {
        if (node == null) return;
        path.add(node.data);
        kSumPaths(node.left, k, path);
        kSumPaths(node.right, k, path);

        int sum = 0;
        for (int i = path.size() - 1; i >= 0; i--) {     // paths ending at this node
            sum += path.get(i);
            if (sum == k) System.out.print(path.subList(i, path.size()) + " ");
        }
        path.remove(path.size() - 1);                    // backtrack
    }

    public static void main(String[] args) {
        Node root = build(1, 3, -1, 2, 1, 4, 5, null, null, 1, null, 1, 2, null, 6);
        kSumPaths(root, 5, new ArrayList<>());
        System.out.println();
    }

    // ---------- helpers: Node + build tree from level order (null = no child) ----------
    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    static Node build(Integer... values) {
        if (values.length == 0 || values[0] == null) return null;
        Node root = new Node(values[0]);
        java.util.Queue<Node> queue = new java.util.LinkedList<>();
        queue.add(root);
        int i = 1;
        while (i < values.length) {
            Node current = queue.poll();
            if (values[i] != null) { current.left = new Node(values[i]); queue.add(current.left); }
            i++;
            if (i < values.length && values[i] != null) { current.right = new Node(values[i]); queue.add(current.right); }
            i++;
        }
        return root;
    }
}
