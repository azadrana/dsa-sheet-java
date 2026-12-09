# 02 - Strings

Total questions: **22**

Run any file directly (Java 11+):  `java Q01_FileName.java`

| # | Question | Key Idea | Complexity | Companies |
|---|----------|----------|------------|-----------|
| 1 | [Valid Palindrome  (LeetCode 125)](Q01_ValidPalindrome.java) | Two pointers from both ends. Skip characters that are not letters/digits, compare the rest in lowercase. | Time: O(n)   Space: O(1) | Amazon, Cisco, D-E-Shaw, Facebook, FactSet, Morgan Stanley, Paytm, Zoho |
| 2 | [Valid Anagram  (LeetCode 242)](Q02_ValidAnagram.java) | Count array of 26 letters. Add for s, subtract for t. | Time: O(n)   Space: O(1)  (fixed 26 size) | Nagarro, Media.net, Directi, Google, Adobe, Flipkart |
| 3 | [Valid Parentheses  (LeetCode 20)](Q03_ValidParentheses.java) | Stack. Push every opening bracket. | Time: O(n)   Space: O(n) | Google |
| 4 | [Remove Consecutive Characters](Q04_RemoveConsecutiveCharacters.java) | Build a new string. Add a character only if it differs from the last added one. | Time: O(n)   Space: O(n) | Samsung, Adobe |
| 5 | [Longest Common Prefix  (LeetCode 14)](Q05_LongestCommonPrefix.java) | Take the first word as the prefix. | Time: O(total characters)   Space: O(1) | Adobe, Grofers, Dunzo |
| 6 | [Convert a Sentence into its Equivalent Mobile Numeric Keypad Sequence](Q06_SentenceToMobileKeypad.java) | Store the key-press code for each letter A..Z in an array. | Time: O(n)   Space: O(1) | Adobe |
| 7 | [Print all the Duplicates in the Input String](Q07_PrintDuplicatesInString.java) | Count each character using a LinkedHashMap (keeps first-seen order), then print those with count > 1. | Time: O(n)   Space: O(k) distinct characters | Ola, Amdocs |
| 8 | [Longest Substring Without Repeating Characters  (LeetCode 3)](Q08_LongestSubstringWithoutRepeating.java) | Sliding window + HashMap (char -> last index). | Time: O(n)   Space: O(k) | Morgan Stanley, Amazon |
| 9 | [Longest Repeating Character Replacement  (LeetCode 424)](Q09_LongestRepeatingCharacterReplacement.java) | Sliding window. A window is valid if | Time: O(n)   Space: O(1) | Amazon, Google |
| 10 | [Group Anagrams  (LeetCode 49)](Q10_GroupAnagrams.java) | Anagrams become the same word when sorted ("eat" -> "aet"). | Time: O(n * k log k)   Space: O(n * k) | Samsung, Adobe, Amazon |
| 11 | [Longest Palindromic Substring  (LeetCode 5)](Q11_LongestPalindromicSubstring.java) | Expand Around Center. Every palindrome has a center: one char (odd length) or between two chars (even length). | Time: O(n^2)   Space: O(1) | Microsoft, Google, Samsung, Visa |
| 12 | [Palindromic Substrings  (LeetCode 647)](Q12_PalindromicSubstrings.java) | Expand Around Center. Each successful expansion is one palindrome. | Time: O(n^2)   Space: O(1) | Microsoft |
| 13 | [Next Permutation (String version)](Q13_NextPermutationString.java) | Same 3 steps as the array version: 1. From right, find first i with s[i] < s[i+1]. 2. From right, find first j with s[j] > s[i], swap. | Time: O(n)   Space: O(n) for char array | Adobe, Goldman Sachs, Uber |
| 14 | [Count Palindromic Subsequences](Q14_CountPalindromicSubsequences.java) | Dynamic Programming on intervals. | Time: O(n^2)   Space: O(n^2) | Myntra |
| 15 | [Smallest Window in a String Containing all the Characters of Another String](Q15_SmallestWindowContainingAllChars.java) | Sliding window with a count of needed characters. | Time: O(n + m)   Space: O(1) (256 sized array) | Microsoft, Amazon |
| 16 | [Wildcard String Matching  (LeetCode 44)](Q16_WildcardMatching.java) | DP. dp[i][j] = does text[0..i-1] match pattern[0..j-1]? - pattern char is '*'          : dp[i][j] = dp[i][j-1] (* = empty) // dp[i-1][j] (* eats one char) - pattern char is '?' or same  : dp[i][j] = dp[i-1][j-1] | Time: O(n * m)   Space: O(n * m) | Microsoft, Amazon, Ola |
| 17 | [Longest Prefix Suffix (LPS array of KMP)](Q17_LongestPrefixSuffix.java) | Build the KMP 'lps' array. len = length of current matching prefix. | Time: O(n)   Space: O(n) | Flipkart, Swiggy |
| 18 | [Rabin-Karp Algorithm for Pattern Searching](Q18_RabinKarp.java) | Rolling hash. Compute hash of the pattern and of each window of text. | Time: O(n + m) average, O(n*m) worst   Space: O(1) | Microsoft |
| 19 | [Transform One String to Another using Minimum Number of Given Operation](Q19_TransformStringMinOperations.java) | 1. If both strings don't have the same characters (counts), answer is -1. 2. Scan both from the end. | Time: O(n)   Space: O(1) | Directi |
| 20 | [Minimum Window Substring  (LeetCode 76)](Q20_MinimumWindowSubstring.java) | Sliding window with two HashMaps. | Time: O(n + m)   Space: O(k) | Amazon, Google, MakeMyTrip, Microsoft, Media.net, Atlassian, Flipkart |
| 21 | [Boyer Moore Algorithm for Pattern Searching (Bad Character Heuristic)](Q21_BoyerMoore.java) | Compare the pattern from RIGHT to LEFT. On mismatch with text char c, shift the pattern so that the last occurrence of c in the pattern lines up with it (or skip past c if it is not in the pattern). | Time: O(n / m) best, O(n * m) worst   Space: O(256) | Amdocs |
| 22 | [Word Wrap](Q22_WordWrap.java) | Dynamic Programming. dp[i] = min cost to arrange words i..n-1. Try putting words i..j on one line (if they fit), cost = extra^2 + dp[j+1] | Time: O(n^2)   Space: O(n) | Microsoft |
