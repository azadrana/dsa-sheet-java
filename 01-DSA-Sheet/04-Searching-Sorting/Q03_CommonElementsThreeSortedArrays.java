import java.util.ArrayList;
import java.util.List;

/*
 * Q3. Find Common Elements in Three Sorted Arrays
 * Companies: MAQ Software, Microsoft, VMWare
 *
 * Problem : Print elements present in all three sorted arrays (no duplicates in output).
 * Example : A=[1,5,10,20,40,80], B=[6,7,20,80,100], C=[3,4,15,20,30,70,80,120]  ->  [20, 80]
 *
 * Approach: Three pointers. If all equal -> common. Otherwise move the pointer
 *           pointing at the smallest value.
 * Time: O(n1 + n2 + n3)   Space: O(1) extra
 */
public class Q03_CommonElementsThreeSortedArrays {

    static List<Integer> commonElements(int[] a, int[] b, int[] c) {
        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0, k = 0;

        while (i < a.length && j < b.length && k < c.length) {
            if (a[i] == b[j] && b[j] == c[k]) {
                if (result.isEmpty() || result.get(result.size() - 1) != a[i]) {
                    result.add(a[i]);                // add only once
                }
                i++; j++; k++;
            } else if (a[i] < b[j]) {
                i++;                                 // a is smallest
            } else if (b[j] < c[k]) {
                j++;                                 // b is smallest
            } else {
                k++;                                 // c is smallest
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] a = {1, 5, 10, 20, 40, 80};
        int[] b = {6, 7, 20, 80, 100};
        int[] c = {3, 4, 15, 20, 30, 70, 80, 120};
        System.out.println(commonElements(a, b, c)); // [20, 80]
    }
}
