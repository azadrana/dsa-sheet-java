# 08 - Greedy

Total questions: **22**

Run any file directly (Java 11+):  `java Q01_FileName.java`

| # | Question | Key Idea | Complexity | Companies |
|---|----------|----------|------------|-----------|
| 1 | [Activity Selection Problem](Q01_ActivitySelection.java) | Greedy — always pick the activity that FINISHES first (leaves the most time). | Time: O(n log n)   Space: O(n) | Facebook, Morgan Stanley, Flipkart |
| 2 | [Greedy Algorithm to Find Minimum Number of Coins](Q02_MinimumCoins.java) | Greedy: always take the largest denomination that fits. | Time: O(V) worst   Space: O(1) | Accolite, Amazon, Morgan Stanley, Oracle, Paytm, Samsung, Snapdeal, Visa, Microsoft, Google |
| 3 | [Minimum Sum of Two Numbers Formed from Digits of an Array](Q03_MinSumOfTwoNumbersFromDigits.java) | Sort the digits. Give digits alternately to the two numbers | Time: O(n log n)   Space: O(1) | Google |
| 4 | [Minimum Sum of Absolute Difference of Pairs of Two Arrays](Q04_MinSumAbsoluteDifferencePairs.java) | Sort both arrays and pair elements at the same index | Time: O(n log n)   Space: O(1) | Amazon |
| 5 | [Find Maximum Height Pyramid from the Given Array of Objects](Q05_MaxHeightPyramid.java) | After sorting, level i simply takes the next i objects (both conditions hold automatically). | Time: O(sqrt(n))   Space: O(1) | Flipkart, Amazon |
| 6 | [Minimum Cost for Acquiring all Coins with k Extra Coins Allowed with Every Coin](Q06_MinCostAcquireAllCoins.java) | Greedy: buy the cheapest coins and take the most expensive ones for free. | Time: O(n log n)   Space: O(1) | - |
| 7 | [Find Maximum Equal Sum of Every Three Stacks](Q07_MaxEqualSumThreeStacks.java) | Compute the three sums. While they are not equal, remove the top of the stack with the largest sum (it can only get closer by shrinking). | Time: O(n1 + n2 + n3)   Space: O(1) | Microsoft, Amazon, Flipkart |
| 8 | [Job Sequencing Problem](Q08_JobSequencing.java) | Greedy. Sort jobs by profit (high to low). | Time: O(n * maxDeadline)   Space: O(maxDeadline) | Microsoft, Accolite |
| 9 | [Greedy Algorithm for Egyptian Fraction](Q09_EgyptianFraction.java) | Greedy: take the largest unit fraction <= nr/dr, which is 1/ceil(dr/nr). | Time: depends on the fraction   Space: O(1) | - |
| 10 | [Fractional Knapsack Problem](Q10_FractionalKnapsack.java) | Greedy by value per unit weight. | Time: O(n log n)   Space: O(n) | Microsoft |
| 11 | [Maximum Length Chain of Pairs  (LeetCode 646)](Q11_MaxLengthChainOfPairs.java) | Same as Activity Selection: sort by the second value, greedily take a pair whenever its first value is greater than the last chosen second value. | Time: O(n log n)   Space: O(1) | Amazon, Microsoft |
| 12 | [Find Smallest Number with Given Number of Digits and Digit Sum](Q12_SmallestNumberWithDigitSum.java) | Greedy from the LAST digit: put the biggest possible digit (9) at the end. | Time: O(d)   Space: O(d) | MAQ Software, OYO Rooms |
| 13 | [Maximize Sum of Consecutive Differences in a Circular Array](Q13_MaxSumConsecutiveDiffCircular.java) | Sort and alternate small and large numbers (1, 8, 2, 4). | Time: O(n log n)   Space: O(1) | Maccafe |
| 14 | [Paper Cut into Minimum Number of Squares](Q14_PaperCutMinSquares.java) | Greedy idea (repeatedly cut the biggest square) is easy but NOT always optimal. | Time: O(a * b * (a + b))   Space: O(a * b) | Google |
| 15 | [Lexicographically Smallest Array after at most K Consecutive Swaps](Q15_LexSmallestArrayKSwaps.java) | Greedy. For each position i, find the smallest element within the next k positions (i .. i+k). | Time: O(n * k)   Space: O(1) | Amazon |
| 16 | [CHOCOLA (SPOJ) - Chocolate Bar Cutting](Q16_ChocolaCutting.java) | Greedy: always make the most expensive cut first (while it crosses the fewest pieces). | Time: O(m log m + n log n)   Space: O(1) | Flipkart |
| 17 | [Find Minimum Time to Finish all Jobs with Given Constraints](Q17_MinTimeToFinishJobs.java) | Binary search on the answer (max units per assignee) — same as "Allocate Minimum Pages". Answer = best units * T. | Time: O(n log(sum))   Space: O(1) | - |
| 18 | [Job Sequencing using Disjoint Set Union](Q18_JobSequencingDSU.java) | DSU where parent[t] = latest free slot <= t. | Time: O(n log n)   Space: O(maxDeadline) | Samsung |
| 19 | [Rearrange Characters in a String such that No Two Adjacent are Same  (LeetCode 767)](Q19_RearrangeNoAdjacentSame.java) | Greedy with a Max-Heap by frequency. | Time: O(n log 26)   Space: O(26) | Amazon, Microsoft |
| 20 | [Minimum Edges to Reverse to Make a Path from Source to Destination](Q20_MinEdgesToReverse.java) | For every edge u->v add (u->v, cost 0) and the reverse (v->u, cost 1). | Time: O(V + E)   Space: O(V + E) | - |
| 21 | [Minimize Cash Flow among a Given Set of Friends who have Borrowed Money](Q21_MinimizeCashFlow.java) | Compute everyone's net amount (received - paid). | Time: O(n^2)   Space: O(n) | - |
| 22 | [Minimum Cost to Cut a Board into Squares](Q22_MinCostCutBoardSquares.java) | Greedy — make expensive cuts EARLY (when they cross few pieces). | Time: O(m log m + n log n)   Space: O(1) | Maccafe |
