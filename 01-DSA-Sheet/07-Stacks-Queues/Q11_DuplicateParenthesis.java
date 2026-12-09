import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Q11. Find if an Expression has Duplicate Parenthesis or Not
 * Companies: Flipkart, Oracle, OYO Rooms, Snapdeal, Walmart, Yatra.com, Microsoft, Google
 *
 * Problem : A balanced expression has duplicate brackets if some sub-expression is
 *           surrounded by more than one pair of brackets.
 * Example : "((a+b)+((c+d)))" -> true,   "((a+b)+(c+d))" -> false
 *
 * Approach: Push every char except ')'. On ')', pop until '('.
 *           If nothing was between them (top is '(' immediately), it's a duplicate.
 * Time: O(n)   Space: O(n)
 */
public class Q11_DuplicateParenthesis {

    static boolean hasDuplicate(String exp) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char ch : exp.toCharArray()) {
            if (ch != ')') {
                stack.push(ch);
            } else {
                if (stack.peek() == '(') return true;       // empty pair -> duplicate
                while (stack.peek() != '(') stack.pop();    // remove inside content
                stack.pop();                                // remove '('
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(hasDuplicate("((a+b)+((c+d)))")); // true
        System.out.println(hasDuplicate("((a+b)+(c+d))"));   // false
    }
}
