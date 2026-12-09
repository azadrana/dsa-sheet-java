import java.util.ArrayList;
import java.util.List;

/*
 * Q10. Power Set (all subsets)
 * Companies: Google, Adobe, Paytm
 *
 * Problem : Print all subsets of a set.
 * Example : "abc"  ->  "", a, b, ab, c, ac, bc, abc   (2^3 = 8 subsets)
 *
 * Approach: Numbers 0 .. 2^n - 1 represent subsets: bit j set => include element j.
 * Time: O(n * 2^n)   Space: O(n * 2^n) for the output
 */
public class Q10_PowerSet {

    static List<String> powerSet(String s) {
        int n = s.length();
        List<String> subsets = new ArrayList<>();
        for (int mask = 0; mask < (1 << n); mask++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < n; j++) {
                if ((mask & (1 << j)) != 0) sb.append(s.charAt(j));   // bit j -> take char j
            }
            subsets.add(sb.toString());
        }
        return subsets;
    }

    public static void main(String[] args) {
        System.out.println(powerSet("abc")); // [, a, b, ab, c, ac, bc, abc]
    }
}
