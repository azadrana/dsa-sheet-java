# 04 - Searching & Sorting

Total questions: **23**

Run any file directly (Java 11+):  `java Q01_FileName.java`

| # | Question | Key Idea | Complexity | Companies |
|---|----------|----------|------------|-----------|
| 1 | [Permute Two Arrays such that Sum of Every Pair is Greater or Equal to K](Q01_PermuteTwoArraysSumAtLeastK.java) | Greedy. Pair the smallest of A with the largest of B. Sort A ascending and B descending, then check every pair. | Time: O(n log n)   Space: O(1) | Samsung |
| 2 | [Counting Sort](Q02_CountingSort.java) | Count how many times each value appears, then rewrite the array value by value in increasing order. | Time: O(n + maxValue)   Space: O(maxValue) | Samsung, Morgan Stanley, Snapdeal, EPAM Systems |
| 3 | [Find Common Elements in Three Sorted Arrays](Q03_CommonElementsThreeSortedArrays.java) | Three pointers. If all equal -> common. | Time: O(n1 + n2 + n3)   Space: O(1) extra | MAQ Software, Microsoft, VMWare |
| 4 | [Searching in an Array where Adjacent Elements Differ by at most k](Q04_SearchAdjacentDifferByK.java) | Jump search. If arr[i] != x, then x is at least /arr[i] - x/ / k steps away, so we can safely jump that many steps (at least 1). | Time: O(n) worst, much faster on average   Space: O(1) | TCS, Amazon |
| 5 | [Ceiling in a Sorted Array](Q05_CeilingInSortedArray.java) | Binary search. If arr[mid] >= x, it is a candidate; search left for a smaller one. | Time: O(log n)   Space: O(1) | TCS |
| 6 | [Pair with Given Difference](Q06_PairWithGivenDifference.java) | Sort, then two pointers i and j (both from start). | Time: O(n log n)   Space: O(1) | Amazon, Visa |
| 7 | [Majority Element  (LeetCode 169)](Q07_MajorityElement.java) | Boyer-Moore Voting. Keep a candidate and a counter. | Time: O(n)   Space: O(1) | Amazon, Google |
| 8 | [Count Triplets with Sum Smaller than a Given Value](Q08_CountTripletsSmallerSum.java) | Sort. Fix i, then two pointers j (left) and k (right). | Time: O(n^2)   Space: O(1) | Amazon, SAP Labs |
| 9 | [Maximum Sum Subsequence with no Adjacent Elements (Stickler Thief)](Q09_MaxSumNoAdjacent.java) | DP with two variables. include = best sum if we take the current element = exclude(prev) + arr[i] exclude = best sum if we skip it                  = max(include, exclude)(prev) | Time: O(n)   Space: O(1) | Amazon, FactSet, OYO Rooms, Paytm, Walmart, Yahoo, Adobe, Flipkart |
| 10 | [Merge Two Sorted Arrays using O(1) Extra Space](Q10_MergeSortedArraysO1Space.java) | Compare the largest of a (from its end) with the smallest of b (from its start). | Time: O((n + m) log(n + m))   Space: O(1) | Amdocs, Goldman Sachs, Juniper, Linkedin, Microsoft, Quikr, Snapdeal, Zoho, Adobe |
| 11 | [Count Inversions of an Array](Q11_CountInversions.java) | Modified Merge Sort. While merging two sorted halves, if left[i] > right[j], then ALL remaining elements in the left half are also > right[j] -> add (mid - i + 1) inversions. | Time: O(n log n)   Space: O(n) | Adobe, Amazon, BankBazaar, Flipkart, Microsoft, Myntra, MakeMyTrip |
| 12 | [Find Duplicates in O(n) Time and O(1) Extra Space  (LeetCode 442)](Q12_FindDuplicatesO1Space.java) | Use the array itself as a "visited" marker. | Time: O(n)   Space: O(1) extra | Amazon, D-E-Shaw, Flipkart, Paytm, Qualcomm, Zoho |
| 13 | [Radix Sort](Q13_RadixSort.java) | For each digit place (1s, 10s, 100s, ...) do a STABLE counting sort on that digit. | Time: O(d * (n + 10))  d = number of digits   Space: O(n) | Amazon, Microsoft |
| 14 | [Product of Array Except Itself (Product Array Puzzle)](Q14_ProductArrayPuzzle.java) | Prefix product from the left and suffix product from the right. | Time: O(n)   Space: O(1) extra | Accolite, Amazon, D-E-Shaw, Intuit, Morgan Stanley, Opera, Microsoft, Flipkart |
| 15 | [Make all Array Elements Equal (with minimum cost)](Q15_MakeAllElementsEqual.java) | The best target is the MEDIAN (it minimises the sum of absolute differences). | Time: O(n log n)   Space: O(1) | Amazon |
| 16 | [Check if Reversing a Sub Array Makes the Array Sorted](Q16_ReverseSubarrayToSort.java) | Find the first dip (start) and the last dip (end). | Time: O(n)   Space: O(1) | Amazon |
| 17 | [Find Four Elements that Sum to a Given Value (4Sum)  (LeetCode 18)](Q17_FourSum.java) | Sort. Fix two numbers with two loops, find the other two with two pointers. | Time: O(n^3)   Space: O(1) extra | Adobe, Amazon, Google, Microsoft, OYO Rooms |
| 18 | [Median of Two Sorted Arrays of Different Size  (LeetCode 4)](Q18_MedianOfTwoSortedArrays.java) | Binary search on the SMALLER array to find a partition such that left part (from both arrays) has half the elements and every element on the left <= every element on the right. | Time: O(log(min(n, m)))   Space: O(1) | Amazon, Samsung, Microsoft, Google |
| 19 | [Median of a Stream of Running Integers](Q19_MedianOfStream.java) | Two heaps. maxHeap -> smaller half (top = largest of the small numbers) minHeap -> larger half  (top = smallest of the big numbers) Keep sizes balanced (maxHeap may have one extra). | Time: O(log n) per number   Space: O(n) | Amazon, Google |
| 20 | [Print all Subarrays with 0 Sum](Q20_PrintSubarraysWithZeroSum.java) | Prefix sum + HashMap (prefixSum -> list of indexes where it occurred). | Time: O(n + number of answers)   Space: O(n) | Paytm, Adobe |
| 21 | [Aggressive Cows](Q21_AggressiveCows.java) | Binary Search on the answer. For a distance d, greedily place cows from left; if we can place all c cows, d is possible -> try bigger. | Time: O(n log n + n log(maxDistance))   Space: O(1) | Adobe |
| 22 | [Allocate Minimum Number of Pages](Q22_AllocateMinimumPages.java) | Binary Search on the answer (max pages per student). | Time: O(n log(sum))   Space: O(1) | Google, Infosys, Codenation, Amazon, Microsoft |
| 23 | [Minimum Swaps to Sort](Q23_MinimumSwapsToSort.java) | Graph cycles. Pair each value with its original index and sort. | Time: O(n log n)   Space: O(n) | Amazon, Google |
