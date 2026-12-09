import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Q12. Stack Permutations (Check if an array is a stack permutation of another)
 * Companies: Visa
 *
 * Problem : Elements of 'input' are pushed in order; we may pop any time.
 *           Can the pop order be exactly 'output'?
 * Example : input = [1, 2, 3], output = [2, 1, 3]  ->  true
 *           input = [1, 2, 3], output = [3, 1, 2]  ->  false
 *
 * Approach: Simulate. Push each input element; while the stack top equals the next
 *           expected output element, pop it. At the end the stack must be empty.
 * Time: O(n)   Space: O(n)
 */
public class Q12_StackPermutation {

    static boolean isStackPermutation(int[] input, int[] output) {
        Deque<Integer> stack = new ArrayDeque<>();
        int j = 0;                                       // next expected output index
        for (int x : input) {
            stack.push(x);
            while (!stack.isEmpty() && stack.peek() == output[j]) {
                stack.pop();                             // matches expected -> pop
                j++;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isStackPermutation(new int[]{1, 2, 3}, new int[]{2, 1, 3})); // true
        System.out.println(isStackPermutation(new int[]{1, 2, 3}, new int[]{3, 1, 2})); // false
    }
}
