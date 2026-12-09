import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Q23. Minimum Swaps Required to Convert Binary Tree to Binary Search Tree
 * Companies: Adobe, Amazon
 *
 * Problem : A complete binary tree is given as an array (children of i are 2i+1, 2i+2).
 *           Find the minimum swaps of node values to make it a BST.
 * Example : [5, 6, 7, 8, 9, 10, 11]  ->  3
 *
 * Approach: The inorder traversal of a BST is sorted. So:
 *           1. Get the inorder sequence of the tree.
 *           2. Minimum swaps to sort that sequence (cycle method).
 * Time: O(n log n)   Space: O(n)
 */
public class Q23_MinSwapsBinaryTreeToBST {

    static void inorder(int[] tree, int index, List<Integer> result) {
        if (index >= tree.length) return;
        inorder(tree, 2 * index + 1, result);    // left child
        result.add(tree[index]);
        inorder(tree, 2 * index + 2, result);    // right child
    }

    static int minSwaps(int[] tree) {
        List<Integer> seq = new ArrayList<>();
        inorder(tree, 0, seq);
        int n = seq.size();

        int[][] pairs = new int[n][2];           // {value, position in inorder}
        for (int i = 0; i < n; i++) pairs[i] = new int[]{seq.get(i), i};
        Arrays.sort(pairs, (a, b) -> a[0] - b[0]);

        boolean[] visited = new boolean[n];
        int swaps = 0;
        for (int i = 0; i < n; i++) {
            if (visited[i] || pairs[i][1] == i) continue;
            int cycle = 0, j = i;
            while (!visited[j]) {                // each cycle of length L needs L-1 swaps
                visited[j] = true;
                j = pairs[j][1];
                cycle++;
            }
            swaps += cycle - 1;
        }
        return swaps;
    }

    public static void main(String[] args) {
        System.out.println(minSwaps(new int[]{5, 6, 7, 8, 9, 10, 11})); // 3
    }
}
