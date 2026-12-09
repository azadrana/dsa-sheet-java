/*
 * Intervals + Greedy patterns
 *
 * Intervals: almost always SORT first (by start for merging, by end for scheduling).
 *   merge overlapping      : sort by start; if next.start <= last.end -> extend
 *   max non-overlapping    : sort by END; pick an interval if it starts after the last picked end
 *   min meeting rooms      : sort starts and ends separately (or a min-heap of end times)
 *
 * Greedy: make the locally best choice at each step and never look back. Works only when you
 * can argue that the local choice is never worse (proof by exchange argument).
 */
import java.util.*;

public class IntervalsAndGreedy {

    static int[][] mergeIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));   // by start
        List<int[]> merged = new ArrayList<>();
        for (int[] current : intervals) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < current[0]) {
                merged.add(current);                                     // no overlap
            } else {
                int[] last = merged.get(merged.size() - 1);
                last[1] = Math.max(last[1], current[1]);                 // overlap -> extend
            }
        }
        return merged.toArray(new int[0][]);
    }

    // Activity selection: max number of non-overlapping meetings
    static int maxMeetings(int[][] meetings) {
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[1], b[1]));    // earliest END first
        int count = 0, lastEnd = Integer.MIN_VALUE;
        for (int[] meeting : meetings) {
            if (meeting[0] >= lastEnd) {          // starts after the last chosen one ends
                count++;
                lastEnd = meeting[1];
            }
        }
        return count;
    }

    // Minimum meeting rooms: a min-heap holds end times of rooms in use
    static int minMeetingRooms(int[][] meetings) {
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<Integer> endTimes = new PriorityQueue<>();
        for (int[] meeting : meetings) {
            if (!endTimes.isEmpty() && endTimes.peek() <= meeting[0]) {
                endTimes.poll();                  // a room is free -> reuse it
            }
            endTimes.offer(meeting[1]);
        }
        return endTimes.size();
    }

    // Jump game: can we reach the last index? Track the farthest reachable index.
    static boolean canJump(int[] jumps) {
        int farthest = 0;
        for (int i = 0; i < jumps.length; i++) {
            if (i > farthest) return false;       // stuck before reaching i
            farthest = Math.max(farthest, i + jumps[i]);
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(mergeIntervals(new int[][]{{1, 3}, {8, 10}, {2, 6}, {15, 18}})));
        // [[1, 6], [8, 10], [15, 18]]
        System.out.println(maxMeetings(new int[][]{{1, 2}, {3, 4}, {0, 6}, {5, 7}, {8, 9}, {5, 9}})); // 4
        System.out.println(minMeetingRooms(new int[][]{{0, 30}, {5, 10}, {15, 20}}));               // 2
        System.out.println(canJump(new int[]{2, 3, 1, 1, 4}) + " " + canJump(new int[]{3, 2, 1, 0, 4})); // true false
    }
}
