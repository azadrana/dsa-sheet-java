/*
 * Q13. Next Permutation (String version)
 * Companies: Adobe, Goldman Sachs, Uber
 *
 * Problem : Given a string, return the next lexicographically greater permutation.
 *           If not possible, return "no answer". (Also seen as HackerRank "Bigger is Greater".)
 * Example : "ab" -> "ba",   "dkhc" -> "hcdk",   "bb" -> "no answer"
 *
 * Approach: Same 3 steps as the array version:
 *   1. From right, find first i with s[i] < s[i+1].
 *   2. From right, find first j with s[j] > s[i], swap.
 *   3. Reverse everything after i.
 * Time: O(n)   Space: O(n) for char array
 */
public class Q13_NextPermutationString {

    static String nextPermutation(String s) {
        char[] chars = s.toCharArray();
        int i = chars.length - 2;
        while (i >= 0 && chars[i] >= chars[i + 1]) i--;     // step 1
        if (i < 0) return "no answer";                      // already the largest

        int j = chars.length - 1;
        while (chars[j] <= chars[i]) j--;                   // step 2
        char temp = chars[i]; chars[i] = chars[j]; chars[j] = temp;

        int left = i + 1, right = chars.length - 1;         // step 3: reverse suffix
        while (left < right) {
            temp = chars[left]; chars[left] = chars[right]; chars[right] = temp;
            left++;
            right--;
        }
        return new String(chars);
    }

    public static void main(String[] args) {
        System.out.println(nextPermutation("ab"));   // ba
        System.out.println(nextPermutation("dkhc")); // hcdk
        System.out.println(nextPermutation("bb"));   // no answer
    }
}
