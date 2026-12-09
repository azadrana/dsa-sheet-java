/*
 * Topological Sort (only for a DAG: Directed Acyclic Graph)
 * An ordering where for every edge u -> v, u comes BEFORE v.
 * Real life: course prerequisites, build order of modules, task scheduling.
 *
 * 1. Kahn's algorithm (BFS): repeatedly take nodes with in-degree 0 (no remaining prerequisites).
 *    If fewer than V nodes come out -> the graph has a CYCLE.
 * 2. DFS: after finishing all descendants of a node, push it on a stack. Reverse = topo order.
 * Time O(V + E), Space O(V)
 *
 * Example: 5 -> 0, 5 -> 2, 4 -> 0, 4 -> 1, 2 -> 3, 3 -> 1
 */
import java.util.*;

public class TopologicalSort {

    static List<Integer> kahn(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        int[] inDegree = new int[n];
        for (int[] e : edges) {
            graph.get(e[0]).add(e[1]);
            inDegree[e[1]]++;                       // e[1] has one more prerequisite
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (inDegree[i] == 0) queue.offer(i);   // ready to start

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                inDegree[next]--;                   // one prerequisite done
                if (inDegree[next] == 0) queue.offer(next);
            }
        }
        return order.size() == n ? order : List.of();   // empty list = cycle found
    }

    static List<Integer> dfsTopo(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        for (int[] e : edges) graph.get(e[0]).add(e[1]);

        boolean[] visited = new boolean[n];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (!visited[i]) dfs(graph, i, visited, stack);

        return new ArrayList<>(stack);              // stack top first = topo order
    }

    static void dfs(List<List<Integer>> graph, int node, boolean[] visited, Deque<Integer> stack) {
        visited[node] = true;
        for (int next : graph.get(node)) if (!visited[next]) dfs(graph, next, visited, stack);
        stack.push(node);                           // pushed after all its descendants
    }

    public static void main(String[] args) {
        int[][] edges = {{5, 0}, {5, 2}, {4, 0}, {4, 1}, {2, 3}, {3, 1}};
        System.out.println(kahn(6, edges));       // [4, 5, 0, 2, 3, 1]
        System.out.println(dfsTopo(6, edges));    // [5, 4, 2, 3, 1, 0]
        // both are valid: every edge goes left -> right

        int[][] withCycle = {{0, 1}, {1, 2}, {2, 0}};
        System.out.println(kahn(3, withCycle));   // [] (cycle -> no topological order)
    }
}
