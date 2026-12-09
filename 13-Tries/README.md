# 13 - Tries

Total questions: **6**

Run any file directly (Java 11+):  `java Q01_FileName.java`

| # | Question | Key Idea | Complexity | Companies |
|---|----------|----------|------------|-----------|
| 1 | [Construct a Trie from Scratch (Insert, Search, StartsWith)  (LeetCode 208)](Q01_ImplementTrie.java) | Each TrieNode has 26 children (one per letter) and a flag isEnd. | Time: O(L) per operation   Space: O(total letters * 26) | Accolite, Amazon, D-E-Shaw, FactSet, Microsoft |
| 2 | [Print Unique Rows in a Given Boolean Matrix](Q02_UniqueRowsBooleanMatrix.java) | Binary Trie (2 children: 0 and 1). | Time: O(rows * cols)   Space: O(rows * cols) | Amazon, Zoho |
| 3 | [Word Break Problem (Trie solution)](Q03_WordBreakTrie.java) | Put the dictionary in a Trie. dp[i] = can s[i..] be broken? From position i, walk the Trie along s; every time a word ends at position j and dp[j+1] is true, then dp[i] is true. | Time: O(n^2)   Space: O(dictionary letters + n) | Amazon, Google, Hike, IBM, MAQ Software, Microsoft, Walmart, Zoho |
| 4 | [Given a Sequence of Words, Print all Anagrams Together (Trie)](Q04_PrintAnagramsTogether.java) | Sort each word's letters and insert the sorted form into a Trie. | Time: O(n * k log k)   Space: O(n * k) | Amazon, D-E-Shaw, Goldman Sachs, Morgan Stanley, Snapdeal, Microsoft |
| 5 | [Find Shortest Unique Prefix for Every Word in a Given List](Q05_ShortestUniquePrefix.java) | Trie where every node stores 'count' = how many words pass through it. | Time: O(total letters)   Space: O(total letters * 26) | Microsoft, Google |
| 6 | [Implement a Phone Directory (search suggestions while typing)](Q06_PhoneDirectory.java) | Insert all contacts into a Trie. | Time: O(total letters + output)   Space: O(total letters * 26) | Amazon, Microsoft, Snapdeal |
