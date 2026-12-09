/*
 * Q23. The Celebrity Problem (Two Pointer approach - O(1) space)
 * Companies: Google, Visa, Apple
 *
 * Problem : Same as Q16 — find the person known by everyone who knows nobody.
 *           (This sheet lists the question twice, so here is the optimal O(1)-space method.)
 * Example : M = [[0,1,0],[0,0,0],[0,1,0]]  ->  1
 *
 * Approach: Two pointers a = 0, b = n - 1.
 *           If a knows b -> a is not the celebrity (a++), else b is not (b--).
 *           When a == b we have the only candidate. Verify it.
 * Time: O(n)   Space: O(1)
 */
public class Q23_CelebrityTwoPointer {

    static int findCelebrity(int[][] M) {
        int a = 0, b = M.length - 1;
        while (a < b) {
            if (M[a][b] == 1) a++;     // a knows someone -> not celebrity
            else b--;                  // a does not know b -> b is not celebrity
        }
        for (int i = 0; i < M.length; i++) {      // verify candidate a
            if (i != a && (M[a][i] == 1 || M[i][a] == 0)) return -1;
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println(findCelebrity(new int[][]{{0, 1, 0}, {0, 0, 0}, {0, 1, 0}})); // 1
        System.out.println(findCelebrity(new int[][]{{0, 1}, {1, 0}}));                 // -1
    }
}
