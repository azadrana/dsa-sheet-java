import java.util.Arrays;

/*
 * Q8. Job Sequencing Problem
 * Companies: Microsoft, Accolite
 *
 * Problem : Each job has a deadline and profit, takes 1 unit time. Only one job at a time.
 *           Maximize profit. Return {number of jobs done, total profit}.
 * Example : jobs (id, deadline, profit) = (1,4,20) (2,1,10) (3,1,40) (4,1,30)  ->  2 jobs, 60
 *
 * Approach: Greedy. Sort jobs by profit (high to low). For each job, put it in the LATEST
 *           free time slot on or before its deadline (keeps earlier slots for others).
 * Time: O(n * maxDeadline)   Space: O(maxDeadline)
 */
public class Q08_JobSequencing {

    static int[] jobScheduling(int[][] jobs) {       // job = {id, deadline, profit}
        Arrays.sort(jobs, (a, b) -> b[2] - a[2]);    // most profitable first
        int maxDeadline = 0;
        for (int[] job : jobs) maxDeadline = Math.max(maxDeadline, job[1]);

        boolean[] slotUsed = new boolean[maxDeadline + 1];
        int count = 0, profit = 0;
        for (int[] job : jobs) {
            for (int slot = job[1]; slot >= 1; slot--) {   // latest free slot
                if (!slotUsed[slot]) {
                    slotUsed[slot] = true;
                    count++;
                    profit += job[2];
                    break;
                }
            }
        }
        return new int[]{count, profit};
    }

    public static void main(String[] args) {
        int[][] jobs = {{1, 4, 20}, {2, 1, 10}, {3, 1, 40}, {4, 1, 30}};
        System.out.println(Arrays.toString(jobScheduling(jobs))); // [2, 60]
    }
}
