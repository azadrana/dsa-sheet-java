import java.util.Arrays;

/*
 * Q16. Hamiltonian Cycle (Backtracking)
 * Companies: Amazon
 *
 * Problem : Find a cycle that visits every vertex exactly once and returns to the start.
 * Example : graph in main()  ->  0 1 2 4 3 0
 *
 * Approach: Backtracking. path[0] = 0. For position pos, try each vertex v that is
 *           adjacent to path[pos-1] and not already in the path. At the end, check that
 *           the last vertex connects back to vertex 0.
 * Time: O(n!)   Space: O(n)
 */
public class Q16_HamiltonianCycle {

    static boolean solve(int[][] graph, int[] path, boolean[] inPath, int pos) {
        int n = graph.length;
        if (pos == n) return graph[path[pos - 1]][path[0]] == 1;   // can we return to start?

        for (int v = 1; v < n; v++) {
            if (graph[path[pos - 1]][v] == 1 && !inPath[v]) {
                path[pos] = v;                  // add v to the path
                inPath[v] = true;
                if (solve(graph, path, inPath, pos + 1)) return true;
                inPath[v] = false;              // remove v (backtrack)
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] graph = {
            {0, 1, 0, 1, 0},
            {1, 0, 1, 1, 1},
            {0, 1, 0, 0, 1},
            {1, 1, 0, 0, 1},
            {0, 1, 1, 1, 0}
        };
        int[] path = new int[graph.length];
        boolean[] inPath = new boolean[graph.length];
        path[0] = 0;
        inPath[0] = true;
        if (solve(graph, path, inPath, 1)) {
            System.out.println(Arrays.toString(path) + " -> back to 0"); // [0, 1, 2, 4, 3]
        } else {
            System.out.println("No Hamiltonian cycle");
        }
    }
}
