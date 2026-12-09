/*
 * Q6. Convert a Sentence into its Equivalent Mobile Numeric Keypad Sequence
 * Companies: Adobe
 *
 * Problem : On an old phone keypad, 'A' = 2, 'B' = 22, 'C' = 222, ... space = 0.
 *           Convert an uppercase sentence into the key-press sequence.
 * Example : "GEEKSFORGEEKS"  ->  "4333355777733366677743333557777"
 *
 * Approach: Store the key-press code for each letter A..Z in an array.
 *           For each character, append its code (space -> "0").
 * Time: O(n)   Space: O(1)
 */
public class Q06_SentenceToMobileKeypad {

    // codes[i] is the key presses for letter ('A' + i)
    static final String[] CODES = {
        "2", "22", "222",           // A B C
        "3", "33", "333",           // D E F
        "4", "44", "444",           // G H I
        "5", "55", "555",           // J K L
        "6", "66", "666",           // M N O
        "7", "77", "777", "7777",   // P Q R S
        "8", "88", "888",           // T U V
        "9", "99", "999", "9999"    // W X Y Z
    };

    static String toKeypad(String sentence) {
        StringBuilder result = new StringBuilder();
        for (char ch : sentence.toCharArray()) {
            if (ch == ' ') result.append("0");          // space is key 0
            else result.append(CODES[ch - 'A']);        // letter -> its code
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(toKeypad("GEEKSFORGEEKS")); // 4333355777733366677743333557777
    }
}
