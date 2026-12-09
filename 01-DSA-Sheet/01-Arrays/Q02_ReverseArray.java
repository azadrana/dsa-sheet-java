import java.util.Arrays;

/*
 * Q2. Reverse the Array
 * Companies: Infosys, Moonfrog Labs
 *
 * Problem : Reverse the given array in place.
 * Example : [1, 2, 3, 4, 5]  ->  [5, 4, 3, 2, 1]
 *
 * Approach: Two pointers. One at start, one at end. Swap them and move both
 *           towards the middle until they meet.
 * Time: O(n)   Space: O(1)
 */
public class Q02_ReverseArray {

    static void reverse(int[] arr) {
        int left = 0;                     // pointer at the beginning
        int right = arr.length - 1;       // pointer at the end

        while (left < right) {
            int temp = arr[left];         // swap arr[left] and arr[right]
            arr[left] = arr[right];
            arr[right] = temp;
            left++;                       // move left pointer forward
            right--;                      // move right pointer backward
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        reverse(arr);
        System.out.println(Arrays.toString(arr)); // [5, 4, 3, 2, 1]
    }
}
