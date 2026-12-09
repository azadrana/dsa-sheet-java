/*
 * Binary Tree Traversals (recursive, iterative, level order) + basic tree methods
 *
 *            1
 *          /   \
 *         2     3
 *        / \     \
 *       4   5     6
 *
 * Preorder  (Root, Left, Right): 1 2 4 5 3 6   -> copy a tree, serialize
 * Inorder   (Left, Root, Right): 4 2 5 1 3 6   -> BST gives SORTED order
 * Postorder (Left, Right, Root): 4 5 2 6 3 1   -> delete a tree, compute heights bottom-up
 * Level order (BFS, by levels):  [1] [2,3] [4,5,6]
 * All traversals: Time O(n), Space O(h) where h = height (O(n) for level order queue)
 */
import java.util.*;

public class BinaryTreeTraversals {

    static class Node {
        int value;
        Node left, right;
        Node(int value) { this.value = value; }
    }

    // ---------- Recursive DFS traversals ----------
    static void preorder(Node node, List<Integer> out) {
        if (node == null) return;
        out.add(node.value);          // root first
        preorder(node.left, out);
        preorder(node.right, out);
    }

    static void inorder(Node node, List<Integer> out) {
        if (node == null) return;
        inorder(node.left, out);
        out.add(node.value);          // root in the middle
        inorder(node.right, out);
    }

    static void postorder(Node node, List<Integer> out) {
        if (node == null) return;
        postorder(node.left, out);
        postorder(node.right, out);
        out.add(node.value);          // root last
    }

    // ---------- Iterative versions (interviewers like these) ----------
    static List<Integer> preorderIterative(Node root) {
        List<Integer> out = new ArrayList<>();
        Deque<Node> stack = new ArrayDeque<>();
        if (root != null) stack.push(root);
        while (!stack.isEmpty()) {
            Node node = stack.pop();
            out.add(node.value);
            if (node.right != null) stack.push(node.right);   // push right first,
            if (node.left != null) stack.push(node.left);     // so left is processed first
        }
        return out;
    }

    static List<Integer> inorderIterative(Node root) {
        List<Integer> out = new ArrayList<>();
        Deque<Node> stack = new ArrayDeque<>();
        Node current = root;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {        // go as far left as possible
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();           // leftmost unvisited node
            out.add(current.value);
            current = current.right;         // then its right subtree
        }
        return out;
    }

    // ---------- Level order (BFS with a queue) ----------
    static List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> levels = new ArrayList<>();
        Queue<Node> queue = new ArrayDeque<>();
        if (root != null) queue.offer(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size();             // nodes on this level
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < levelSize; i++) {
                Node node = queue.poll();
                level.add(node.value);
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            levels.add(level);
        }
        return levels;
    }

    // ---------- Basic properties (all are "ask children, then combine") ----------
    static int height(Node node) {             // number of nodes on the longest root-to-leaf path
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    static int countNodes(Node node) {
        if (node == null) return 0;
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    static int sum(Node node) {
        if (node == null) return 0;
        return node.value + sum(node.left) + sum(node.right);
    }

    static int countLeaves(Node node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1;
        return countLeaves(node.left) + countLeaves(node.right);
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);

        List<Integer> out = new ArrayList<>();
        preorder(root, out);  System.out.println("pre  " + out);   // [1, 2, 4, 5, 3, 6]
        out.clear(); inorder(root, out);   System.out.println("in   " + out);   // [4, 2, 5, 1, 3, 6]
        out.clear(); postorder(root, out); System.out.println("post " + out);   // [4, 5, 2, 6, 3, 1]
        System.out.println("pre  iterative " + preorderIterative(root));       // [1, 2, 4, 5, 3, 6]
        System.out.println("in   iterative " + inorderIterative(root));        // [4, 2, 5, 1, 3, 6]
        System.out.println("levels " + levelOrder(root));                       // [[1], [2, 3], [4, 5, 6]]
        System.out.println("height=" + height(root) + " nodes=" + countNodes(root)
                + " sum=" + sum(root) + " leaves=" + countLeaves(root));     // height=3 nodes=6 sum=21 leaves=3
    }
}
