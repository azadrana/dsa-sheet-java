import java.util.Arrays;

/*
 * Q15. Make all Array Elements Equal (with minimum cost)
 * Companies: Amazon
 *
 * Problem : In one step you can increase or decrease any element by 1.
 *           Find the minimum number of steps to make all elements equal.
 * Example : [1, 100, 101]  ->  100   (make all = 100: 99 + 0 + 1)
 *
 * Approach: The best target is the MEDIAN (it minimises the sum of absolute differences).
 *           Sort, pick the middle element, add |x - median| for every x.
 * Time: O(n log n)   Space: O(1)
 */
public class Q15_MakeAllElementsEqual {

    static long minSteps(int[] arr) {
        Arrays.sort(arr);
        int median = arr[arr.length / 2];       // middle value
        long steps = 0;
        for (int num : arr) steps += Math.abs(num - median);  // cost to move num to median
        return steps;
    }

    public static void main(String[] args) {
        System.out.println(minSteps(new int[]{1, 100, 101}));   // 100
        System.out.println(minSteps(new int[]{4, 6}));          // 2
    }
}
