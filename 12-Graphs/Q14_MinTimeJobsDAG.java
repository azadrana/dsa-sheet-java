import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/*
 * Q14. Minimum Time Taken by Each Job to be Completed given by a DAG
 * Companies: Amazon
 *
 * Problem : Jobs are vertices; edge u -> v means v can start only after u finishes.
 *           Each job takes 1 unit time, and any number of jobs can run in parallel.
 *           Find the earliest finishing time of every job.
 * Example : n = 10, edges 1->3,1->4,1->5,2->3,2->8,2->9,3->6,4->6,4->8,5->8,6->7,7->8,8->10
 *           -> 1 1 2 2 2 3 4 5 2 6
 *
 * Approach: Kahn's topological sort level by level.
 *           time[v] = max(time[v], time[u] + 1) when processing edge u -> v.
 * Time: O(V + E)   Space: O(V)
 */
public class Q14_MinTimeJobsDAG {

    static int[] minTime(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());
        int[] inDegree = new int[n + 1];
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); inDegree[e[1]]++; }

        int[] time = new int[n + 1];
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 1; i <= n; i++) {
            if (inDegree[i] == 0) { queue.add(i); time[i] = 1; }   // can start immediately
        }
        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v : adj.get(u)) {
                time[v] = Math.max(time[v], time[u] + 1);           // wait for u
                if (--inDegree[v] == 0) queue.add(v);
            }
        }
        return Arrays.copyOfRange(time, 1, n + 1);
    }

    public static void main(String[] args) {
        int[][] edges = {{1, 3}, {1, 4}, {1, 5}, {2, 3}, {2, 8}, {2, 9}, {3, 6}, {4, 6}, {4, 8},
                         {5, 8}, {6, 7}, {7, 8}, {8, 10}};
        System.out.println(Arrays.toString(minTime(10, edges))); // [1, 1, 2, 2, 2, 3, 4, 5, 2, 6]
    }
}
