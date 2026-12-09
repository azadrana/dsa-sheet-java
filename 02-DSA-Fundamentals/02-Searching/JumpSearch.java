/*
 * Jump Search (sorted array)
 * Idea : Jump ahead in blocks of size sqrt(n) until the block's last element >= target,
 *        then do a linear search inside that block.
 * Why  : Fewer backward moves than binary search, useful when going back is costly.
 * Time : O(sqrt n)   Space: O(1)
 */
public class JumpSearch {

    static int jumpSearch(int[] numbers, int target) {
        int n = numbers.length;
        int step = (int) Math.sqrt(n);    // block size
        int previous = 0;                 // start of the current block

        // 1. Jump block by block while the block's last value is smaller than target
        while (previous < n && numbers[Math.min(previous + step, n) - 1] < target) {
            previous += step;
        }

        // 2. Linear search inside the block [previous, previous + step)
        for (int i = previous; i < Math.min(previous + step, n); i++) {
            if (numbers[i] == target) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144};
        System.out.println(jumpSearch(numbers, 55));   // 10
        System.out.println(jumpSearch(numbers, 0));    // 0
        System.out.println(jumpSearch(numbers, 4));    // -1
    }
}
