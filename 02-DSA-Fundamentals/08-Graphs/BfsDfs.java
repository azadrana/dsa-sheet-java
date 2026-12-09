/*
 * BFS and DFS (the two ways to explore a graph)
 *
 * BFS (Breadth First Search): visit by LAYERS using a QUEUE.
 *     -> shortest path in an UNWEIGHTED graph (fewest edges).
 * DFS (Depth First Search): go as DEEP as possible, then backtrack. Uses recursion / a STACK.
 *     -> connected components, cycle detection, topological sort, path existence.
 * Both: Time O(V + E), Space O(V). ALWAYS keep a visited[] array (graphs can have cycles).
 *
 * Graph used:  0 - 1 - 3      5 - 6
 *              |   |
 *              2 - 4
 */
import java.util.*;

public class BfsDfs {

    static List<List<Integer>> buildGraph(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        for (int[] e : edges) {
            graph.get(e[0]).add(e[1]);
            graph.get(e[1]).add(e[0]);
        }
        return graph;
    }

    static List<Integer> bfs(List<List<Integer>> graph, int start) {
        List<Integer> order = new ArrayList<>();
        boolean[] visited = new boolean[graph.size()];
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(start);
        visited[start] = true;                 // mark when ADDING to the queue (avoids duplicates)
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                if (!visited[next]) {
                    visited[next] = true;
                    queue.offer(next);
                }
            }
        }
        return order;
    }

    static void dfs(List<List<Integer>> graph, int node, boolean[] visited, List<Integer> order) {
        visited[node] = true;
        order.add(node);
        for (int next : graph.get(node)) {
            if (!visited[next]) dfs(graph, next, visited, order);   // go deeper
        }
    }

    // Shortest distance (in edges) from start to every node, -1 if unreachable
    static int[] shortestDistances(List<List<Integer>> graph, int start) {
        int[] distance = new int[graph.size()];
        Arrays.fill(distance, -1);
        Queue<Integer> queue = new ArrayDeque<>();
        distance[start] = 0;
        queue.offer(start);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            for (int next : graph.get(node)) {
                if (distance[next] == -1) {               // not visited yet
                    distance[next] = distance[node] + 1;  // one more edge than its parent
                    queue.offer(next);
                }
            }
        }
        return distance;
    }

    // Count connected components: start a DFS from every unvisited node
    static int countComponents(List<List<Integer>> graph) {
        boolean[] visited = new boolean[graph.size()];
        int components = 0;
        for (int node = 0; node < graph.size(); node++) {
            if (!visited[node]) {
                components++;
                dfs(graph, node, visited, new ArrayList<>());
            }
        }
        return components;
    }

    // Grid version (number of islands): each '1' cell is a node, neighbours are up/down/left/right
    static int numberOfIslands(char[][] grid) {
        int islands = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] == '1') {
                    islands++;
                    sinkIsland(grid, row, col);       // mark the whole island as visited
                }
            }
        }
        return islands;
    }

    static void sinkIsland(char[][] grid, int row, int col) {
        if (row < 0 || col < 0 || row >= grid.length || col >= grid[0].length || grid[row][col] != '1') return;
        grid[row][col] = '0';                         // visited
        sinkIsland(grid, row + 1, col);
        sinkIsland(grid, row - 1, col);
        sinkIsland(grid, row, col + 1);
        sinkIsland(grid, row, col - 1);
    }

    public static void main(String[] args) {
        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 4}, {5, 6}};
        List<List<Integer>> graph = buildGraph(7, edges);

        System.out.println("BFS " + bfs(graph, 0));                    // [0, 1, 2, 3, 4]
        List<Integer> order = new ArrayList<>();
        dfs(graph, 0, new boolean[7], order);
        System.out.println("DFS " + order);                            // [0, 1, 3, 4, 2]
        System.out.println(Arrays.toString(shortestDistances(graph, 0))); // [0, 1, 1, 2, 2, -1, -1]
        System.out.println("components " + countComponents(graph));    // 2

        char[][] grid = {
            {'1', '1', '0', '0'},
            {'1', '0', '0', '1'},
            {'0', '0', '1', '1'},
            {'0', '0', '0', '0'}};
        System.out.println("islands " + numberOfIslands(grid));        // 2
    }
}
