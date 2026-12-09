import java.util.Arrays;

/*
 * Q49. Maximum Length of Pair Chain (top-down memo with binary search)  (LeetCode 646)
 * Companies: Amazon, Microsoft
 *
 * Problem : Same problem as Q32 / Greedy-Q11. Here the "take or skip" recursion.
 * Example : [[1,2],[2,3],[3,4]]  ->  2   ([1,2] -> [3,4])
 *
 * Approach: Sort by start. best(i) = max chain using pairs i..n-1:
 *             skip pair i : best(i + 1)
 *             take pair i : 1 + best(next), next = first pair with start > pairs[i].end
 *           'next' is found by binary search; memoize best(i).
 * Time: O(n log n)   Space: O(n)
 */
public class Q49_MaxLengthPairChainMemo {

    static int[][] pairs;
    static int[] memo;

    static int best(int i) {
        if (i == pairs.length) return 0;
        if (memo[i] != -1) return memo[i];
        int low = i + 1, high = pairs.length;            // first index with start > end of i
        while (low < high) {
            int mid = (low + high) / 2;
            if (pairs[mid][0] > pairs[i][1]) high = mid; else low = mid + 1;
        }
        return memo[i] = Math.max(best(i + 1), 1 + best(low));   // skip vs take
    }

    static int findLongestChain(int[][] input) {
        pairs = input;
        Arrays.sort(pairs, (a, b) -> a[0] - b[0]);
        memo = new int[pairs.length];
        Arrays.fill(memo, -1);
        return best(0);
    }

    public static void main(String[] args) {
        System.out.println(findLongestChain(new int[][]{{1, 2}, {2, 3}, {3, 4}}));            // 2
        System.out.println(findLongestChain(new int[][]{{1, 2}, {7, 8}, {4, 5}}));            // 3
    }
}
