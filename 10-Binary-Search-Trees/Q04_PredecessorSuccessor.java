/*
 * Q4. Inorder Predecessor and Successor in BST
 * Companies: Google, Adobe, Goldman Sachs, Directi
 *
 * Problem : For a key, find the largest value smaller than it (predecessor) and the
 *           smallest value bigger than it (successor). The key may or may not exist.
 * Example : BST [50,30,20,40,70,60,80], key = 65  ->  pre = 60, suc = 70
 *
 * Approach: Walk from the root like a search:
 *   node.data < key -> it is a predecessor candidate, go right
 *   node.data > key -> it is a successor candidate, go left
 *   equal           -> pre = max of left subtree, suc = min of right subtree
 * Time: O(h)   Space: O(1)
 */
public class Q04_PredecessorSuccessor {

    static int[] findPreSuc(Node root, int key) {
        int pre = -1, suc = -1;
        Node current = root;
        while (current != null) {
            if (current.data < key) {
                pre = current.data;            // smaller -> candidate predecessor
                current = current.right;
            } else if (current.data > key) {
                suc = current.data;            // bigger -> candidate successor
                current = current.left;
            } else {
                if (current.left != null) {    // rightmost in left subtree
                    Node t = current.left;
                    while (t.right != null) t = t.right;
                    pre = t.data;
                }
                if (current.right != null) {   // leftmost in right subtree
                    Node t = current.right;
                    while (t.left != null) t = t.left;
                    suc = t.data;
                }
                break;
            }
        }
        return new int[]{pre, suc};
    }

    public static void main(String[] args) {
        Node root = buildBST(50, 30, 20, 40, 70, 60, 80);
        int[] r = findPreSuc(root, 65);
        System.out.println("pre = " + r[0] + ", suc = " + r[1]); // pre = 60, suc = 70
        r = findPreSuc(root, 50);
        System.out.println("pre = " + r[0] + ", suc = " + r[1]); // pre = 40, suc = 60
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
