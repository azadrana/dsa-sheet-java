/*
 * Q23. Journey to the Moon (HackerRank)
 * Companies: Lenskart, Payload
 *
 * Problem : n astronauts; each pair given is from the SAME country. Count the number of
 *           ways to choose 2 astronauts from DIFFERENT countries.
 * Example : n = 5, pairs (0,1) (2,3) (0,4)  ->  6   (countries {0,1,4}, {2,3})
 *
 * Approach: Union-Find to get country sizes. Then count pairs across countries:
 *           running answer += size * (astronauts counted so far).
 * Time: O(n + p)   Space: O(n)
 */
public class Q23_JourneyToTheMoon {

    static int[] parent, size;

    static int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }

    static void union(int a, int b) {
        a = find(a); b = find(b);
        if (a == b) return;
        if (size[a] < size[b]) { int t = a; a = b; b = t; }   // union by size
        parent[b] = a;
        size[a] += size[b];
    }

    static long journeyToMoon(int n, int[][] pairs) {
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) { parent[i] = i; size[i] = 1; }
        for (int[] p : pairs) union(p[0], p[1]);

        long answer = 0, seen = 0;
        for (int i = 0; i < n; i++) {
            if (find(i) == i) {                  // i is the root of a country
                answer += size[i] * seen;        // pair with all earlier countries
                seen += size[i];
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        System.out.println(journeyToMoon(5, new int[][]{{0, 1}, {2, 3}, {0, 4}})); // 6
        System.out.println(journeyToMoon(4, new int[][]{{1, 2}, {2, 3}}));         // 3
    }
}
