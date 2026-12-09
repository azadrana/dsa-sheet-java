/*
 * Q4. Searching in an Array where Adjacent Elements Differ by at most k
 * Companies: TCS, Amazon
 *
 * Problem : |arr[i] - arr[i+1]| <= k. Find the first index of x (or -1).
 * Example : arr = [4, 5, 6, 7, 6], k = 1, x = 6  ->  2
 *
 * Approach: Jump search. If arr[i] != x, then x is at least |arr[i] - x| / k steps away,
 *           so we can safely jump that many steps (at least 1).
 * Time: O(n) worst, much faster on average   Space: O(1)
 */
public class Q04_SearchAdjacentDifferByK {

    static int search(int[] arr, int k, int x) {
        int i = 0;
        while (i < arr.length) {
            if (arr[i] == x) return i;                         // found
            i += Math.max(1, Math.abs(arr[i] - x) / k);        // safe jump
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(search(new int[]{4, 5, 6, 7, 6}, 1, 6));         // 2
        System.out.println(search(new int[]{20, 40, 50, 70, 70, 60}, 20, 60)); // 5
    }
}
