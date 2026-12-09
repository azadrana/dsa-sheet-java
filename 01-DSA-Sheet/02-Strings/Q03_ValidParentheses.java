import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Q3. Valid Parentheses  (LeetCode 20)
 * Companies: Google
 *
 * Problem : Check if brackets ( ) { } [ ] are opened and closed in the correct order.
 * Example : "()[]{}" -> true,   "(]" -> false
 *
 * Approach: Stack. Push every opening bracket. For a closing bracket, the top of the
 *           stack must be its matching opening bracket.
 * Time: O(n)   Space: O(n)
 */
public class Q03_ValidParentheses {

    static boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();   // ArrayDeque is the modern Stack

        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);                        // opening -> push
            } else {
                if (stack.isEmpty()) return false;     // closing with nothing open
                char top = stack.pop();
                if (ch == ')' && top != '(') return false;
                if (ch == '}' && top != '{') return false;
                if (ch == ']' && top != '[') return false;
            }
        }
        return stack.isEmpty();                        // everything must be closed
    }

    public static void main(String[] args) {
        System.out.println(isValid("()[]{}")); // true
        System.out.println(isValid("(]"));     // false
        System.out.println(isValid("{[]}"));   // true
    }
}
