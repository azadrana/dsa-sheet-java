import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Q13. Count Natural Numbers whose all Permutations are Greater than (or equal to) the Number
 * Companies: Amazon
 *
 * Problem : Count numbers x in [1, n] such that every permutation of x's digits is >= x.
 *           This is true exactly when the digits are in non-decreasing order (e.g. 1, 12, 159).
 * Example : n = 15  ->  14   (all 1..15 except 10)
 *
 * Approach: Generate such numbers using a stack (DFS).
 *   Start with digits 1..9. From number x with last digit d, we can append any digit
 *   from d to 9. Count every generated number <= n.
 * Time: O(answer)   Space: O(answer)
 */
public class Q13_CountNumbersWithAllPermutationsGreater {

    static int countNumbers(int n) {
        int count = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        for (int d = 1; d <= 9; d++) {
            if (d <= n) {
                stack.push(d);
                count++;
            }
        }
        while (!stack.isEmpty()) {
            int x = stack.pop();
            for (int d = x % 10; d <= 9; d++) {          // digits not smaller than last digit
                long next = x * 10L + d;
                if (next <= n) {
                    stack.push((int) next);
                    count++;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countNumbers(15));  // 14
        System.out.println(countNumbers(100)); // 54
    }
}
