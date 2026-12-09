/*
 * Q26. Assembly Line Scheduling
 * Companies: Goldman Sachs
 *
 * Problem : Two assembly lines with n stations each. a[line][i] = time at station i,
 *           t[line][i] = time to switch from 'line' to the other line after station i-1 -> i,
 *           e[line] = entry time, x[line] = exit time. Find the minimum total time.
 * Example : (values in main())  ->  35
 *
 * Approach: best1 / best2 = minimum time to finish station i on line 1 / line 2.
 *   best1(i) = min(best1(i-1), best2(i-1) + t[1][i]) + a[0][i]
 *   best2(i) = min(best2(i-1), best1(i-1) + t[0][i]) + a[1][i]
 * Time: O(n)   Space: O(1)
 */
public class Q26_AssemblyLineScheduling {

    static int carAssembly(int[][] a, int[][] t, int[] e, int[] x) {
        int n = a[0].length;
        int best1 = e[0] + a[0][0];            // finish station 0 on line 1
        int best2 = e[1] + a[1][0];            // finish station 0 on line 2
        for (int i = 1; i < n; i++) {
            int new1 = Math.min(best1, best2 + t[1][i]) + a[0][i];   // stay or switch from line 2
            int new2 = Math.min(best2, best1 + t[0][i]) + a[1][i];   // stay or switch from line 1
            best1 = new1;
            best2 = new2;
        }
        return Math.min(best1 + x[0], best2 + x[1]);
    }

    public static void main(String[] args) {
        int[][] a = {{4, 5, 3, 2}, {2, 10, 1, 4}};
        int[][] t = {{0, 7, 4, 5}, {0, 9, 2, 8}};
        int[] e = {10, 12}, x = {18, 7};
        System.out.println(carAssembly(a, t, e, x)); // 35
    }
}
