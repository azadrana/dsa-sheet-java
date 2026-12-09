# 06 - Linked List

Total questions: **26**

Run any file directly (Java 11+):  `java Q01_FileName.java`

| # | Question | Key Idea | Complexity | Companies |
|---|----------|----------|------------|-----------|
| 1 | [Reverse Linked List  (LeetCode 206)](Q01_ReverseLinkedList.java) | Iterative with three pointers: prev, current, next. | Time: O(n)   Space: O(1) | Sprinklr |
| 2 | [Linked List Cycle  (LeetCode 141)](Q02_LinkedListCycle.java) | Floyd's Tortoise and Hare. slow moves 1 step, fast moves 2 steps. | Time: O(n)   Space: O(1) | Accolite, Amazon, D-E-Shaw, Hike, MakeMyTrip, Paytm, Qualcomm, Samsung, Walmart, Adobe ... |
| 3 | [Merge Two Sorted Lists  (LeetCode 21)](Q03_MergeTwoSortedLists.java) | Dummy node + tail pointer. Always attach the smaller head and move it forward. | Time: O(n + m)   Space: O(1) | Accolite, Amazon, Belzabar, Brocade, FactSet, Flipkart, MakeMyTrip, Microsoft, Oracle, Samsung ... |
| 4 | [Delete a Node without Head Pointer  (LeetCode 237)](Q04_DeleteWithoutHead.java) | We can't reach the previous node, so copy the NEXT node's data into this node and delete the next node instead. | Time: O(1)   Space: O(1) | Amazon, Goldman Sachs, Kritikal Solutions, Microsoft, Samsung, Visa |
| 5 | [Remove Duplicates from an Unsorted Linked List](Q05_RemoveDuplicatesUnsorted.java) | HashSet of seen values. If the next value is already seen, unlink it. | Time: O(n)   Space: O(n) | Amazon, Intuit |
| 6 | [Sort a Linked List of 0s, 1s and 2s](Q06_Sort012LinkedList.java) | Count how many 0s, 1s and 2s there are, then overwrite node values in order. | Time: O(n)   Space: O(1) | Microsoft, Amazon, MakeMyTrip |
| 7 | [Multiply Two Numbers Represented by Linked Lists](Q07_MultiplyTwoLinkedLists.java) | Convert each list to a number while taking modulo at every step | Time: O(n + m)   Space: O(1) | Amazon |
| 8 | [Remove Nth Node From End of List  (LeetCode 19)](Q08_RemoveNthNodeFromEnd.java) | Two pointers. Move 'fast' n steps ahead. | Time: O(n)   Space: O(1) | Accolite, Adobe, Amazon, Citicorp, FactSet, Hike, Morgan Stanley, Qualcomm, Samsung, Flipkart ... |
| 9 | [Reorder List  (LeetCode 143)](Q09_ReorderList.java) | 3 steps: 1. Find the middle (slow/fast pointers). | Time: O(n)   Space: O(1) | Amazon, Microsoft, OYO Rooms, Intuit |
| 10 | [Detect and Remove Loop in a Linked List](Q10_DetectAndRemoveLoop.java) | Floyd's algorithm. 1. slow/fast meet inside the loop. | Time: O(n)   Space: O(1) | Accolite, Amazon, D-E-Shaw, Hike, MakeMyTrip, Paytm, Qualcomm, Samsung, Walmart, Adobe ... |
| 11 | [Get the Intersection Point of Two Linked Lists  (LeetCode 160)](Q11_IntersectionPoint.java) | Two pointers. When pointer A reaches the end, jump to head B (and vice versa). | Time: O(n + m)   Space: O(1) | Amazon |
| 12 | [Flatten a Linked List with Next and Child Pointers  (LeetCode 430 style)](Q12_FlattenMultilevelList.java) | Walk the list. When a node has a child: find the tail of the child list, connect tail -> node.next, node.next = child, child = null. | Time: O(n)   Space: O(1) | Google |
| 13 | [Linked List in Zig-Zag Fashion](Q13_ZigZagLinkedList.java) | Walk once with a flag. Expected '<' : if current > next, swap. | Time: O(n)   Space: O(1) | Microsoft |
| 14 | [Reverse a Doubly Linked List](Q14_ReverseDoublyLinkedList.java) | For every node swap its prev and next pointers. | Time: O(n)   Space: O(1) | Walmart |
| 15 | [Delete Nodes which have a Greater Value on the Right Side](Q15_DeleteNodesGreaterOnRight.java) | Reverse the list. Now walk keeping 'maxSoFar'; delete nodes smaller than it. | Time: O(n)   Space: O(1) | Amazon |
| 16 | [Segregate Even and Odd Elements in a Linked List](Q16_SegregateEvenOdd.java) | Build two separate lists (even and odd) using dummy heads, then connect even's tail to odd's head. | Time: O(n)   Space: O(1) | Walmart |
| 17 | [Point to Next Higher Value Node in a Linked List with an Arbitrary Pointer](Q17_PointToNextHigherNode.java) | Copy next into arbit (so arbit forms the same list), then run Merge Sort on the list using the 'arbit' links. | Time: O(n log n)   Space: O(log n) recursion | GeekyAnts |
| 18 | [Rearrange a Given Linked List In-Place](Q18_RearrangeInPlace.java) | Same as Reorder List (Q09): find middle -> reverse second half -> merge alternately. | Time: O(n)   Space: O(1) | Ola, Uber |
| 19 | [Sort a Bitonic Doubly Linked List](Q19_SortBitonicDLL.java) | Find the first node where the value drops. | Time: O(n)   Space: O(1) | Morgan Stanley |
| 20 | [Merge K Sorted Lists  (LeetCode 23)](Q20_MergeKSortedLists.java) | Min-Heap holding the current head of each list. | Time: O(N log k)  N = total nodes   Space: O(k) | Microsoft, Ola, eBay |
| 21 | [Merge Sort for Linked List  (LeetCode 148)   [IMPORTANT]](Q21_MergeSortLinkedList.java) | Merge sort is the best sort for linked lists (no random access needed). | Time: O(n log n)   Space: O(log n) recursion | Accolite, Adobe, Amazon, MAQ Software, Microsoft, Paytm, Veritas |
| 22 | [QuickSort on Singly Linked List   [IMPORTANT]](Q22_QuickSortLinkedList.java) | Take the head as pivot. Split the rest into two lists: 'smaller' (< pivot) and 'greater' (>= pivot). | Time: O(n log n) average, O(n^2) worst   Space: O(log n) average recursion | Paytm |
| 23 | [Sum of Two Linked Lists (Add Two Numbers)](Q23_AddTwoNumbersLinkedList.java) | Reverse both lists so we can add from the last digit (like on paper), add digit by digit with carry, then reverse the result. | Time: O(n + m)   Space: O(1) extra (besides the answer) | Accolite, Amazon, Flipkart, MakeMyTrip, Microsoft, Morgan Stanley, Qualcomm, Snapdeal |
| 24 | [Flattening a Linked List](Q24_FlatteningLinkedList.java) | Every column is sorted. Recursively flatten the list to the right, then merge the current column with it (just like merging two sorted lists). | Time: O(N * columns)   Space: O(columns) recursion | 24*7 Innovation Labs, Amazon, Flipkart, Goldman Sachs, Microsoft, Paytm, Qualcomm, Snapdeal, Visa |
| 25 | [Clone a Linked List with Next and Random Pointer  (LeetCode 138)](Q25_CloneWithRandomPointer.java) | O(1) extra space "interleaving" trick: 1. Insert a copy right after each original:  A -> A' -> B -> B' ... 2. Set copy.random = original.random.next 3. Separate the two lists. | Time: O(n)   Space: O(1) extra | Trilogy |
| 26 | [Subtract Two Numbers Represented as Linked Lists](Q26_SubtractTwoLinkedLists.java) | 1. Remove leading zeros and find which number is bigger (by length, then digit by digit). | Time: O(n + m)   Space: O(1) extra | Amazon, Goldman Sachs |
