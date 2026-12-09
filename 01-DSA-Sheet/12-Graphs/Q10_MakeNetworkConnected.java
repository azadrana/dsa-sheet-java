/*
 * Q10. Number of Operations to Make Network Connected  (LeetCode 1319)
 * Companies: Samsung
 *
 * Problem : n computers, cables between pairs. You can move a cable anywhere.
 *           Minimum moves to connect all computers (-1 if not enough cables).
 * Example : n = 4, cables (0,1) (0,2) (1,2)  ->  1
 *
 * Approach: Need at least n - 1 cables. Count connected components with Union-Find;
 *           answer = components - 1 (each extra cable joins two components).
 * Time: O(E * alpha(n))   Space: O(n)
 */
public class Q10_MakeNetworkConnected {

    static int[] parent;

    static int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }

    static int makeConnected(int n, int[][] connections) {
        if (connections.length < n - 1) return -1;     // not enough cables
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        int components = n;
        for (int[] c : connections) {
            int a = find(c[0]), b = find(c[1]);
            if (a != b) {                              // joins two components
                parent[a] = b;
                components--;
            }
        }
        return components - 1;
    }

    public static void main(String[] args) {
        System.out.println(makeConnected(4, new int[][]{{0, 1}, {0, 2}, {1, 2}}));                  // 1
        System.out.println(makeConnected(6, new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 2}}));          // -1
    }
}
