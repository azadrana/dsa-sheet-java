import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Q38. Chinese Postman (Route Inspection) Problem
 * Companies: Intuit
 *
 * Problem : Shortest closed route that travels EVERY edge at least once (undirected, connected).
 * Example : square 0-1-2-3-0 (weights 1) + diagonal 0-2 (weight 1)  ->  6
 *
 * Approach:
 *   - If every vertex has even degree, an Euler circuit exists: answer = sum of all edges.
 *   - Otherwise some edges must be repeated. Pair up the odd-degree vertices so that the sum
 *     of shortest paths between pairs is minimum (Floyd Warshall + bitmask DP over odd vertices).
 *   - Answer = sum of edges + minimum pairing cost.
 * Time: O(V^3 + 2^k * k)  k = odd vertices   Space: O(V^2 + 2^k)
 */
public class Q38_ChinesePostman {

    static final int INF = 1_000_000;

    static int chinesePostman(int n, int[][] edges) {
        int[][] dist = new int[n][n];
        for (int[] row : dist) Arrays.fill(row, INF);
        for (int i = 0; i < n; i++) dist[i][i] = 0;
        int[] degree = new int[n];
        int total = 0;
        for (int[] e : edges) {
            total += e[2];
            degree[e[0]]++;
            degree[e[1]]++;
            dist[e[0]][e[1]] = Math.min(dist[e[0]][e[1]], e[2]);
            dist[e[1]][e[0]] = Math.min(dist[e[1]][e[0]], e[2]);
        }
        for (int k = 0; k < n; k++)                          // Floyd Warshall
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);

        List<Integer> odd = new ArrayList<>();
        for (int i = 0; i < n; i++) if (degree[i] % 2 == 1) odd.add(i);
        int k = odd.size();
        if (k == 0) return total;                            // Euler circuit exists

        int[] dp = new int[1 << k];                          // dp[mask] = min cost to pair vertices in mask
        Arrays.fill(dp, INF);
        dp[0] = 0;
        for (int mask = 0; mask < (1 << k); mask++) {
            if (dp[mask] == INF) continue;
            int first = 0;
            while (first < k && (mask & (1 << first)) != 0) first++;   // first unpaired vertex
            if (first == k) continue;
            for (int second = first + 1; second < k; second++) {
                if ((mask & (1 << second)) != 0) continue;
                int next = mask | (1 << first) | (1 << second);
                dp[next] = Math.min(dp[next], dp[mask] + dist[odd.get(first)][odd.get(second)]);
            }
        }
        return total + dp[(1 << k) - 1];
    }

    public static void main(String[] args) {
        int[][] edges = {{0, 1, 1}, {1, 2, 1}, {2, 3, 1}, {3, 0, 1}, {0, 2, 1}};
        System.out.println(chinesePostman(4, edges)); // 6  (5 edges + repeat diagonal 0-2)
    }
}
