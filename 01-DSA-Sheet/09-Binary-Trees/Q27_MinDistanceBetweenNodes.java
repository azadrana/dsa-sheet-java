/*
 * Q27. Min Distance between Two Given Nodes of a Binary Tree
 * Companies: Amazon, Linkedin, MakeMyTrip, Ola Cabs, Qualcomm, Samsung
 *
 * Problem : Number of edges on the path between nodes a and b.
 * Example : [1,2,3,4,5,6,7,null,null,null,null,null,8], a = 4, b = 5  ->  2
 *                                                       a = 4, b = 6  ->  4
 *
 * Approach: distance(a, b) = depth from LCA to a + depth from LCA to b.
 * Time: O(n)   Space: O(h)
 */
public class Q27_MinDistanceBetweenNodes {

    static Node lca(Node root, int a, int b) {
        if (root == null || root.data == a || root.data == b) return root;
        Node left = lca(root.left, a, b), right = lca(root.right, a, b);
        if (left != null && right != null) return root;
        return (left != null) ? left : right;
    }

    // number of edges from 'node' down to the node with value 'target' (-1 if absent)
    static int depth(Node node, int target, int d) {
        if (node == null) return -1;
        if (node.data == target) return d;
        int left = depth(node.left, target, d + 1);
        return (left != -1) ? left : depth(node.right, target, d + 1);
    }

    static int findDistance(Node root, int a, int b) {
        Node ancestor = lca(root, a, b);
        return depth(ancestor, a, 0) + depth(ancestor, b, 0);
    }

    public static void main(String[] args) {
        Node root = build(1, 2, 3, 4, 5, 6, 7, null, null, null, null, null, 8);
        System.out.println(findDistance(root, 4, 5)); // 2
        System.out.println(findDistance(root, 4, 6)); // 4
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
