/*
 * Q9. Repeat and Missing Number Array
 * Companies: Amazon
 *
 * Problem : Array has numbers 1..n. One number appears twice (A) and one is missing (B).
 *           Find A and B.
 * Example : [3, 1, 2, 5, 3]  ->  Repeating = 3, Missing = 4
 *
 * Approach: Mark visited numbers by making the value at index (num-1) negative.
 *           If it is already negative, num is the repeating number.
 *           At the end, the index which is still positive gives the missing number.
 * Time: O(n)   Space: O(1)  (modifies input)
 */
public class Q09_RepeatAndMissingNumber {

    static int[] findRepeatAndMissing(int[] arr) {
        int repeating = -1, missing = -1;

        for (int i = 0; i < arr.length; i++) {
            int index = Math.abs(arr[i]) - 1;        // position this number points to
            if (arr[index] < 0) repeating = Math.abs(arr[i]); // already marked -> repeated
            else arr[index] = -arr[index];           // mark as visited
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) missing = i + 1;         // never marked -> number i+1 missing
        }
        return new int[]{repeating, missing};
    }

    public static void main(String[] args) {
        int[] result = findRepeatAndMissing(new int[]{3, 1, 2, 5, 3});
        System.out.println("Repeating = " + result[0] + ", Missing = " + result[1]); // 3, 4
    }
}
