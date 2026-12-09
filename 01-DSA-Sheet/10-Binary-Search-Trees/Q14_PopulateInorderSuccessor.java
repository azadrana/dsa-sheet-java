/*
 * Q14. Populate Inorder Successor for all Nodes
 * Companies: SAP Labs
 *
 * Problem : Each node has an extra 'next' pointer. Set it to the inorder successor.
 * Example : BST of [10, 8, 12, 3]  ->  3->8, 8->10, 10->12, 12->null
 *
 * Approach: REVERSE inorder (right, node, left). Keep the previously visited node —
 *           it is exactly the successor of the current node.
 * Time: O(n)   Space: O(h)
 */
public class Q14_PopulateInorderSuccessor {

    static class Node {
        int data;
        Node left, right, next;
        Node(int data) { this.data = data; }
    }

    static Node nextVisited = null;     // node visited just before (bigger value)

    static void populate(Node node) {
        if (node == null) return;
        populate(node.right);           // bigger values first
        node.next = nextVisited;        // successor
        nextVisited = node;
        populate(node.left);
    }

    static Node insert(Node root, int value) {
        if (root == null) return new Node(value);
        if (value < root.data) root.left = insert(root.left, value);
        else root.right = insert(root.right, value);
        return root;
    }

    public static void main(String[] args) {
        Node root = null;
        for (int v : new int[]{10, 8, 12, 3}) root = insert(root, v);
        populate(root);

        Node smallest = root;
        while (smallest.left != null) smallest = smallest.left;
        StringBuilder sb = new StringBuilder();
        for (Node n = smallest; n != null; n = n.next) {
            sb.append(n.data).append("->").append(n.next == null ? "null" : n.next.data).append("  ");
        }
        System.out.println(sb.toString().trim()); // 3->8  8->10  10->12  12->null
    }
}
