import java.util.Arrays;

/*
 * Q11. Maximum Length Chain of Pairs  (LeetCode 646)
 * Companies: Amazon, Microsoft
 *
 * Problem : Pair (c, d) can follow (a, b) if b < c. Find the longest chain.
 * Example : [(5,24), (39,60), (15,28), (27,40), (50,90)]  ->  3
 *
 * Approach: Same as Activity Selection: sort by the second value, greedily take a pair
 *           whenever its first value is greater than the last chosen second value.
 * Time: O(n log n)   Space: O(1)
 */
public class Q11_MaxLengthChainOfPairs {

    static int maxChainLength(int[][] pairs) {
        Arrays.sort(pairs, (a, b) -> a[1] - b[1]);       // smallest end first
        int count = 0, lastEnd = Integer.MIN_VALUE;
        for (int[] pair : pairs) {
            if (pair[0] > lastEnd) {                     // can be added to the chain
                count++;
                lastEnd = pair[1];
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[][] pairs = {{5, 24}, {39, 60}, {15, 28}, {27, 40}, {50, 90}};
        System.out.println(maxChainLength(pairs)); // 3
    }
}
