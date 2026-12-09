/*
 * Q17. Find Minimum Time to Finish all Jobs with Given Constraints
 *
 * Problem : k assignees, each takes T time per unit of work. job[i] = units of job i.
 *           An assignee only takes CONTIGUOUS jobs, and a job can't be split.
 *           Find minimum time to finish all jobs.
 * Example : k = 2, T = 5, jobs = [4, 5, 10]  ->  50   (assignee 1: 4+5, assignee 2: 10)
 *
 * Approach: Binary search on the answer (max units per assignee) — same as
 *           "Allocate Minimum Pages". Answer = best units * T.
 * Time: O(n log(sum))   Space: O(1)
 */
public class Q17_MinTimeToFinishJobs {

    static long findMinTime(int k, int T, int[] jobs) {
        int low = 0, high = 0;
        for (int job : jobs) {
            low = Math.max(low, job);     // someone must do the biggest job
            high += job;                  // one person does everything
        }
        while (low < high) {
            int mid = (low + high) / 2;
            if (assigneesNeeded(jobs, mid) <= k) high = mid;   // possible -> try smaller
            else low = mid + 1;
        }
        return (long) low * T;
    }

    static int assigneesNeeded(int[] jobs, int limit) {
        int count = 1, current = 0;
        for (int job : jobs) {
            if (current + job > limit) { count++; current = job; }  // next assignee
            else current += job;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(findMinTime(2, 5, new int[]{4, 5, 10}));      // 50
        System.out.println(findMinTime(4, 5, new int[]{10, 7, 8, 12, 6, 8})); // 75
    }
}
