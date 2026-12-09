import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/*
 * Q39. Water Jug Problem (BFS on states)
 * Companies: Intuit, Uber
 *
 * Problem : Jugs of capacity a and b (no markings). Allowed: fill a jug, empty a jug, pour one
 *           into the other. Minimum steps to have exactly d litres in either jug (-1 if impossible).
 * Example : a = 4, b = 3, d = 2  ->  4
 *
 * Approach: Each state is (x, y) = water in each jug. BFS over the 6 possible moves gives the
 *           minimum number of steps.
 * Time: O(a * b)   Space: O(a * b)
 */
public class Q39_WaterJugBFS {

    static int minSteps(int a, int b, int d) {
        Set<String> visited = new HashSet<>();
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{0, 0, 0});                  // {jugA, jugB, steps}
        visited.add("0,0");

        while (!queue.isEmpty()) {
            int[] s = queue.poll();
            int x = s[0], y = s[1];
            if (x == d || y == d) return s[2];

            int pourAtoB = Math.min(x, b - y), pourBtoA = Math.min(y, a - x);
            int[][] nextStates = {
                {a, y}, {x, b},                         // fill A, fill B
                {0, y}, {x, 0},                         // empty A, empty B
                {x - pourAtoB, y + pourAtoB},           // pour A -> B
                {x + pourBtoA, y - pourBtoA}            // pour B -> A
            };
            for (int[] ns : nextStates) {
                if (visited.add(ns[0] + "," + ns[1])) queue.add(new int[]{ns[0], ns[1], s[2] + 1});
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(minSteps(4, 3, 2)); // 4
        System.out.println(minSteps(6, 4, 1)); // -1 (gcd is 2)
    }
}
