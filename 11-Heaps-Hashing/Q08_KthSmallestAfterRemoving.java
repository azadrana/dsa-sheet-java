import java.util.Arrays;

/*
 * Q8. K-th Smallest Element after Removing some Integers from Natural Numbers
 * Companies: ABCO, Accolite, Amazon, Cisco, Hike, Microsoft, Snapdeal, VMWare, Google, Adobe
 *
 * Problem : From natural numbers 1, 2, 3, ... remove the numbers in 'removed'.
 *           Find the kth smallest remaining number.
 * Example : removed = [1], k = 1  ->  2;   removed = [1, 3], k = 4  ->  6
 *
 * Approach: Sort 'removed'. Start with answer = k. For every removed number <= answer,
 *           the answer shifts by one (answer++).
 * Time: O(m log m)   Space: O(1)
 */
public class Q08_KthSmallestAfterRemoving {

    static long kthSmallest(int[] removed, long k) {
        Arrays.sort(removed);
        long answer = k;
        for (int x : removed) {
            if (x <= answer) answer++;      // a removed number before the answer pushes it right
            else break;
        }
        return answer;
    }

    public static void main(String[] args) {
        System.out.println(kthSmallest(new int[]{1}, 1));    // 2
        System.out.println(kthSmallest(new int[]{1, 3}, 4)); // 6
    }
}
