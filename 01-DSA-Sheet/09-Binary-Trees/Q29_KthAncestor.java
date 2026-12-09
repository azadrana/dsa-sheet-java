/*
 * Q29. Kth Ancestor of a Node in Binary Tree
 * Companies: Josh Technology Group
 *
 * Problem : Find the kth ancestor of a given node (-1 if it doesn't exist).
 * Example : [1, 2, 3, 4, 5], node = 4, k = 2  ->  1
 *
 * Approach: DFS that returns true when the target is found below.
 *           While returning back up, decrease k at each ancestor; when k becomes 0
 *           the current node is the answer.
 * Time: O(n)   Space: O(h)
 */
public class Q29_KthAncestor {

    static int k;
    static int answer = -1;

    static boolean find(Node node, int target) {
        if (node == null) return false;
        if (node.data == target) return true;                 // target found
        if (find(node.left, target) || find(node.right, target)) {
            k--;                                              // one level up
            if (k == 0) answer = node.data;                   // kth ancestor
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        k = 2;
        find(build(1, 2, 3, 4, 5), 4);
        System.out.println(answer); // 1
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
