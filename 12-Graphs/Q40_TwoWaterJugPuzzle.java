/*
 * Q40. Water Jug 2 (Two Water Jug Puzzle - math approach)
 * Companies: MakeMyTrip, MAQ Software
 *
 * Problem : Same puzzle as Q39: minimum steps to measure d litres with jugs m and n.
 * Example : m = 3, n = 5, d = 4  ->  6
 *
 * Approach:
 *   1. Possible only if d <= max(m, n) and d % gcd(m, n) == 0 (Bezout's identity).
 *   2. Simulate the two natural strategies and take the smaller step count:
 *      (a) always pour from jug m into jug n, (b) always pour from jug n into jug m.
 *      Each strategy: fill the source when empty, empty the target when full, otherwise pour.
 * Time: O(m + n)   Space: O(1)
 */
public class Q40_TwoWaterJugPuzzle {

    static int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b); }

    // pour repeatedly from 'from' (capacity fromCap) into 'to' (capacity toCap)
    static int pour(int fromCap, int toCap, int d) {
        int from = fromCap, to = 0, steps = 1;        // first step: fill 'from'
        while (from != d && to != d) {
            int amount = Math.min(from, toCap - to);  // pour as much as possible
            to += amount;
            from -= amount;
            steps++;
            if (from == d || to == d) break;
            if (from == 0) { from = fromCap; steps++; }   // refill source
            if (to == toCap) { to = 0; steps++; }         // empty target
        }
        return steps;
    }

    static int minSteps(int m, int n, int d) {
        if (d > Math.max(m, n) || d % gcd(m, n) != 0) return -1;   // impossible
        return Math.min(pour(m, n, d), pour(n, m, d));
    }

    public static void main(String[] args) {
        System.out.println(minSteps(3, 5, 4)); // 6
        System.out.println(minSteps(4, 3, 2)); // 4
    }
}
