import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Q20. Graph Coloring (Greedy)
 * Companies: Morgan Stanley
 *
 * Problem : Color vertices so that no two adjacent vertices share a color, using few colors.
 *           (Minimum colors is NP-hard; greedy uses at most maxDegree + 1 colors.)
 * Example : edges 0-1, 0-2, 1-2, 1-3, 2-3, 3-4  ->  colors [0, 1, 2, 0, 1]
 *
 * Approach: Process vertices in order; give each vertex the smallest color not used by
 *           its already-colored neighbours.
 * Time: O(V + E)   Space: O(V)
 */
public class Q20_GraphColoringGreedy {

    static int[] greedyColoring(int v, List<List<Integer>> adj) {
        int[] color = new int[v];
        Arrays.fill(color, -1);
        color[0] = 0;
        boolean[] used = new boolean[v];

        for (int node = 1; node < v; node++) {
            for (int next : adj.get(node)) if (color[next] != -1) used[color[next]] = true;  // taken colors
            int c = 0;
            while (used[c]) c++;                     // smallest free color
            color[node] = c;
            for (int next : adj.get(node)) if (color[next] != -1) used[color[next]] = false; // reset
        }
        return color;
    }

    public static void main(String[] args) {
        int v = 5;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        int[][] edges = {{0, 1}, {0, 2}, {1, 2}, {1, 3}, {2, 3}, {3, 4}};
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
        System.out.println(Arrays.toString(greedyColoring(v, adj))); // [0, 1, 2, 0, 1]
    }
}
