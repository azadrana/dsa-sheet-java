import java.util.Arrays;

/*
 * Q1. Activity Selection Problem
 * Companies: Facebook, Morgan Stanley, Flipkart
 *
 * Problem : Given start and end times, select the maximum number of activities that
 *           don't overlap (one person, one activity at a time).
 * Example : start = [1, 3, 0, 5, 8, 5], end = [2, 4, 6, 7, 9, 9]  ->  4
 *
 * Approach: Greedy — always pick the activity that FINISHES first (leaves the most time).
 *           Sort by end time; pick an activity if it starts after the last picked one ends.
 * Time: O(n log n)   Space: O(n)
 */
public class Q01_ActivitySelection {

    static int maxActivities(int[] start, int[] end) {
        int n = start.length;
        int[][] activities = new int[n][2];
        for (int i = 0; i < n; i++) activities[i] = new int[]{start[i], end[i]};
        Arrays.sort(activities, (a, b) -> a[1] - b[1]);     // earliest finish first

        int count = 1, lastEnd = activities[0][1];          // pick the first one
        for (int i = 1; i < n; i++) {
            if (activities[i][0] > lastEnd) {               // starts after last one ended
                count++;
                lastEnd = activities[i][1];
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(maxActivities(new int[]{1, 3, 0, 5, 8, 5}, new int[]{2, 4, 6, 7, 9, 9})); // 4
    }
}
