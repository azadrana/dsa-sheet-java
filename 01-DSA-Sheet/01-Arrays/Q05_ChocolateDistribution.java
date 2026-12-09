import java.util.Arrays;

/*
 * Q5. Chocolate Distribution Problem
 * Companies: Amazon
 *
 * Problem : Each packet has some chocolates. Give one packet to each of m students
 *           so that (max chocolates - min chocolates) among given packets is minimum.
 * Example : packets = [7, 3, 2, 4, 9, 12, 56], m = 3  ->  2   (packets 2, 3, 4)
 *
 * Approach: Sort the packets. The best m packets are always next to each other
 *           after sorting. Slide a window of size m and take the smallest difference.
 * Time: O(n log n)   Space: O(1)
 */
public class Q05_ChocolateDistribution {

    static int findMinDiff(int[] packets, int m) {
        if (m == 0 || packets.length == 0) return 0;  // nothing to distribute
        Arrays.sort(packets);                         // sort so close values are together

        int minDiff = Integer.MAX_VALUE;
        for (int i = 0; i + m - 1 < packets.length; i++) {
            int diff = packets[i + m - 1] - packets[i]; // last - first in this window
            minDiff = Math.min(minDiff, diff);          // keep the smallest difference
        }
        return minDiff;
    }

    public static void main(String[] args) {
        int[] packets = {7, 3, 2, 4, 9, 12, 56};
        System.out.println(findMinDiff(packets, 3)); // 2
    }
}
