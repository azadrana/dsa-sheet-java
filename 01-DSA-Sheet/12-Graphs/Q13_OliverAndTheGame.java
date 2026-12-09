import java.util.ArrayList;
import java.util.List;

/*
 * Q13. Oliver and the Game (HackerEarth)
 * Companies: ShareChat, Directi
 *
 * Problem : Houses form a tree rooted at 1 (King's Mansion). Oliver hides at X, Bob is at Y.
 *           Query type 0: Bob moves TOWARDS the mansion (up the tree) from Y.
 *           Query type 1: Bob moves AWAY from the mansion (down the subtree) from Y.
 *           Can Bob find Oliver?
 * Example : tree edges 1-2, 1-3, 2-6, 2-7, 6-9, 7-8, 3-4, 3-5, 5-10
 *           (0, 2, 8) -> YES   (1, 2, 8) -> NO   (1, 6, 5) -> NO   (0, 6, 5) -> NO   (1, 9, 1) -> YES
 *
 * Approach: One DFS assigns entry time in[] and exit time out[] to each node.
 *           u is an ancestor of v  <=>  in[u] <= in[v] and out[v] <= out[u].
 *           Type 0: X must be an ancestor of Y.   Type 1: Y must be an ancestor of X.
 * Time: O(n) preprocessing, O(1) per query   Space: O(n)
 */
public class Q13_OliverAndTheGame {

    static int[] in, out;
    static int timer = 0;

    static void dfs(int node, int parent, List<List<Integer>> adj) {
        in[node] = timer++;                         // entering node
        for (int next : adj.get(node)) {
            if (next != parent) dfs(next, node, adj);
        }
        out[node] = timer++;                        // leaving node
    }

    static boolean isAncestor(int u, int v) {
        return in[u] <= in[v] && out[v] <= out[u];
    }

    static String query(int type, int x, int y) {
        if (type == 0) return isAncestor(x, y) ? "YES" : "NO";   // Bob goes up from y
        return isAncestor(y, x) ? "YES" : "NO";                   // Bob goes down from y
    }

    public static void main(String[] args) {
        int n = 10;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());
        int[][] edges = {{1, 2}, {1, 3}, {2, 6}, {2, 7}, {6, 9}, {7, 8}, {3, 4}, {3, 5}, {5, 10}};
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }

        in = new int[n + 1];
        out = new int[n + 1];
        dfs(1, 0, adj);

        int[][] queries = {{0, 2, 8}, {1, 2, 8}, {1, 6, 5}, {0, 6, 5}, {1, 9, 1}};
        for (int[] q : queries) System.out.print(query(q[0], q[1], q[2]) + " ");   // YES NO NO NO YES
        System.out.println();
    }
}
