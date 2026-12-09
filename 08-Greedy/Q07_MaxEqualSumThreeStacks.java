/*
 * Q7. Find Maximum Equal Sum of Every Three Stacks
 * Companies: Microsoft, Amazon, Flipkart
 *
 * Problem : Remove elements from the TOP of three stacks so that all three sums become
 *           equal and as large as possible.
 * Example : s1 = [3,2,1,1,1], s2 = [4,3,2], s3 = [1,1,4,1] (index 0 = top)  ->  5
 *
 * Approach: Compute the three sums. While they are not equal, remove the top of the
 *           stack with the largest sum (it can only get closer by shrinking).
 * Time: O(n1 + n2 + n3)   Space: O(1)
 */
public class Q07_MaxEqualSumThreeStacks {

    static int maxEqualSum(int[] s1, int[] s2, int[] s3) {
        int sum1 = 0, sum2 = 0, sum3 = 0;
        for (int x : s1) sum1 += x;
        for (int x : s2) sum2 += x;
        for (int x : s3) sum3 += x;

        int top1 = 0, top2 = 0, top3 = 0;           // index of current top
        while (true) {
            if (top1 == s1.length || top2 == s2.length || top3 == s3.length) return 0;
            if (sum1 == sum2 && sum2 == sum3) return sum1;      // all equal

            if (sum1 >= sum2 && sum1 >= sum3) sum1 -= s1[top1++];   // largest -> pop
            else if (sum2 >= sum1 && sum2 >= sum3) sum2 -= s2[top2++];
            else sum3 -= s3[top3++];
        }
    }

    public static void main(String[] args) {
        System.out.println(maxEqualSum(new int[]{3, 2, 1, 1, 1}, new int[]{4, 3, 2}, new int[]{1, 1, 4, 1})); // 5
    }
}
