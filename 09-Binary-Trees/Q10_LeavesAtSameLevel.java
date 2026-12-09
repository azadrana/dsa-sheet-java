/*
 * Q10. Check if all Leaves are at the Same Level
 * Companies: Amazon
 *
 * Problem : Return true if every leaf node is at the same depth.
 * Example : [1, 2, 3]        ->  true
 *           [10, 20, 30, 10, 15] ->  false
 *
 * Approach: DFS with the current level. Remember the level of the first leaf found;
 *           every other leaf must have the same level.
 * Time: O(n)   Space: O(h)
 */
public class Q10_LeavesAtSameLevel {

    static int leafLevel;

    static boolean check(Node root) {
        leafLevel = -1;                       // no leaf seen yet
        return dfs(root, 0);
    }

    static boolean dfs(Node node, int level) {
        if (node == null) return true;
        if (node.left == null && node.right == null) {      // leaf
            if (leafLevel == -1) leafLevel = level;         // first leaf sets the level
            return leafLevel == level;
        }
        return dfs(node.left, level + 1) && dfs(node.right, level + 1);
    }

    public static void main(String[] args) {
        System.out.println(check(build(1, 2, 3)));            // true
        System.out.println(check(build(10, 20, 30, 10, 15))); // false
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
