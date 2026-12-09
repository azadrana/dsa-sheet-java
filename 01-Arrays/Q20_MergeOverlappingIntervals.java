import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Q20. Merge Overlapping Intervals  (LeetCode 56)
 * Companies: Google
 *
 * Problem : Merge all overlapping intervals.
 * Example : [[1,3],[2,6],[8,10],[15,18]]  ->  [[1,6],[8,10],[15,18]]
 *
 * Approach: Sort by start time. If the current interval starts before the last merged
 *           interval ends, they overlap -> extend the end. Otherwise add a new interval.
 * Time: O(n log n)   Space: O(n)
 */
public class Q20_MergeOverlappingIntervals {

    static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);   // sort by start
        List<int[]> merged = new ArrayList<>();

        for (int[] current : intervals) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < current[0]) {
                merged.add(current);                       // no overlap -> new interval
            } else {
                int[] last = merged.get(merged.size() - 1);
                last[1] = Math.max(last[1], current[1]);   // overlap -> extend end
            }
        }
        return merged.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        System.out.println(Arrays.deepToString(merge(intervals))); // [[1, 6], [8, 10], [15, 18]]
    }
}
