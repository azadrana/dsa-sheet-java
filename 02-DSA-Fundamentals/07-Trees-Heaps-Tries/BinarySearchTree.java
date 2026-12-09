/*
 * Binary Search Tree (BST)
 * Rule: for every node, ALL values in the left subtree < node < ALL values in the right subtree.
 * So searching goes left or right at each step, like binary search.
 *   search / insert / delete : O(h) -> O(log n) if balanced, O(n) if skewed (inserting sorted data)
 *   inorder traversal        : values in sorted order
 *
 *            50
 *          /    \
 *        30      70
 *       /  \    /  \
 *      20  40  60  80
 */
import java.util.*;

public class BinarySearchTree {

    static class Node {
        int value;
        Node left, right;
        Node(int value) { this.value = value; }
    }

    // Insert and return the (possibly new) root of this subtree.
    static Node insert(Node node, int value) {
        if (node == null) return new Node(value);            // empty spot found
        if (value < node.value) node.left = insert(node.left, value);
        else if (value > node.value) node.right = insert(node.right, value);
        return node;                                         // duplicates ignored
    }

    // Iterative search
    static boolean search(Node node, int value) {
        while (node != null) {
            if (value == node.value) return true;
            node = value < node.value ? node.left : node.right;   // go left or right
        }
        return false;
    }

    static int min(Node node) {             // leftmost node
        while (node.left != null) node = node.left;
        return node.value;
    }

    static int max(Node node) {             // rightmost node
        while (node.right != null) node = node.right;
        return node.value;
    }

    /*
     * Delete has 3 cases:
     *  1. Leaf               -> just remove it
     *  2. One child          -> replace the node with its child
     *  3. Two children       -> copy the INORDER SUCCESSOR (smallest value in the right subtree)
     *                           into this node, then delete that successor from the right subtree
     */
    static Node delete(Node node, int value) {
        if (node == null) return null;
        if (value < node.value) {
            node.left = delete(node.left, value);
        } else if (value > node.value) {
            node.right = delete(node.right, value);
        } else {
            if (node.left == null) return node.right;     // case 1 and 2
            if (node.right == null) return node.left;     // case 2
            int successor = min(node.right);              // case 3
            node.value = successor;
            node.right = delete(node.right, successor);
        }
        return node;
    }

    // Validate a BST: every node must stay inside the (min, max) range set by its ancestors.
    static boolean isValidBST(Node node, long low, long high) {
        if (node == null) return true;
        if (node.value <= low || node.value >= high) return false;
        return isValidBST(node.left, low, node.value) && isValidBST(node.right, node.value, high);
    }

    static void inorder(Node node, List<Integer> out) {
        if (node == null) return;
        inorder(node.left, out);
        out.add(node.value);
        inorder(node.right, out);
    }

    public static void main(String[] args) {
        Node root = null;
        for (int value : new int[]{50, 30, 70, 20, 40, 60, 80}) root = insert(root, value);

        List<Integer> sorted = new ArrayList<>();
        inorder(root, sorted);
        System.out.println(sorted);                                   // [20, 30, 40, 50, 60, 70, 80]
        System.out.println(search(root, 60) + " " + search(root, 65)); // true false
        System.out.println(min(root) + " " + max(root));               // 20 80

        root = delete(root, 20);   // leaf
        root = delete(root, 30);   // one child (40)
        root = delete(root, 50);   // two children -> replaced by 60
        sorted.clear();
        inorder(root, sorted);
        System.out.println(sorted + " root=" + root.value);           // [40, 60, 70, 80] root=60
        System.out.println(isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE));   // true
    }
}
