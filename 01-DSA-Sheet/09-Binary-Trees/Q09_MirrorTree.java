/*
 * Q9. Create a Mirror Tree from the Given Binary Tree
 * Companies: Accolite, Adobe, Amazon, Belzabar, eBay, Goldman Sachs, Microsoft, Morgan Stanley, Myntra, Ola, Paytm
 *
 * Problem : Build a NEW tree that is the mirror image (original tree unchanged).
 * Example : [1, 3, 2, null, null, 5, 4] (inorder 3 1 5 2 4)  ->  mirror inorder 4 2 5 1 3
 *
 * Approach: Recursion: mirror(root) = new node with
 *           left = mirror(root.right), right = mirror(root.left).
 * Time: O(n)   Space: O(n) for the new tree
 */
public class Q09_MirrorTree {

    static Node mirror(Node root) {
        if (root == null) return null;
        Node copy = new Node(root.data);
        copy.left = mirror(root.right);     // right becomes left
        copy.right = mirror(root.left);     // left becomes right
        return copy;
    }

    static void inorder(Node node, StringBuilder sb) {
        if (node == null) return;
        inorder(node.left, sb);
        sb.append(node.data).append(" ");
        inorder(node.right, sb);
    }

    public static void main(String[] args) {
        Node root = build(1, 3, 2, null, null, 5, 4);
        StringBuilder original = new StringBuilder(), mirrored = new StringBuilder();
        Node mirrorRoot = mirror(root);
        inorder(root, original);
        inorder(mirrorRoot, mirrored);
        System.out.println("Original inorder: " + original.toString().trim()); // 3 1 5 2 4
        System.out.println("Mirror inorder  : " + mirrored.toString().trim()); // 4 2 5 1 3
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
