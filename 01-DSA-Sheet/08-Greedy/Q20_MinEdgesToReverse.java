import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

/*
 * Q20. Minimum Edges to Reverse to Make a Path from Source to Destination
 *
 * Problem : Directed graph. Find the minimum number of edges to reverse so that there is
 *           a path from src to dest.
 * Example : edges 0->1, 2->1, 2->3, 5->1, 4->5, 6->4, 6->3; src = 0, dest = 6  ->  2
 *
 * Approach: For every edge u->v add (u->v, cost 0) and the reverse (v->u, cost 1).
 *           Shortest path from src to dest = minimum reversals.
 *           Costs are only 0/1, so use 0-1 BFS with a deque
 *           (cost 0 -> push front, cost 1 -> push back).
 * Time: O(V + E)   Space: O(V + E)
 */
public class Q20_MinEdgesToReverse {

    static int minReversals(int n, int[][] edges, int src, int dest) {
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        for (int[] e : edges) {
            graph.get(e[0]).add(new int[]{e[1], 0});   // original edge, free
            graph.get(e[1]).add(new int[]{e[0], 1});   // reversed edge, costs 1
        }

        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        Deque<Integer> deque = new ArrayDeque<>();
        deque.add(src);

        while (!deque.isEmpty()) {
            int u = deque.pollFirst();
            for (int[] edge : graph.get(u)) {
                int v = edge[0], w = edge[1];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    if (w == 0) deque.addFirst(v);     // cheaper -> process first
                    else deque.addLast(v);
                }
            }
        }
        return dist[dest] == Integer.MAX_VALUE ? -1 : dist[dest];
    }

    public static void main(String[] args) {
        int[][] edges = {{0, 1}, {2, 1}, {2, 3}, {5, 1}, {4, 5}, {6, 4}, {6, 3}};
        System.out.println(minReversals(7, edges, 0, 6)); // 2
    }
}
