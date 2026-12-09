# 11 - Heaps & Hashing

Total questions: **28**

Run any file directly (Java 11+):  `java Q01_FileName.java`

| # | Question | Key Idea | Complexity | Companies |
|---|----------|----------|------------|-----------|
| 1 | [Choose k Array Elements such that Difference of Maximum and Minimum is Minimized](Q01_ChooseKMinDifference.java) | Sort. The best k elements are consecutive in sorted order. | Time: O(n log n)   Space: O(1) | - |
| 2 | [Heap Sort](Q02_HeapSort.java) | 1. Build a max-heap (heapify from the last parent down to index 0). | Time: O(n log n)   Space: O(1) | Adobe |
| 3 | [Top K Frequent Elements  (LeetCode 347)](Q03_TopKFrequentElements.java) | Bucket sort by frequency. 1. Count frequencies with a HashMap. | Time: O(n)   Space: O(n) | Amazon, Microsoft |
| 4 | [k Largest Elements in an Array](Q04_KLargestElements.java) | Min-heap of size k keeps the k largest seen so far. | Time: O(n log k)   Space: O(k) | Amazon, Microsoft, Walmart, Adobe |
| 5 | [Next Greater Element I  (LeetCode 496) - stack + HashMap](Q05_NextGreaterElementWithMap.java) | Compute next greater for every element of nums2 with a monotonic stack and store it in a HashMap (value -> next greater). | Time: O(n + m)   Space: O(m) | Amazon, Microsoft, Flipkart, Adobe |
| 6 | [K'th Smallest/Largest Element in Unsorted Array (QuickSelect)](Q06_KthSmallestQuickSelect.java) | QuickSelect (partition from QuickSort). | Time: O(n) average, O(n^2) worst   Space: O(1) | ABCO, Accolite, Amazon, Cisco, Hike, Microsoft, Snapdeal, VMWare, Google, Adobe |
| 7 | [Find the Maximum Repeating Number in O(n) Time and O(1) Extra Space](Q07_MaxRepeatingNumberO1Space.java) | For each value v, add k to arr[v % k]. After this, arr[i] / k = count of i. | Time: O(n)   Space: O(1) | Accolite, Amazon |
| 8 | [K-th Smallest Element after Removing some Integers from Natural Numbers](Q08_KthSmallestAfterRemoving.java) | Sort 'removed'. Start with answer = k. | Time: O(m log m)   Space: O(1) | ABCO, Accolite, Amazon, Cisco, Hike, Microsoft, Snapdeal, VMWare, Google, Adobe |
| 9 | [Find k Closest Elements to a Given Value  (LeetCode 658)](Q09_KClosestElements.java) | Binary search for the LEFT edge of the answer window [left, left + k). | Time: O(log(n - k) + k)   Space: O(1) | Amazon, OYO Rooms |
| 10 | [K'th Largest Element in a Stream  (LeetCode 703)](Q10_KthLargestInStream.java) | Min-heap of size k. Its top is the kth largest. | Time: O(log k) per number   Space: O(k) | Amazon, Cisco, Hike, OYO Rooms, Walmart, Microsoft, Flipkart |
| 11 | [Connect n Ropes with Minimum Cost](Q11_ConnectRopes.java) | Greedy with a min-heap: always join the two shortest ropes | Time: O(n log n)   Space: O(n) | Amazon, OYO Rooms, Goldman Sachs |
| 12 | [Cuckoo Hashing](Q12_CuckooHashing.java) | Two tables, two hash functions. | Time: O(1) lookup/delete, amortized O(1) insert   Space: O(n) | Amazon |
| 13 | [Find Itinerary from a Given List of Tickets](Q13_ItineraryFromTickets.java) | HashMap from -> to. The start city is the one that never appears as a destination. | Time: O(n)   Space: O(n) | Microsoft, Ola, eBay |
| 14 | [Largest Subarray with 0 Sum](Q14_LargestSubarrayZeroSum.java) | Prefix sum + HashMap of FIRST index where each prefix sum appeared. | Time: O(n)   Space: O(n) | Amazon, MakeMyTrip, Microsoft |
| 15 | [Count Distinct Elements in Every Window of Size k](Q15_CountDistinctInWindow.java) | Sliding window + HashMap of counts. | Time: O(n)   Space: O(k) | Accolite, Amazon, Microsoft |
| 16 | [Group Shifted Strings  (LeetCode 249)](Q16_GroupShiftedStrings.java) | Key = differences between consecutive letters (mod 26). | Time: O(total characters)   Space: O(total characters) | Oracle |
| 17 | [Merge K Sorted Lists / Arrays (heap)](Q17_MergeKSortedArrays.java) | Min-heap of {value, arrayIndex, elementIndex}. Pop the smallest, add it to the result, push the next element from the same array. | Time: O(N log k)   Space: O(k) | Microsoft, Ola, eBay |
| 18 | [Find Median from Data Stream  (LeetCode 295)](Q18_FindMedianFromDataStream.java) | Two heaps (class-based design, the version interviewers expect). | Time: addNum O(log n), findMedian O(1)   Space: O(n) | Adobe, Amazon, Apple, D-E-Shaw, Facebook, Flipkart, Google, Intuit, Microsoft, Oracle ... |
| 19 | [Sliding Window Maximum  (LeetCode 239)](Q19_SlidingWindowMaximum.java) | Monotonic Deque of INDEXES with decreasing values. | Time: O(n)   Space: O(k) | Amazon, Directi, Flipkart, Microsoft, Google |
| 20 | [Find the Smallest Positive Missing Number  (LeetCode 41)](Q20_SmallestMissingPositive.java) | Cyclic placement: put every value v (1 <= v <= n) at index v - 1 by swapping. | Time: O(n)   Space: O(1) | Accolite, Amazon, Samsung, Snapdeal |
| 21 | [Find Surpasser Count of Each Element in Array](Q21_SurpasserCount.java) | Merge sort on indexes (like counting inversions). | Time: O(n log n)   Space: O(n) | Amazon, Morgan Stanley, Ola Cabs, SAP Labs |
| 22 | [Tournament Tree and Binary Heap (find second minimum)](Q22_TournamentTreeSecondMin.java) | Build a complete binary tree in an array where leaves hold the elements and each internal node holds the INDEX of the winner (smaller) of its two children. | Time: O(n) build + O(log n) second min   Space: O(n) | Amazon, Ola Cabs, Samsung, Synopsys, Walmart, Microsoft |
| 23 | [Check for Palindrome (can the characters form a palindrome?) - hashing](Q23_PalindromePermutationCheck.java) | Count every character (hash/count array). | Time: O(n)   Space: O(256) | Amazon, Cisco, D-E-Shaw, Facebook, FactSet, Morgan Stanley, Paytm, Zoho |
| 24 | [Length of the Largest Subarray with Contiguous Elements](Q24_LargestSubarrayContiguousElements.java) | For each start i, extend j. Keep max and min and a HashSet for duplicates. | Time: O(n^2)   Space: O(n) | Amazon, Intuit, Microsoft |
| 25 | [Palindrome Substring Queries](Q25_PalindromeSubstringQueries.java) | Rolling hash. Precompute prefix hashes of s and of reverse(s). | Time: O(n) preprocessing, O(1) per query   Space: O(n) | Amazon, Morgan Stanley, Ola Cabs, SAP Labs |
| 26 | [Subarrays with Distinct Elements (sum of lengths)](Q26_SubarraysWithDistinctElements.java) | Two pointers + HashSet. For each start i, extend j as far as elements stay distinct. | Time: O(n)   Space: O(n) | Microsoft, Ola, eBay |
| 27 | [Find the Recurring Sequence in a Fraction](Q27_RecurringSequenceInFraction.java) | Long division. Store each remainder with the position where it appeared | Time: O(denominator)   Space: O(denominator) | MAQ Software |
| 28 | [K Maximum Sum Combinations from Two Arrays](Q28_KMaxSumCombinations.java) | Sort both arrays (ascending, so the largest are at the end). | Time: O(n log n + k log k)   Space: O(k) | Amazon |
