import java.util.ArrayList;
import java.util.List;

/*
 * Q25. Print all Possible Combinations of r Elements in a Given Array of Size n
 * Companies: Amazon
 *
 * Problem : Print every combination (order does not matter) of r elements.
 * Example : [1, 2, 3, 4], r = 2  ->  [1,2] [1,3] [1,4] [2,3] [2,4] [3,4]
 *
 * Approach: Backtracking. For each position choose an element from 'start' onwards,
 *           so we never pick the same combination twice.
 * Time: O(nCr * r)   Space: O(r)
 */
public class Q25_CombinationsOfRElements {

    static void combine(int[] arr, int r, int start, List<Integer> current) {
        if (current.size() == r) {                   // combination complete
            System.out.print(current + " ");
            return;
        }
        for (int i = start; i < arr.length; i++) {
            current.add(arr[i]);                     // choose arr[i]
            combine(arr, r, i + 1, current);         // choose the rest after i
            current.remove(current.size() - 1);      // undo choice (backtrack)
        }
    }

    public static void main(String[] args) {
        combine(new int[]{1, 2, 3, 4}, 2, 0, new ArrayList<>());
        System.out.println(); // [1, 2] [1, 3] [1, 4] [2, 3] [2, 4] [3, 4]
    }
}
