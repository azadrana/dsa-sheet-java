import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/*
 * Q36. Two Clique Problem
 * Companies: Microsoft
 *
 * Problem : Can the vertices be divided into two groups such that each group is a clique
 *           (every two vertices inside a group are connected)?
 * Example : graph in main() -> true
 *
 * Approach: Two vertices that are NOT connected must be in different groups.
 *           So build the COMPLEMENT graph; the answer is "yes" iff the complement is bipartite.
 * Time: O(V^2)   Space: O(V^2)
 */
public class Q36_TwoCliqueProblem {

    static boolean canBeDividedIntoTwoCliques(int[][] g) {
        int n = g.length;
        int[][] complement = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (i != j) complement[i][j] = 1 - g[i][j];   // edge where original has none

        int[] color = new int[n];
        Arrays.fill(color, -1);
        for (int s = 0; s < n; s++) {                         // bipartite check (BFS)
            if (color[s] != -1) continue;
            Queue<Integer> q = new LinkedList<>();
            q.add(s);
            color[s] = 0;
            while (!q.isEmpty()) {
                int u = q.poll();
                for (int v = 0; v < n; v++) {
                    if (complement[u][v] == 0) continue;
                    if (color[v] == -1) { color[v] = 1 - color[u]; q.add(v); }
                    else if (color[v] == color[u]) return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] g = {
            {0, 1, 1, 1, 0},
            {1, 0, 1, 0, 0},
            {1, 1, 0, 0, 0},
            {0, 1, 0, 0, 1},
            {0, 0, 0, 1, 0}
        };
        System.out.println(canBeDividedIntoTwoCliques(g)); // true  ({0,1,2} and {3,4})
    }
}
