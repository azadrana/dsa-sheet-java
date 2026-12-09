/*
 * Q10. Delete Node in a BST  (LeetCode 450)
 * Companies: Adobe, Barclays
 *
 * Problem : Delete a key and keep the BST valid.
 * Example : BST [50,30,20,40,70,60,80], delete 50  ->  inorder 20 30 40 60 70 80
 *
 * Approach: Find the node.
 *   - 0 or 1 child: replace the node by its child.
 *   - 2 children : copy the inorder successor (smallest in right subtree) into the node,
 *                  then delete that successor from the right subtree.
 * Time: O(h)   Space: O(h)
 */
public class Q10_DeleteNodeInBST {

    static Node delete(Node root, int key) {
        if (root == null) return null;
        if (key < root.data) root.left = delete(root.left, key);
        else if (key > root.data) root.right = delete(root.right, key);
        else {
            if (root.left == null) return root.right;      // 0 or 1 child
            if (root.right == null) return root.left;

            Node successor = root.right;                   // 2 children
            while (successor.left != null) successor = successor.left;
            root.data = successor.data;                    // copy successor value
            root.right = delete(root.right, successor.data);   // remove successor
        }
        return root;
    }

    public static void main(String[] args) {
        Node root = buildBST(50, 30, 20, 40, 70, 60, 80);
        root = delete(root, 50);
        inorderPrint(root);                    // 20 30 40 60 70 80
        System.out.println("new root = " + root.data); // 60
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
