import java.util.Arrays;

/*
 * Q18. Job Sequencing using Disjoint Set Union
 * Companies: Samsung
 *
 * Problem : Same as Job Sequencing (Q08), but faster.
 * Example : (id, deadline, profit) = (1,4,20) (2,1,10) (3,1,40) (4,1,30)  ->  2 jobs, 60
 *
 * Approach: DSU where parent[t] = latest free slot <= t.
 *   For a job with deadline d, slot = find(d). If slot > 0, use it and
 *   union it with slot - 1 (next time we'll get the slot before it).
 *   This replaces the O(maxDeadline) inner loop by ~O(1).
 * Time: O(n log n)   Space: O(maxDeadline)
 */
public class Q18_JobSequencingDSU {

    static int[] parent;

    static int find(int slot) {
        if (parent[slot] != slot) parent[slot] = find(parent[slot]);   // path compression
        return parent[slot];
    }

    static int[] jobScheduling(int[][] jobs) {
        Arrays.sort(jobs, (a, b) -> b[2] - a[2]);         // highest profit first
        int maxDeadline = 0;
        for (int[] job : jobs) maxDeadline = Math.max(maxDeadline, job[1]);

        parent = new int[maxDeadline + 1];
        for (int i = 0; i <= maxDeadline; i++) parent[i] = i;   // every slot is free

        int count = 0, profit = 0;
        for (int[] job : jobs) {
            int slot = find(job[1]);                      // latest free slot
            if (slot > 0) {
                parent[slot] = slot - 1;                  // occupy it, link to previous
                count++;
                profit += job[2];
            }
        }
        return new int[]{count, profit};
    }

    public static void main(String[] args) {
        int[][] jobs = {{1, 4, 20}, {2, 1, 10}, {3, 1, 40}, {4, 1, 30}};
        System.out.println(Arrays.toString(jobScheduling(jobs))); // [2, 60]
    }
}
