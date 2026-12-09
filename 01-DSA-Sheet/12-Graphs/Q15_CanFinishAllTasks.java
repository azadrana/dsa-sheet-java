import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/*
 * Q15. Find Whether it is Possible to Finish all Tasks (Course Schedule)  (LeetCode 207)
 * Companies: Directi, ShareChat
 *
 * Problem : n tasks, pairs (a, b) mean "to do a you must first do b". Can all be done?
 * Example : n = 2, [(1, 0)]          ->  true
 *           n = 2, [(1, 0), (0, 1)]  ->  false (circular dependency)
 *
 * Approach: Possible iff the dependency graph has no cycle.
 *           Kahn's algorithm: if all n tasks get processed, there is no cycle.
 * Time: O(V + E)   Space: O(V + E)
 */
public class Q15_CanFinishAllTasks {

    static boolean canFinish(int n, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        int[] inDegree = new int[n];
        for (int[] p : prerequisites) { adj.get(p[1]).add(p[0]); inDegree[p[0]]++; }   // b -> a

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) if (inDegree[i] == 0) queue.add(i);
        int done = 0;
        while (!queue.isEmpty()) {
            int task = queue.poll();
            done++;
            for (int next : adj.get(task)) if (--inDegree[next] == 0) queue.add(next);
        }
        return done == n;                  // some task stuck -> cycle
    }

    public static void main(String[] args) {
        System.out.println(canFinish(2, new int[][]{{1, 0}}));           // true
        System.out.println(canFinish(2, new int[][]{{1, 0}, {0, 1}}));   // false
    }
}
