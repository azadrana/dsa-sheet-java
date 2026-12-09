# 01 - Arrays

Total questions: **26**

Run any file directly (Java 11+):  `java Q01_FileName.java`

| # | Question | Key Idea | Complexity | Companies |
|---|----------|----------|------------|-----------|
| 1 | [Maximum and Minimum Element in an Array](Q01_MaxMinElement.java) | Start with the first element as both max and min. | Time: O(n)   Space: O(1) | ABCO, Accolite, Amazon, Cisco, Hike, Microsoft, Snapdeal, VMWare, Google, Adobe |
| 2 | [Reverse the Array](Q02_ReverseArray.java) | Two pointers. One at start, one at end. | Time: O(n)   Space: O(1) | Infosys, Moonfrog Labs |
| 3 | [Maximum Subarray  (LeetCode 53)](Q03_MaximumSubarray.java) | Kadane's Algorithm. Keep a running sum. | Time: O(n)   Space: O(1) | Microsoft, Facebook |
| 4 | [Contains Duplicate  (LeetCode 217)](Q04_ContainsDuplicate.java) | Use a HashSet. If a number is already in the set, it is a duplicate. | Time: O(n)   Space: O(n) | Amazon |
| 5 | [Chocolate Distribution Problem](Q05_ChocolateDistribution.java) | Sort the packets. The best m packets are always next to each other after sorting. | Time: O(n log n)   Space: O(1) | Amazon |
| 6 | [Search in Rotated Sorted Array  (LeetCode 33)](Q06_SearchInRotatedSortedArray.java) | Modified Binary Search. At any mid, at least one half (left or right) is sorted. | Time: O(log n)   Space: O(1) | Microsoft, Google, Adobe, Amazon, D-E-Shaw, Flipkart, Hike, Intuit, MakeMyTrip, Paytm |
| 7 | [Next Permutation  (LeetCode 31)](Q07_NextPermutation.java) | 1. From the right, find the first index i where nums[i] < nums[i+1]  (the "dip"). | Time: O(n)   Space: O(1) | Uber, Goldman Sachs, Adobe |
| 8 | [Best Time to Buy and Sell Stock  (LeetCode 121)](Q08_BestTimeToBuySellStock.java) | Track the minimum price seen so far. | Time: O(n)   Space: O(1) | Amazon, D-E-Shaw, Flipkart, Goldman Sachs, Microsoft, Oracle, Paytm, Walmart, Google ... |
| 9 | [Repeat and Missing Number Array](Q09_RepeatAndMissingNumber.java) | Mark visited numbers by making the value at index (num-1) negative. | Time: O(n)   Space: O(1)  (modifies input) | Amazon |
| 10 | [Kth Largest Element in an Array  (LeetCode 215)](Q10_KthLargestElement.java) | Min-Heap of size k. Keep only the k largest numbers in the heap. | Time: O(n log k)   Space: O(k) | Amazon, Microsoft, Walmart, Adobe |
| 11 | [Trapping Rain Water  (LeetCode 42)](Q11_TrappingRainWater.java) | Auxiliary arrays. leftMax[i]  = tallest bar from 0 to i rightMax[i] = tallest bar from i to end Water above bar i = min(leftMax[i], rightMax[i]) - height[i] | Time: O(n)   Space: O(n) | Samsung |
| 12 | [Product of Array Except Self  (LeetCode 238)](Q12_ProductOfArrayExceptSelf.java) | answer[i] = (product of everything on the left) * (product of everything on the right). | Time: O(n)   Space: O(1) extra (output array not counted) | Microsoft, Facebook |
| 13 | [Maximum Product Subarray  (LeetCode 152)](Q13_MaximumProductSubarray.java) | A negative number turns the smallest product into the largest. | Time: O(n)   Space: O(1) | Amazon, D-E-Shaw, Microsoft, Morgan Stanley, OYO Rooms, Google |
| 14 | [Find Minimum in Rotated Sorted Array  (LeetCode 153)](Q14_FindMinInRotatedSortedArray.java) | Binary Search. Compare mid with the last element (high). | Time: O(log n)   Space: O(1) | Adobe, Amazon, Microsoft, Morgan Stanley, Samsung, Snapdeal, Times Internet |
| 15 | [Find Pair with Given Sum in a Sorted & Rotated Array](Q15_PairSumInSortedRotatedArray.java) | Find the pivot (largest element). | Time: O(n)   Space: O(1) | Microsoft, Google, Apple |
| 16 | [3Sum  (LeetCode 15)](Q16_ThreeSum.java) | Sort the array. Fix one number, then use two pointers to find the other two. | Time: O(n^2)   Space: O(1) extra | Adobe, Amazon, Microsoft, Morgan Stanley, Samsung, Snapdeal, Times Internet |
| 17 | [Container With Most Water  (LeetCode 11)](Q17_ContainerWithMostWater.java) | Two pointers at both ends. Area = width * shorter height. | Time: O(n)   Space: O(1) | Flipkart, Dunzo |
| 18 | [Given Sum Pair (Two Sum)](Q18_GivenSumPair.java) | HashMap of (number -> index). For each number, check if (target - number) was already seen. | Time: O(n)   Space: O(n) | Infosys, Amazon, Flipkart |
| 19 | [Kth Smallest Element](Q19_KthSmallestElement.java) | Max-Heap of size k. Keep the k smallest numbers. | Time: O(n log k)   Space: O(k) | ABCO, Accolite, Amazon, Cisco, Hike, Microsoft, Snapdeal, VMWare, Google, Adobe |
| 20 | [Merge Overlapping Intervals  (LeetCode 56)](Q20_MergeOverlappingIntervals.java) | Sort by start time. If the current interval starts before the last merged interval ends, they overlap -> extend the end. | Time: O(n log n)   Space: O(n) | Google |
| 21 | [Minimum Number of Merge Operations to Make an Array Palindrome](Q21_MinMergeOperationsPalindrome.java) | Two pointers from both ends. - equal      -> move both inward - left small -> merge left with its next element (count++) - right small-> merge right with its previous element (count++) | Time: O(n)   Space: O(1) | Amazon |
| 22 | [Arrange Numbers to Form the Biggest Number  (LeetCode 179)](Q22_LargestNumber.java) | Custom sort. For two numbers a and b, put a first if (a + b) > (b + a) as strings. | Time: O(n log n * k) where k = digits   Space: O(n) | Barclays |
| 23 | [Space Optimization Using Bit Manipulations](Q23_SpaceOptimizationBitManipulation.java) | Instead of a boolean array (1 byte each), use an int array where each int stores 32 flags (1 bit each). | Time: O(b - a)   Space: O((b - a) / 32) | Amazon |
| 24 | [Subarray Sums Divisible by K  (LeetCode 974)](Q24_SubarraySumDivisibleByK.java) | Prefix sum + remainder counting. | Time: O(n)   Space: O(k) | Snapdeal, Microsoft |
| 25 | [Print all Possible Combinations of r Elements in a Given Array of Size n](Q25_CombinationsOfRElements.java) | Backtracking. For each position choose an element from 'start' onwards, so we never pick the same combination twice. | Time: O(nCr * r)   Space: O(r) | Amazon |
| 26 | [Mo's Algorithm (Range Sum Queries offline)](Q26_MosAlgorithm.java) | Mo's Algorithm. 1. Divide the array into blocks of size sqrt(n). | Time: O((n + q) * sqrt(n))   Space: O(q) | Microsoft |
