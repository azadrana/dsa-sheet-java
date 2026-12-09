/*
 * Q9. Maximum Sum Subsequence with no Adjacent Elements (Stickler Thief)
 * Companies: Amazon, FactSet, OYO Rooms, Paytm, Walmart, Yahoo, Adobe, Flipkart
 *
 * Problem : Pick elements with maximum sum such that no two picked are adjacent.
 * Example : [5, 5, 10, 100, 10, 5]  ->  110   (5 + 100 + 5)
 *
 * Approach: DP with two variables.
 *   include = best sum if we take the current element = exclude(prev) + arr[i]
 *   exclude = best sum if we skip it                  = max(include, exclude)(prev)
 * Time: O(n)   Space: O(1)
 */
public class Q09_MaxSumNoAdjacent {

    static int findMaxSum(int[] arr) {
        int include = 0, exclude = 0;

        for (int num : arr) {
            int newInclude = exclude + num;           // take num -> previous must be skipped
            exclude = Math.max(include, exclude);     // skip num -> take best so far
            include = newInclude;
        }
        return Math.max(include, exclude);
    }

    public static void main(String[] args) {
        System.out.println(findMaxSum(new int[]{5, 5, 10, 100, 10, 5})); // 110
    }
}
