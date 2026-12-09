/*
 * Searching with Java's built-in methods (use these in real code / when allowed).
 *
 *  Arrays.binarySearch(arr, key)       -> sorted array
 *  Collections.binarySearch(list, key) -> sorted List
 *  list.indexOf(x), list.contains(x)   -> linear search, O(n)
 *  set.contains(x) (HashSet)           -> O(1) average
 *  TreeSet floor/ceiling/higher/lower  -> O(log n) "nearest value" queries
 *
 * IMPORTANT: if the key is NOT found, binarySearch returns  -(insertionPoint) - 1,
 *            a negative number. insertionPoint = -(result) - 1.
 */
import java.util.*;

public class JavaBuiltInSearch {
    public static void main(String[] args) {
        int[] numbers = {3, 8, 15, 21, 40};

        System.out.println(Arrays.binarySearch(numbers, 21));   // 3
        int result = Arrays.binarySearch(numbers, 10);
        System.out.println(result);                             // -3  (10 would go at index 2)
        System.out.println(-result - 1);                        // 2

        List<Integer> list = new ArrayList<>(List.of(3, 8, 15, 21, 40));
        System.out.println(Collections.binarySearch(list, 40)); // 4
        System.out.println(list.indexOf(15));                   // 2   (linear)

        TreeSet<Integer> tree = new TreeSet<>(list);
        System.out.println(tree.floor(20));     // 15  (largest <= 20)
        System.out.println(tree.ceiling(20));   // 21  (smallest >= 20)
        System.out.println(tree.higher(21));    // 40  (strictly greater)
        System.out.println(tree.lower(3));      // null (nothing smaller)
    }
}
