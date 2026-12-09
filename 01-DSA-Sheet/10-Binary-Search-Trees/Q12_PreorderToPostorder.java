import java.util.ArrayList;
import java.util.List;

/*
 * Q12. Preorder to Postorder of a BST
 * Companies: Amazon, Linkedin, Flipkart
 *
 * Problem : Given the preorder of a BST, print its postorder without building the tree.
 * Example : [40, 30, 35, 80, 100]  ->  [35, 30, 100, 80, 40]
 *
 * Approach: Walk the preorder with allowed ranges (min, max), exactly like building the BST:
 *           take the current value as root if it fits, process left range, then right range,
 *           then output the root (post-order).
 * Time: O(n)   Space: O(h)
 */
public class Q12_PreorderToPostorder {

    static int index = 0;

    static void toPostorder(int[] pre, int min, int max, List<Integer> post) {
        if (index == pre.length) return;
        int value = pre[index];
        if (value < min || value > max) return;          // doesn't belong to this subtree
        index++;
        toPostorder(pre, min, value, post);              // left subtree values < value
        toPostorder(pre, value, max, post);              // right subtree values > value
        post.add(value);                                 // root after children
    }

    public static void main(String[] args) {
        List<Integer> post = new ArrayList<>();
        toPostorder(new int[]{40, 30, 35, 80, 100}, Integer.MIN_VALUE, Integer.MAX_VALUE, post);
        System.out.println(post); // [35, 30, 100, 80, 40]
    }
}
