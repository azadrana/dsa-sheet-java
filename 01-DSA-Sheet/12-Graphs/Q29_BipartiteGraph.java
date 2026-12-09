import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/*
 * Q29. Bipartite Graph  (LeetCode 785)
 * Companies: Microsoft, Flipkart
 *
 * Problem : Can the vertices be split into two groups with every edge going across groups?
 * Example : [[1,3],[0,2],[1,3],[0,2]] (square) -> true;  [[1,2,3],[0,2],[0,1,3],[0,2]] -> false
 *
 * Approach: BFS 2-coloring. Color the start 0; every neighbour gets the opposite color.
 *           If a neighbour already has the SAME color -> not bipartite.
 *           Run from every uncolored vertex (graph may be disconnected).
 * Time: O(V + E)   Space: O(V)
 */
public class Q29_BipartiteGraph {

    static boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);
        for (int start = 0; start < n; start++) {
            if (color[start] != -1) continue;
            Queue<Integer> queue = new LinkedList<>();
            queue.add(start);
            color[start] = 0;
            while (!queue.isEmpty()) {
                int node = queue.poll();
                for (int next : graph[node]) {
                    if (color[next] == -1) {
                        color[next] = 1 - color[node];          // opposite color
                        queue.add(next);
                    } else if (color[next] == color[node]) {
                        return false;                           // conflict
                    }
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isBipartite(new int[][]{{1, 3}, {0, 2}, {1, 3}, {0, 2}}));          // true
        System.out.println(isBipartite(new int[][]{{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}}));    // false
    }
}
