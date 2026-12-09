/*
 * Q4. Number of Triangles in an Undirected Graph
 * Companies: IBM
 *
 * Problem : Count triangles (3 vertices all connected to each other).
 * Example : adjacency matrix in main()  ->  2
 *
 * Approach: Check every triple i < j < k: if all three edges exist, it's a triangle.
 *           (Alternative: trace(A^3) / 6 using matrix multiplication.)
 * Time: O(V^3)   Space: O(1)
 */
public class Q04_NumberOfTriangles {

    static int countTriangles(int[][] graph) {
        int n = graph.length, count = 0;
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                for (int k = j + 1; k < n; k++)
                    if (graph[i][j] == 1 && graph[j][k] == 1 && graph[k][i] == 1) count++;
        return count;
    }

    public static void main(String[] args) {
        int[][] graph = {
            {0, 1, 1, 0},
            {1, 0, 1, 1},
            {1, 1, 0, 1},
            {0, 1, 1, 0}
        };
        System.out.println(countTriangles(graph)); // 2  (0-1-2 and 1-2-3)
    }
}
