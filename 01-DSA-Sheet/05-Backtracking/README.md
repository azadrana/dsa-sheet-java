# 05 - Backtracking

Total questions: **21**

Run any file directly (Java 11+):  `java Q01_FileName.java`

| # | Question | Key Idea | Complexity | Companies |
|---|----------|----------|------------|-----------|
| 1 | [Rat in a Maze](Q01_RatInAMaze.java) | Backtracking. From each cell try D, L, R, U (alphabetical => sorted output). | Time: O(4^(n*n))   Space: O(n*n) | Microsoft, Amazon |
| 2 | [Combination Sum  (LeetCode 39)](Q02_CombinationSum.java) | Backtracking. At index i, either use candidates[i] again (stay at i) or move to the next index. | Time: O(2^target) roughly   Space: O(target) | Adobe, Amazon, Microsoft |
| 3 | [Crossword Puzzle (HackerRank)](Q03_CrosswordPuzzle.java) | Backtracking. Take the next word, try to place it at every cell, both horizontally and vertically. | Time: exponential (small grid, few words)   Space: O(words) | Microsoft |
| 4 | [Longest Possible Route in a Matrix with Hurdles](Q04_LongestRouteWithHurdles.java) | Backtracking DFS. Try all 4 directions, mark the cell visited while inside the path, and keep the maximum length when the destination is reached. | Time: O(4^(rows*cols))   Space: O(rows*cols) | Microsoft |
| 5 | [Printing all Solutions in N-Queen Problem  (LeetCode 51)](Q05_NQueens.java) | Backtracking row by row. For each row, try every column. | Time: O(n!)   Space: O(n) | Accolite, Amazon, Amdocs, D-E-Shaw, MAQ Software, Twitter, Visa, Microsoft |
| 6 | [Solve the Sudoku  (LeetCode 37)](Q06_SolveSudoku.java) | Backtracking. Find an empty cell, try digits 1..9 that are valid there, recurse; if stuck, reset the cell to 0 and try the next digit. | Time: O(9^(empty cells)) worst   Space: O(81) | Amazon, Directi, Flipkart, MakeMyTrip, MAQ Software, Microsoft, Ola, Oracle, PayPal, Zoho |
| 7 | [Partition Equal Subset Sum  (LeetCode 416)](Q07_PartitionEqualSubsetSum.java) | If total is odd -> false. Otherwise find a subset with sum = total / 2. Recursion (include / exclude each number) + memoization so each | Time: O(n * sum)   Space: O(n * sum) | Amazon, Adobe, Accolite, Traveloka |
| 8 | [M Coloring Problem](Q08_MColoringProblem.java) | Backtracking. Assign colors to vertices one by one. | Time: O(m^V)   Space: O(V) | Amazon |
| 9 | [Knight's Tour](Q09_KnightsTour.java) | Backtracking. From the current square try all 8 knight moves; if a move lands on an unvisited square, take it and recurse. | Time: O(8^(n*n)) worst   Space: O(n*n) | IBM |
| 10 | [Sudoku (Valid Sudoku check)  (LeetCode 36)](Q10_ValidSudoku.java) | Three boolean tables: rowSeen[9][10], colSeen[9][10], boxSeen[9][10]. Box number for (r, c) = (r / 3) * 3 + (c / 3). | Time: O(81)   Space: O(81) | Amazon, Adobe, Accolite, Traveloka |
| 11 | [Remove Invalid Parentheses  (LeetCode 301)](Q11_RemoveInvalidParentheses.java) | BFS level by level. Level k = strings with k characters removed. | Time: O(n * 2^n) worst   Space: O(2^n) | Uber |
| 12 | [Word Break Problem using Backtracking (print all sentences)  (LeetCode 140)](Q12_WordBreakBacktracking.java) | Backtracking. Try every prefix; if it is a dictionary word, add it to the current sentence and solve the remaining suffix. | Time: O(2^n) worst   Space: O(n) | (common in Amazon, Google) |
| 13 | [Print all Palindromic Partitions of a String  (LeetCode 131)](Q13_PalindromicPartitions.java) | Backtracking. Take every palindromic prefix as the next part, then partition the remaining string. | Time: O(n * 2^n)   Space: O(n) | Facebook, Amazon, Microsoft |
| 14 | [Find Shortest Safe Route in a Path with Landmines](Q14_ShortestSafeRouteLandmines.java) | 1. Mark all neighbours of every landmine as unsafe. | Time: O(rows * cols)   Space: O(rows * cols) | Facebook, Amazon, Microsoft |
| 15 | [Partition of a Set into K Subsets with Equal Sum  (LeetCode 698)](Q15_PartitionIntoKEqualSubsets.java) | target = total / k. Backtracking: fill one bucket at a time. | Time: O(k * 2^n)   Space: O(n) | Amazon |
| 16 | [Hamiltonian Cycle (Backtracking)](Q16_HamiltonianCycle.java) | Backtracking. path[0] = 0. For position pos, try each vertex v that is adjacent to path[pos-1] and not already in the path. | Time: O(n!)   Space: O(n) | Amazon |
| 17 | [Tug of War](Q17_TugOfWar.java) | Backtracking. For each element decide: put it in subset A or not, while A's size stays <= n/2. When A has exactly n/2 elements, compare the difference. | Time: O(2^n)   Space: O(n) | Google |
| 18 | [Maximum Possible Number by doing at most K swaps](Q18_MaxNumberAtMostKSwaps.java) | Backtracking. At position i, find the largest digit to its right. | Time: O(n^k) roughly   Space: O(n) | Amazon, Adobe, Accolite, Traveloka |
| 19 | [Solving Cryptarithmetic Puzzles](Q19_CryptarithmeticPuzzle.java) | Backtracking. Collect the distinct letters. | Time: O(10! / (10 - letters)!)   Space: O(letters) | Goldman Sachs |
| 20 | [Find Paths from Corner Cell to Middle Cell in Maze](Q20_PathsCornerToMiddle.java) | Backtracking DFS from each corner. | Time: O(4^(n*n)) worst   Space: O(n*n) | Meta |
| 21 | [Arithmetic Expressions (HackerRank)](Q21_ArithmeticExpressions.java) | Backtracking with memoization on (index, value mod 101). | Time: O(n * 101 * 3)   Space: O(n * 101) | Flipkart |
