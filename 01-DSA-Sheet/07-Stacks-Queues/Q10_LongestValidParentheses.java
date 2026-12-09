import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Q10. Longest Valid String (Longest Valid Parentheses)  (LeetCode 32)
 * Companies: Google, Microsoft
 *
 * Problem : Length of the longest valid (well-formed) parentheses substring.
 * Example : ")()())"  ->  4   ("()()")
 *
 * Approach: Stack of indexes. Push -1 as a base.
 *   '(' -> push index.
 *   ')' -> pop. If stack becomes empty, push current index as the new base;
 *          else length = i - stack.peek().
 * Time: O(n)   Space: O(n)
 */
public class Q10_LongestValidParentheses {

    static int longestValid(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1);                          // base for length calculation
        int best = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();                     // match with last '(' (or remove base)
                if (stack.isEmpty()) stack.push(i);           // new base
                else best = Math.max(best, i - stack.peek()); // valid length
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestValid(")()())"));   // 4
        System.out.println(longestValid("(()"));      // 2
    }
}
