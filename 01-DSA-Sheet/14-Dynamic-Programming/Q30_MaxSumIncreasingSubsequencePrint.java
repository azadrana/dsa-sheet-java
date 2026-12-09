import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * Q30. Maximum Sum Increasing Subsequence (also print the subsequence)
 * Companies: Amazon, Morgan Stanley, Microsoft
 *
 * Problem : Same as Q28, but also return the actual subsequence (common follow-up).
 * Example : [1, 101, 2, 3, 100, 4, 5]  ->  sum 106, sequence [1, 2, 3, 100]
 *
 * Approach: Same DP, plus parent[i] = index of the previous element in the best subsequence
 *           ending at i. Walk the parent links back from the best index.
 * Time: O(n^2)   Space: O(n)
 */
public class Q30_MaxSumIncreasingSubsequencePrint {

    static List<Integer> maxSumISWithPath(int[] arr) {
        int n = arr.length;
        int[] dp = new int[n], parent = new int[n];
        int bestIndex = 0;
        for (int i = 0; i < n; i++) {
            dp[i] = arr[i];
            parent[i] = -1;                                   // no previous element yet
            for (int j = 0; j < i; j++) {
                if (arr[j] < arr[i] && dp[j] + arr[i] > dp[i]) {
                    dp[i] = dp[j] + arr[i];
                    parent[i] = j;                            // remember where we came from
                }
            }
            if (dp[i] > dp[bestIndex]) bestIndex = i;
        }
        List<Integer> sequence = new ArrayList<>();
        for (int i = bestIndex; i != -1; i = parent[i]) sequence.add(arr[i]);
        Collections.reverse(sequence);
        System.out.println("sum = " + dp[bestIndex]);
        return sequence;
    }

    public static void main(String[] args) {
        System.out.println(maxSumISWithPath(new int[]{1, 101, 2, 3, 100, 4, 5})); // sum = 106, [1, 2, 3, 100]
    }
}
