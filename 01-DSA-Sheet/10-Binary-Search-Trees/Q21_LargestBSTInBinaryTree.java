/*
 * Q21. Largest BST in a Binary Tree   [IMPORTANT]
 * Companies: Amazon, D-E-Shaw, Samsung, Microsoft, Flipkart
 *
 * Problem : Size (number of nodes) of the largest subtree that is a BST.
 * Example : 50(30(5, 20), 60(45, 70(65, 80)))  ->  5   (subtree rooted at 60)
 *
 * Approach: Post-order. Each call returns info about the subtree:
 *           {isBST, size, min, max}. A node forms a BST if both children are BSTs and
 *           left.max < node < right.min. Track the largest size.
 * Time: O(n)   Space: O(h)
 */
public class Q21_LargestBSTInBinaryTree {

    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    static class Info {
        boolean isBST;
        int size, min, max;
        Info(boolean isBST, int size, int min, int max) {
            this.isBST = isBST; this.size = size; this.min = min; this.max = max;
        }
    }

    static int largest = 0;

    static Info solve(Node node) {
        if (node == null) return new Info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
        Info left = solve(node.left), right = solve(node.right);

        if (left.isBST && right.isBST && left.max < node.data && node.data < right.min) {
            int size = left.size + right.size + 1;
            largest = Math.max(largest, size);
            return new Info(true, size, Math.min(node.data, left.min), Math.max(node.data, right.max));
        }
        return new Info(false, 0, 0, 0);       // not a BST (other values unused)
    }

    public static void main(String[] args) {
        Node root = new Node(50);
        root.left = new Node(30);
        root.left.left = new Node(5);
        root.left.right = new Node(20);
        root.right = new Node(60);
        root.right.left = new Node(45);
        root.right.right = new Node(70);
        root.right.right.left = new Node(65);
        root.right.right.right = new Node(80);

        solve(root);
        System.out.println(largest); // 5
    }
}
