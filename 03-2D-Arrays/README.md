# 03 - 2D Arrays (Matrix)

Total questions: **10**

Run any file directly (Java 11+):  `java Q01_FileName.java`

| # | Question | Key Idea | Complexity | Companies |
|---|----------|----------|------------|-----------|
| 1 | [Zigzag (or Diagonal) Traversal of Matrix](Q01_DiagonalTraversal.java) | All cells on one diagonal have the same (row + col). | Time: O(rows * cols)   Space: O(1) | Amazon |
| 2 | [Set Matrix Zeroes  (LeetCode 73)](Q02_SetMatrixZeroes.java) | Remember which rows and columns contain a zero (two boolean arrays), then make those rows/columns zero in a second pass. | Time: O(m * n)   Space: O(m + n) | Amazon, Microsoft |
| 3 | [Spiral Matrix  (LeetCode 54)](Q03_SpiralMatrix.java) | Keep four boundaries: top, bottom, left, right. | Time: O(m * n)   Space: O(1) extra | Flipkart, Apple, Societe Generale |
| 4 | [Rotate Image  (LeetCode 48)](Q04_RotateImage.java) | Rotation clockwise = Transpose + Reverse every row. | Time: O(n^2)   Space: O(1) | Microsoft, Paytm, Samsung, Adobe |
| 5 | [Word Search  (LeetCode 79)](Q05_WordSearch.java) | DFS + Backtracking from every cell. | Time: O(m * n * 4^L)  L = word length   Space: O(L) recursion | Google, Ola, Goldman Sachs |
| 6 | [Find the Number of Islands (Using DFS)  (LeetCode 200)](Q06_NumberOfIslands.java) | DFS. When we find a '1', it's a new island -> count++ and "sink" the whole island (turn all its cells to '0') using DFS so it is not counted again. | Time: O(m * n)   Space: O(m * n) recursion in worst case | Microsoft, Uber, Apple, Amazon |
| 7 | [Replace 'O' with 'X' if Surrounded by 'X'  (LeetCode 130 - Surrounded Regions)](Q07_SurroundedRegions.java) | Start DFS from every border 'O' and mark connected cells as safe ('S'). | Time: O(m * n)   Space: O(m * n) recursion | Google |
| 8 | [Find a Common Element in all Rows of a Given Row-Wise Sorted Matrix](Q08_CommonElementInAllRows.java) | Keep a pointer at the END of each row (largest values). | Time: O(rows * cols)   Space: O(rows) | MAQ Software, Microsoft, VMWare |
| 9 | [Create a Matrix with Alternating Rectangles of O and X](Q09_AlternatingRectanglesOX.java) | Same as spiral traversal. Fill one full ring with the current character, shrink the boundaries, then switch character. | Time: O(m * n)   Space: O(1) extra | MAQ, VMWare |
| 10 | [Maximum Size Rectangle of all 1s  (LeetCode 85 - Maximal Rectangle)](Q10_MaxRectangleOfOnes.java) | Treat each row as the base of a histogram: height[j] = number of continuous 1s above (and including) this row in column j. | Time: O(rows * cols)   Space: O(cols) | Amazon, Microsoft |
