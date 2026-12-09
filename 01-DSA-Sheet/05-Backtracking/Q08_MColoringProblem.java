/*
 * Q8. M Coloring Problem
 * Companies: Amazon
 *
 * Problem : Can the vertices of an undirected graph be colored with at most m colors
 *           so that no two adjacent vertices share a color?
 * Example : 4 vertices, edges (0-1),(1-2),(2-3),(3-0),(0-2), m = 3  ->  true
 *
 * Approach: Backtracking. Assign colors to vertices one by one. For vertex v, try each
 *           color 1..m that no neighbour already has; recurse; undo on failure.
 * Time: O(m^V)   Space: O(V)
 */
public class Q08_MColoringProblem {

    static boolean graphColoring(boolean[][] graph, int m) {
        int[] color = new int[graph.length];       // 0 = not colored yet
        return assign(graph, m, color, 0);
    }

    static boolean assign(boolean[][] graph, int m, int[] color, int vertex) {
        if (vertex == graph.length) return true;   // every vertex colored

        for (int c = 1; c <= m; c++) {
            if (isSafe(graph, color, vertex, c)) {
                color[vertex] = c;                 // give color c
                if (assign(graph, m, color, vertex + 1)) return true;
                color[vertex] = 0;                 // undo
            }
        }
        return false;
    }

    static boolean isSafe(boolean[][] graph, int[] color, int vertex, int c) {
        for (int other = 0; other < graph.length; other++) {
            if (graph[vertex][other] && color[other] == c) return false;  // neighbour has c
        }
        return true;
    }

    public static void main(String[] args) {
        int n = 4;
        boolean[][] graph = new boolean[n][n];
        int[][] edges = {{0, 1}, {1, 2}, {2, 3}, {3, 0}, {0, 2}};
        for (int[] e : edges) graph[e[0]][e[1]] = graph[e[1]][e[0]] = true;
        System.out.println(graphColoring(graph, 3)); // true
        System.out.println(graphColoring(graph, 2)); // false
    }
}
