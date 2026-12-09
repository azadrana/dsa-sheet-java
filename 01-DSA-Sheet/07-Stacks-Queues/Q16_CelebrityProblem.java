import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Q16. The Celebrity Problem (Stack approach)
 * Companies: Google, Visa, Apple
 *
 * Problem : In a party of n people, a celebrity is known by everyone but knows nobody.
 *           M[i][j] = 1 means i knows j. Find the celebrity (or -1).
 * Example : M = [[0,1,0],[0,0,0],[0,1,0]]  ->  1
 *
 * Approach: Push everyone on a stack. Pop two people a and b:
 *           if a knows b, a can't be the celebrity -> push b; else push a.
 *           The last person left is the only candidate -> verify the candidate.
 * Time: O(n)   Space: O(n)
 */
public class Q16_CelebrityProblem {

    static int findCelebrity(int[][] M) {
        int n = M.length;
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) stack.push(i);

        while (stack.size() > 1) {
            int a = stack.pop(), b = stack.pop();
            if (M[a][b] == 1) stack.push(b);     // a knows b -> a is not celebrity
            else stack.push(a);                  // a doesn't know b -> b is not celebrity
        }

        int candidate = stack.pop();
        for (int i = 0; i < n; i++) {            // verify
            if (i == candidate) continue;
            if (M[candidate][i] == 1 || M[i][candidate] == 0) return -1;
        }
        return candidate;
    }

    public static void main(String[] args) {
        int[][] M = {{0, 1, 0}, {0, 0, 0}, {0, 1, 0}};
        System.out.println(findCelebrity(M)); // 1
    }
}
