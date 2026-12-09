import java.util.Arrays;

/*
 * Q18. Replace Every Element with the Least Greater Element on its Right
 * Companies: Samsung
 *
 * Problem : For each element, find the smallest element on its RIGHT that is greater
 *           than it (-1 if none).
 * Example : [8, 58, 71, 18, 31, 32, 63, 92, 43, 3, 91, 93, 25, 80, 28]
 *        -> [18, 63, 80, 25, 32, 43, 80, 93, 80, 25, 93, -1, 28, -1, -1]
 *
 * Approach: Traverse from RIGHT to LEFT inserting into a BST. While inserting x, every
 *           time we go LEFT at a node, that node is greater than x -> it is a candidate
 *           successor (the last one is the least greater).
 * Time: O(n * h)  (O(n log n) average)   Space: O(n)
 */
public class Q18_ReplaceWithLeastGreaterOnRight {

    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    static int successor;

    static Node insert(Node root, int value) {
        if (root == null) return new Node(value);
        if (value < root.data) {
            successor = root.data;                 // greater than value -> candidate
            root.left = insert(root.left, value);
        } else {
            root.right = insert(root.right, value);
        }
        return root;
    }

    static int[] replace(int[] arr) {
        int[] result = new int[arr.length];
        Node root = null;
        for (int i = arr.length - 1; i >= 0; i--) {
            successor = -1;
            root = insert(root, arr[i]);
            result[i] = successor;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {8, 58, 71, 18, 31, 32, 63, 92, 43, 3, 91, 93, 25, 80, 28};
        System.out.println(Arrays.toString(replace(arr)));
    }
}
