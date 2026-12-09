import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/*
 * Q19. Solving Cryptarithmetic Puzzles
 * Companies: Goldman Sachs
 *
 * Problem : Assign a unique digit to each letter so that  WORD1 + WORD2 = RESULT.
 *           Leading letters cannot be 0.
 * Example : SEND + MORE = MONEY  ->  9567 + 1085 = 10652
 *
 * Approach: Backtracking. Collect the distinct letters. Assign digits 0..9 to them one by
 *           one (each digit used at most once). When all are assigned, check the equation.
 * Time: O(10! / (10 - letters)!)   Space: O(letters)
 */
public class Q19_CryptarithmeticPuzzle {

    static String word1 = "SEND", word2 = "MORE", result = "MONEY";
    static List<Character> letters = new ArrayList<>();
    static int[] digitOf = new int[26];          // digit assigned to each letter
    static boolean[] usedDigit = new boolean[10];

    static boolean solve(int index) {
        if (index == letters.size()) {           // all letters have digits
            return value(word1) + value(word2) == value(result);
        }
        char letter = letters.get(index);
        for (int d = 0; d <= 9; d++) {
            if (usedDigit[d]) continue;
            if (d == 0 && isLeading(letter)) continue;   // no leading zeros
            usedDigit[d] = true;
            digitOf[letter - 'A'] = d;                    // assign
            if (solve(index + 1)) return true;
            usedDigit[d] = false;                         // unassign
        }
        return false;
    }

    static boolean isLeading(char ch) {
        return word1.charAt(0) == ch || word2.charAt(0) == ch || result.charAt(0) == ch;
    }

    static long value(String word) {             // convert letters to the number
        long num = 0;
        for (char ch : word.toCharArray()) num = num * 10 + digitOf[ch - 'A'];
        return num;
    }

    public static void main(String[] args) {
        Set<Character> unique = new LinkedHashSet<>();
        for (char ch : (word1 + word2 + result).toCharArray()) unique.add(ch);
        letters.addAll(unique);

        if (solve(0)) {
            System.out.println(value(word1) + " + " + value(word2) + " = " + value(result)); // 9567 + 1085 = 10652
        } else {
            System.out.println("No solution");
        }
    }
}
