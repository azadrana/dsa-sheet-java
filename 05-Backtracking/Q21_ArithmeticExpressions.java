/*
 * Q21. Arithmetic Expressions (HackerRank)
 * Companies: Flipkart
 *
 * Problem : Put '+', '-' or '*' between the given numbers (left to right, no precedence)
 *           so that the final result is divisible by 101. Print any one expression.
 * Example : [22, 79, 21]  ->  22+79*21   ((22+79) = 101, 101*21 = 2121 = 21 * 101)
 *
 * Approach: Backtracking with memoization on (index, value mod 101).
 *   Only the remainder mod 101 matters, so there are just n * 101 states.
 *   A state that already failed is never explored again.
 * Time: O(n * 101 * 3)   Space: O(n * 101)
 */
public class Q21_ArithmeticExpressions {

    static int[] nums;
    static char[] ops;
    static boolean[][] failed;

    static boolean solve(int index, int value) {
        if (index == nums.length) return value == 0;        // divisible by 101?
        if (failed[index][value]) return false;             // already known dead end

        char[] choices = {'+', '-', '*'};
        for (char op : choices) {
            int next;
            if (op == '+') next = (value + nums[index]) % 101;
            else if (op == '-') next = ((value - nums[index]) % 101 + 101) % 101;
            else next = (value * nums[index]) % 101;

            ops[index] = op;                                // operator before nums[index]
            if (solve(index + 1, next)) return true;
        }
        failed[index][value] = true;                        // remember failure
        return false;
    }

    public static void main(String[] args) {
        nums = new int[]{22, 79, 21};
        ops = new char[nums.length];
        failed = new boolean[nums.length][101];

        if (solve(1, nums[0] % 101)) {
            StringBuilder sb = new StringBuilder().append(nums[0]);
            for (int i = 1; i < nums.length; i++) sb.append(ops[i]).append(nums[i]);
            System.out.println(sb); // 22+79*21
        }
    }
}
