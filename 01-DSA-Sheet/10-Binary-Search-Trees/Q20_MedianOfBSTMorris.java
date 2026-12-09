/*
 * Q20. Find Median of BST in O(n) Time and O(1) Space
 * Companies: Amazon
 *
 * Problem : Median of all values in a BST without recursion or a stack.
 * Example : BST of [6, 3, 8, 1, 4, 7, 9]  ->  6.0     BST of [6, 3, 8, 1, 4, 7] -> 5.0
 *
 * Approach: Morris Inorder Traversal (threads the tree temporarily, O(1) space).
 *   Pass 1: count nodes n.
 *   Pass 2: walk again and stop at the middle position(s).
 *   Morris: if no left child -> visit, go right. Else find the predecessor; if its right is
 *   null make a thread to current and go left; if it points to current, remove the thread,
 *   visit, go right.
 * Time: O(n)   Space: O(1)
 */
public class Q20_MedianOfBSTMorris {

    // visits nodes in inorder; returns value at position 'target' (1-based), or the count if target = -1
    static int morris(Node root, int target) {
        int count = 0;
        Node current = root;
        int answer = -1;
        while (current != null) {
            if (current.left == null) {
                count++;
                if (count == target) answer = current.data;      // visit
                current = current.right;
            } else {
                Node pre = current.left;
                while (pre.right != null && pre.right != current) pre = pre.right;
                if (pre.right == null) {
                    pre.right = current;                          // create thread
                    current = current.left;
                } else {
                    pre.right = null;                             // remove thread
                    count++;
                    if (count == target) answer = current.data;  // visit
                    current = current.right;
                }
            }
        }
        return target == -1 ? count : answer;
    }

    static double median(Node root) {
        int n = morris(root, -1);
        if (n % 2 == 1) return morris(root, (n + 1) / 2);
        return (morris(root, n / 2) + morris(root, n / 2 + 1)) / 2.0;
    }

    public static void main(String[] args) {
        System.out.println(median(buildBST(6, 3, 8, 1, 4, 7, 9))); // 6.0
        System.out.println(median(buildBST(6, 3, 8, 1, 4, 7)));    // 5.0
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
