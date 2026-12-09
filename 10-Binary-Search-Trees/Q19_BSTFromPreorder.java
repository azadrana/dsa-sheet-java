/*
 * Q19. Construct BST from Given Preorder Traversal  (LeetCode 1008)
 * Companies: Adobe, Morgan Stanley, Microsoft
 *
 * Problem : Build the BST whose preorder is given.
 * Example : [8, 5, 1, 7, 10, 12]  ->  inorder 1 5 7 8 10 12
 *
 * Approach: Use an upper bound. Take the next preorder value as root if it is below the
 *           bound; its left subtree gets bound = root value, right subtree keeps the old bound.
 *           Each value is used exactly once -> O(n).
 * Time: O(n)   Space: O(h)
 */
public class Q19_BSTFromPreorder {

    static int index = 0;

    static Node build(int[] preorder, int bound) {
        if (index == preorder.length || preorder[index] > bound) return null;
        Node root = new Node(preorder[index++]);
        root.left = build(preorder, root.data);   // values smaller than root
        root.right = build(preorder, bound);      // values up to parent's bound
        return root;
    }

    public static void main(String[] args) {
        Node root = build(new int[]{8, 5, 1, 7, 10, 12}, Integer.MAX_VALUE);
        inorderPrint(root);                       // 1 5 7 8 10 12
    }

    // ---------- helpers: Node + build a BST by inserting values one by one ----------
    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    static Node insert(Node root, int value) {
        if (root == null) return new Node(value);
        if (value < root.data) root.left = insert(root.left, value);
        else root.right = insert(root.right, value);
        return root;
    }

    static Node buildBST(int... values) {
        Node root = null;
        for (int v : values) root = insert(root, v);
        return root;
    }

    static void inorderPrint(Node root) {
        StringBuilder sb = new StringBuilder();
        inorderCollect(root, sb);
        System.out.println(sb.toString().trim());
    }

    static void inorderCollect(Node node, StringBuilder sb) {
        if (node == null) return;
        inorderCollect(node.left, sb);
        sb.append(node.data).append(" ");
        inorderCollect(node.right, sb);
    }
}
