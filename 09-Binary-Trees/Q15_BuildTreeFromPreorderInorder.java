import java.util.HashMap;

/*
 * Q15. Construct Binary Tree from Preorder and Inorder Traversal  (LeetCode 105)
 * Companies: Accolite, Amazon, Microsoft
 *
 * Problem : Rebuild the tree from its preorder and inorder traversals (unique values).
 * Example : preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]  ->  postorder 9 15 7 20 3
 *
 * Approach: The first element of preorder is the root. Its position in inorder splits
 *           the left subtree (left side) and right subtree (right side).
 *           A HashMap gives the root's inorder index in O(1).
 * Time: O(n)   Space: O(n)
 */
public class Q15_BuildTreeFromPreorderInorder {

    static int preIndex = 0;
    static HashMap<Integer, Integer> inorderIndex = new HashMap<>();

    static Node buildTree(int[] preorder, int[] inorder) {
        for (int i = 0; i < inorder.length; i++) inorderIndex.put(inorder[i], i);
        return build(preorder, 0, inorder.length - 1);
    }

    static Node build(int[] preorder, int left, int right) {
        if (left > right) return null;                    // no nodes in this range
        int rootValue = preorder[preIndex++];             // next preorder value is the root
        Node root = new Node(rootValue);
        int mid = inorderIndex.get(rootValue);            // split point in inorder
        root.left = build(preorder, left, mid - 1);       // build left first (preorder order)
        root.right = build(preorder, mid + 1, right);
        return root;
    }

    static void postorder(Node node, StringBuilder sb) {
        if (node == null) return;
        postorder(node.left, sb);
        postorder(node.right, sb);
        sb.append(node.data).append(" ");
    }

    public static void main(String[] args) {
        Node root = buildTree(new int[]{3, 9, 20, 15, 7}, new int[]{9, 3, 15, 20, 7});
        StringBuilder sb = new StringBuilder();
        postorder(root, sb);
        System.out.println(sb.toString().trim()); // 9 15 7 20 3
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
