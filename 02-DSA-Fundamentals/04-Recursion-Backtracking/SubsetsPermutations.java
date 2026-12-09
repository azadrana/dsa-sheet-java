/*
 * Subsets, Permutations, Combinations (the 3 basic "generate all" problems)
 *
 * The "pick / don't pick" idea: for every element, branch into two choices.
 *
 *                     []                       subsets of [1,2,3]
 *            pick 1 /    \ skip 1
 *               [1]        []
 *              /   \      /   \
 *          [1,2]  [1]   [2]    []
 *          /  \   / \   / \   /  \
 *    [1,2,3][1,2][1,3][1][2,3][2][3][]   -> 2^n leaves = 2^n subsets
 *
 * Subsets:      O(2^n * n)
 * Permutations: O(n! * n)
 * Combinations (choose k): O(C(n,k) * k)
 */
import java.util.*;

public class SubsetsPermutations {

    // ---- 1. All subsets (pick / skip) ----
    static void subsets(int[] numbers, int index, List<Integer> current, List<List<Integer>> result) {
        if (index == numbers.length) {               // decided for every element
            result.add(new ArrayList<>(current));    // store a COPY
            return;
        }
        current.add(numbers[index]);                 // choice 1: pick
        subsets(numbers, index + 1, current, result);
        current.remove(current.size() - 1);          // undo (backtrack)
        subsets(numbers, index + 1, current, result); // choice 2: skip
    }

    // ---- 2. All permutations (choose an unused element for each position) ----
    static void permutations(int[] numbers, boolean[] used, List<Integer> current,
                             List<List<Integer>> result) {
        if (current.size() == numbers.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < numbers.length; i++) {
            if (used[i]) continue;                   // already placed
            used[i] = true;                          // choose
            current.add(numbers[i]);
            permutations(numbers, used, current, result);   // explore
            current.remove(current.size() - 1);      // un-choose
            used[i] = false;
        }
    }

    // ---- 3. Combinations: choose k numbers from 1..n ----
    static void combinations(int n, int k, int start, List<Integer> current,
                             List<List<Integer>> result) {
        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int number = start; number <= n; number++) {
            current.add(number);
            combinations(n, k, number + 1, current, result);  // next numbers only bigger -> no repeats
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> result = new ArrayList<>();
        subsets(new int[]{1, 2, 3}, 0, new ArrayList<>(), result);
        System.out.println(result);   // [[1, 2, 3], [1, 2], [1, 3], [1], [2, 3], [2], [3], []]

        result = new ArrayList<>();
        permutations(new int[]{1, 2, 3}, new boolean[3], new ArrayList<>(), result);
        System.out.println(result);   // [[1, 2, 3], [1, 3, 2], [2, 1, 3], [2, 3, 1], [3, 1, 2], [3, 2, 1]]

        result = new ArrayList<>();
        combinations(4, 2, 1, new ArrayList<>(), result);
        System.out.println(result);   // [[1, 2], [1, 3], [1, 4], [2, 3], [2, 4], [3, 4]]
    }
}
