/*
 * Backtracking Template + Example (Combination Sum, LeetCode 39)
 *
 * Backtracking = try a choice, go deeper, and if it fails (or after recording an answer)
 * UNDO the choice and try the next one. It is DFS over the tree of choices.
 *
 *   void backtrack(state) {
 *       if (state is a complete answer) { save a copy; return; }
 *       for (each choice) {
 *           if (choice is not valid) continue;   // pruning: skip bad branches early
 *           make the choice;
 *           backtrack(next state);
 *           undo the choice;                     // <- the "back" in backtracking
 *       }
 *   }
 *
 * Problem: candidates (distinct, positive) and a target. Return all unique combinations
 *          that sum to target. A number can be used unlimited times.
 * Example: [2,3,6,7], target 7 -> [[2,2,3], [7]]
 */
import java.util.*;

public class BacktrackingTemplate {

    static List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);                       // sorting enables pruning
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    static void backtrack(int[] candidates, int remaining, int start,
                          List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {                          // complete answer
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > remaining) break;      // prune: sorted, so the rest are bigger too
            current.add(candidates[i]);                // choose
            backtrack(candidates, remaining - candidates[i], i, current, result); // i (not i+1): reuse allowed
            current.remove(current.size() - 1);        // undo
        }
    }

    public static void main(String[] args) {
        System.out.println(combinationSum(new int[]{2, 3, 6, 7}, 7));   // [[2, 2, 3], [7]]
        System.out.println(combinationSum(new int[]{2, 3, 5}, 8));      // [[2, 2, 2, 2], [2, 3, 3], [3, 5]]
    }
}
