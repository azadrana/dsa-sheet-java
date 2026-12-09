import java.util.Arrays;

/*
 * Q43. Weighted Job Scheduling  (LeetCode 1235)
 * Companies: Intuit
 *
 * Problem : Jobs have start, end and profit. Choose non-overlapping jobs with max profit.
 * Example : (1,2,50) (3,5,20) (6,19,100) (2,100,200)  ->  250   (jobs 1 and 4)
 *
 * Approach: Sort by end time. dp[i] = best profit using the first i jobs.
 *           dp[i] = max(dp[i-1] (skip job i), profit[i] + dp[last job ending <= start[i]]).
 *           Find that last job with binary search.
 * Time: O(n log n)   Space: O(n)
 */
public class Q43_WeightedJobScheduling {

    static int maxProfit(int[][] jobs) {                   // job = {start, end, profit}
        Arrays.sort(jobs, (a, b) -> a[1] - b[1]);
        int n = jobs.length;
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int start = jobs[i - 1][0], profit = jobs[i - 1][2];
            int low = 0, high = i - 1;                     // jobs[0..i-2] (dp index 1..i-1)
            while (low < high) {                           // count jobs ending <= start
                int mid = (low + high + 1) / 2;
                if (jobs[mid - 1][1] <= start) low = mid; else high = mid - 1;
            }
            dp[i] = Math.max(dp[i - 1], profit + dp[low]); // skip or take job
        }
        return dp[n];
    }

    public static void main(String[] args) {
        int[][] jobs = {{1, 2, 50}, {3, 5, 20}, {6, 19, 100}, {2, 100, 200}};
        System.out.println(maxProfit(jobs)); // 250
    }
}
