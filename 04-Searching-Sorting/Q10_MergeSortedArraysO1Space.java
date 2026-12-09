import java.util.Arrays;

/*
 * Q10. Merge Two Sorted Arrays using O(1) Extra Space
 * Companies: Amdocs, Goldman Sachs, Juniper, Linkedin, Microsoft, Quikr, Snapdeal, Zoho, Adobe
 *
 * Problem : Merge so that a[] holds the smallest n elements and b[] holds the rest,
 *           both sorted, without using extra arrays.
 * Example : a = [1, 3, 5, 7], b = [0, 2, 6, 8, 9]  ->  a = [0, 1, 2, 3], b = [5, 6, 7, 8, 9]
 *
 * Approach: Compare the largest of a (from its end) with the smallest of b (from its start).
 *           If a's is bigger, swap them. Stop when no more swaps are needed.
 *           Then sort both arrays.
 * Time: O((n + m) log(n + m))   Space: O(1)
 */
public class Q10_MergeSortedArraysO1Space {

    static void merge(int[] a, int[] b) {
        int i = a.length - 1, j = 0;

        while (i >= 0 && j < b.length && a[i] > b[j]) {
            int temp = a[i];      // a's big element goes to b,
            a[i] = b[j];          // b's small element comes to a
            b[j] = temp;
            i--;
            j++;
        }
        Arrays.sort(a);           // fix the order inside each array
        Arrays.sort(b);
    }

    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7};
        int[] b = {0, 2, 6, 8, 9};
        merge(a, b);
        System.out.println(Arrays.toString(a) + " " + Arrays.toString(b)); // [0, 1, 2, 3] [5, 6, 7, 8, 9]
    }
}
