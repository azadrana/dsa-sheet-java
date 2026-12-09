import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/*
 * Q17. Prim's Algorithm (Minimum Spanning Tree)
 * Companies: Visa
 *
 * Problem : Total weight of the Minimum Spanning Tree of a connected weighted undirected graph.
 * Example : edges (0,1,2) (0,3,6) (1,2,3) (1,3,8) (1,4,5) (2,4,7) (3,4,9)  ->  16
 *
 * Approach: Grow the tree from vertex 0. Min-heap of {weight, vertex}: always add the
 *           cheapest edge that reaches a NEW vertex.
 * Time: O(E log V)   Space: O(V + E)
 */
public class Q17_PrimsMST {

    static int primMST(int v, List<List<int[]>> adj) {
        boolean[] inTree = new boolean[v];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);   // {weight, node}
        pq.add(new int[]{0, 0});
        int total = 0;

        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int weight = top[0], node = top[1];
            if (inTree[node]) continue;               // already connected
            inTree[node] = true;
            total += weight;                          // take this edge
            for (int[] edge : adj.get(node)) {
                if (!inTree[edge[0]]) pq.add(new int[]{edge[1], edge[0]});
            }
        }
        return total;
    }

    public static void main(String[] args) {
        int v = 5;
        int[][] edges = {{0, 1, 2}, {0, 3, 6}, {1, 2, 3}, {1, 3, 8}, {1, 4, 5}, {2, 4, 7}, {3, 4, 9}};
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
            adj.get(e[1]).add(new int[]{e[0], e[2]});
        }
        System.out.println(primMST(v, adj)); // 16
    }
}
