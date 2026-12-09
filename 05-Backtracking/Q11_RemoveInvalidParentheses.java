import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/*
 * Q11. Remove Invalid Parentheses  (LeetCode 301)
 * Companies: Uber
 *
 * Problem : Remove the minimum number of brackets to make the string valid.
 *           Return all possible results.
 * Example : "()())()"  ->  ["(())()", "()()()"]
 *
 * Approach: BFS level by level. Level k = strings with k characters removed.
 *           The first level that has any valid string gives the answer (minimum removals).
 * Time: O(n * 2^n) worst   Space: O(2^n)
 */
public class Q11_RemoveInvalidParentheses {

    static List<String> removeInvalidParentheses(String s) {
        List<String> result = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        queue.add(s);
        visited.add(s);
        boolean found = false;

        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (isValid(current)) {
                result.add(current);
                found = true;                       // don't go to deeper levels
            }
            if (found) continue;

            for (int i = 0; i < current.length(); i++) {
                char ch = current.charAt(i);
                if (ch != '(' && ch != ')') continue;                // only remove brackets
                String next = current.substring(0, i) + current.substring(i + 1);
                if (visited.add(next)) queue.add(next);              // new string -> explore
            }
        }
        return result;
    }

    static boolean isValid(String s) {
        int open = 0;
        for (char ch : s.toCharArray()) {
            if (ch == '(') open++;
            else if (ch == ')') {
                if (open == 0) return false;        // closing without opening
                open--;
            }
        }
        return open == 0;
    }

    public static void main(String[] args) {
        System.out.println(removeInvalidParentheses("()())()")); // [(())(), ()()()]
        System.out.println(removeInvalidParentheses("(a)())()")); // [(a())(), (a)()()]
    }
}
