/*
 * Graph Representation
 * A graph = vertices (nodes) + edges (connections). Two common ways to store it:
 *
 *   0 --- 1
 *   |   / |
 *   |  /  |
 *   2 --- 3
 *
 * 1. Adjacency MATRIX: matrix[u][v] = 1 if edge u-v exists.
 *    Space O(V^2). Edge check O(1). Good for DENSE graphs or small V.
 * 2. Adjacency LIST: list[u] = neighbours of u.
 *    Space O(V + E). Visiting neighbours is fast. Used in 95% of problems (graphs are usually SPARSE).
 * 3. Edge list: just [u, v, weight] triples. Used by Kruskal / Bellman-Ford.
 */
import java.util.*;

public class GraphRepresentation {

    public static void main(String[] args) {
        int vertices = 4;
        int[][] edges = {{0, 1}, {0, 2}, {1, 2}, {1, 3}, {2, 3}};

        // ---- Adjacency matrix ----
        int[][] matrix = new int[vertices][vertices];
        for (int[] edge : edges) {
            matrix[edge[0]][edge[1]] = 1;
            matrix[edge[1]][edge[0]] = 1;     // undirected: add both directions
        }
        System.out.println("Matrix:");
        for (int[] row : matrix) System.out.println("  " + Arrays.toString(row));
        // [0, 1, 1, 0] / [1, 0, 1, 1] / [1, 1, 0, 1] / [0, 1, 1, 0]

        // ---- Adjacency list ----
        List<List<Integer>> adjacency = new ArrayList<>();
        for (int i = 0; i < vertices; i++) adjacency.add(new ArrayList<>());
        for (int[] edge : edges) {
            adjacency.get(edge[0]).add(edge[1]);
            adjacency.get(edge[1]).add(edge[0]);
        }
        System.out.println("List: " + adjacency);   // [[1, 2], [0, 2, 3], [0, 1, 3], [1, 2]]

        // ---- Weighted directed graph: store {neighbour, weight} pairs ----
        int[][] weightedEdges = {{0, 1, 4}, {0, 2, 1}, {2, 1, 2}};
        List<List<int[]>> weighted = new ArrayList<>();
        for (int i = 0; i < 3; i++) weighted.add(new ArrayList<>());
        for (int[] e : weightedEdges) weighted.get(e[0]).add(new int[]{e[1], e[2]});  // one direction only
        for (int u = 0; u < 3; u++) {
            StringBuilder text = new StringBuilder(u + " ->");
            for (int[] pair : weighted.get(u)) text.append(" ").append(pair[0]).append("(w").append(pair[1]).append(")");
            System.out.println(text);
        }
        // 0 -> 1(w4) 2(w1)   /   1 ->   /   2 -> 1(w2)

        // Degree of a vertex = number of neighbours
        System.out.println("degree of 1 = " + adjacency.get(1).size());   // 3
    }
}
