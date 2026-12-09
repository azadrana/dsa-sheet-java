/*
 * Q19. Floyd Warshall (All-Pairs Shortest Paths)
 * Companies: Google, Uber
 *
 * Problem : Shortest distance between EVERY pair of vertices.
 * Example : matrix in main() (INF = no edge)
 *
 * Approach: DP over intermediate vertices. For each k, try going i -> k -> j:
 *           dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j]).
 * Time: O(V^3)   Space: O(V^2)
 */
public class Q19_FloydWarshall {

    static final int INF = 99999;

    static void floydWarshall(int[][] dist) {
        int n = dist.length;
        for (int k = 0; k < n; k++)                       // allow vertex k as a stop
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    if (dist[i][k] + dist[k][j] < dist[i][j]) dist[i][j] = dist[i][k] + dist[k][j];
    }

    public static void main(String[] args) {
        int[][] dist = {
            {0, 5, INF, 10},
            {INF, 0, 3, INF},
            {INF, INF, 0, 1},
            {INF, INF, INF, 0}
        };
        floydWarshall(dist);
        for (int[] row : dist) {
            StringBuilder sb = new StringBuilder();
            for (int d : row) sb.append(d == INF ? "INF" : d).append(" ");
            System.out.println(sb.toString().trim());
        }
        // 0 5 8 9 / INF 0 3 4 / INF INF 0 1 / INF INF INF 0
    }
}
