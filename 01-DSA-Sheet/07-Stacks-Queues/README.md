# 07 - Stacks & Queues

Total questions: **27**

Run any file directly (Java 11+):  `java Q01_FileName.java`

| # | Question | Key Idea | Complexity | Companies |
|---|----------|----------|------------|-----------|
| 1 | [Implement Two Stacks in an Array](Q01_TwoStacksInArray.java) | Stack 1 grows from the left end, Stack 2 grows from the right end. | Time: O(1) per operation   Space: O(n) | 24*7 Innovation Labs, Microsoft, Samsung, Snapdeal |
| 2 | [Evaluation of Postfix Expression](Q02_EvaluatePostfix.java) | Stack. Digit -> push. | Time: O(n)   Space: O(n) | Amazon, Google, Facebook |
| 3 | [Implement Stack using Queues  (LeetCode 225)](Q03_StackUsingQueues.java) | One queue. After adding a new element, rotate the queue (move all older elements behind it) so the newest element is always at the front. | Time: push O(n), pop O(1)   Space: O(n) | Facebook |
| 4 | [Queue Reversal](Q04_QueueReversal.java) | Move all elements into a stack (reverses the order), then back into the queue. | Time: O(n)   Space: O(n) | Amazon, Morgan Stanley |
| 5 | [Implement Stack and Queue using Deque](Q05_StackAndQueueUsingDeque.java) | Stack -> insert at the FRONT, remove from the FRONT   (LIFO) Queue -> insert at the BACK,  remove from the FRONT   (FIFO) | Time: O(1) for every operation   Space: O(n) | Microsoft, Atlassian |
| 6 | [Reverse First K Elements of a Queue](Q06_ReverseFirstKOfQueue.java) | 1. Pop first k into a stack. 2. Push them back to the queue (now reversed, but at the back). | Time: O(n)   Space: O(k) | Microsoft, Amdocs |
| 7 | [Design a Stack with Middle Operation](Q07_StackWithMiddleOperation.java) | Doubly Linked List + a 'middle' pointer. | Time: O(1) for all operations   Space: O(n) | MAQ Software |
| 8 | [Infix to Postfix Conversion](Q08_InfixToPostfix.java) | Stack of operators. - Operand        -> add to output. | Time: O(n)   Space: O(n) | Amazon, Samsung, Paytm, VMware |
| 9 | [Design and Implement Special Stack (getMin in O(1))  (LeetCode 155 - Min Stack)](Q09_SpecialStackGetMin.java) | Two stacks. 'stack' stores all values; 'minStack' stores the minimum at each level (push min(x, current min)). | Time: O(1) per operation   Space: O(n) | Amazon, Google, Microsoft, Visa, Goldman Sachs |
| 10 | [Longest Valid String (Longest Valid Parentheses)  (LeetCode 32)](Q10_LongestValidParentheses.java) | Stack of indexes. Push -1 as a base. | Time: O(n)   Space: O(n) | Google, Microsoft |
| 11 | [Find if an Expression has Duplicate Parenthesis or Not](Q11_DuplicateParenthesis.java) | Push every char except ')'. On ')', pop until '('. If nothing was between them (top is '(' immediately), it's a duplicate. | Time: O(n)   Space: O(n) | Flipkart, Oracle, OYO Rooms, Snapdeal, Walmart, Yatra.com, Microsoft, Google |
| 12 | [Stack Permutations (Check if an array is a stack permutation of another)](Q12_StackPermutation.java) | Simulate. Push each input element; while the stack top equals the next expected output element, pop it. | Time: O(n)   Space: O(n) | Visa |
| 13 | [Count Natural Numbers whose all Permutations are Greater than (or equal to) the Number](Q13_CountNumbersWithAllPermutationsGreater.java) | Generate such numbers using a stack (DFS). | Time: O(answer)   Space: O(answer) | Amazon |
| 14 | [Sort a Stack using Recursion](Q14_SortStackUsingRecursion.java) | sortStack: pop top, sort the remaining stack, then insert the top back in order. | Time: O(n^2)   Space: O(n) recursion | Amazon, Goldman Sachs, IBM, Intuit, Kuliza, Yahoo, Microsoft |
| 15 | [First Non-Repeating Character in a Stream (Queue based approach)](Q15_FirstNonRepeatingInStream.java) | Count array + Queue. Add each char to the queue. | Time: O(n)   Space: O(26) | Microsoft, Flipkart |
| 16 | [The Celebrity Problem (Stack approach)](Q16_CelebrityProblem.java) | Push everyone on a stack. Pop two people a and b: if a knows b, a can't be the celebrity -> push b; else push a. | Time: O(n)   Space: O(n) | Google, Visa, Apple |
| 17 | [Next Larger Element (Next Greater Element)](Q17_NextLargerElement.java) | Monotonic Stack. Traverse from right to left, keep a stack of candidates. | Time: O(n)   Space: O(n) | Visa |
| 18 | [Distance of Nearest Cell having 1](Q18_DistanceOfNearestCellWithOne.java) | Multi-source BFS. Put ALL cells with 1 in the queue first (distance 0). | Time: O(rows * cols)   Space: O(rows * cols) | Flipkart, Facebook |
| 19 | [Rotten Oranges  (LeetCode 994)](Q19_RottenOranges.java) | Multi-source BFS starting from all rotten oranges. | Time: O(rows * cols)   Space: O(rows * cols) | Facebook |
| 20 | [Next Smaller Element](Q20_NextSmallerElement.java) | Monotonic stack from right to left. | Time: O(n)   Space: O(n) | Codenation |
| 21 | [Circular Tour (Gas Station)  (LeetCode 134)](Q21_CircularTour.java) | Greedy, one pass. If the tank goes negative at pump i, no pump between start and i can be the answer, so start again from i + 1. If total petrol >= total distance, the last start works. | Time: O(n)   Space: O(1) | Codenation, Flipkart |
| 22 | [Efficiently Implement k Stacks in a Single Array](Q22_KStacksInSingleArray.java) | Three arrays: arr[]   -> the actual values top[k]  -> index of the top element of each stack (-1 = empty) next[n] -> for a used slot: index of the element below it in the same stack for a free slot: index of the next free slot 'free'  -> start of the free-slot list | Time: O(1) push/pop   Space: O(n + k) | Flipkart |
| 23 | [The Celebrity Problem (Two Pointer approach - O(1) space)](Q23_CelebrityTwoPointer.java) | Two pointers a = 0, b = n - 1. If a knows b -> a is not the celebrity (a++), else b is not (b--). | Time: O(n)   Space: O(1) | Google, Visa, Apple |
| 24 | [Iterative Tower of Hanoi](Q24_IterativeTowerOfHanoi.java) | Use three stacks as rods. If n is even, swap D and A. For move i = 1 .. 2^n - 1: i % 3 == 1 -> legal move between S and D i % 3 == 2 -> legal move between S and A i % 3 == 0 -> legal move between A and D "Legal move" = move the smaller top disk onto the other rod. | Time: O(2^n)   Space: O(n) | Microsoft, Flipkart |
| 25 | [Find the Maximum of Minimums for Every Window Size](Q25_MaxOfMinForEveryWindow.java) | 1. For each element find previous smaller (left) and next smaller (right) with stacks. | Time: O(n)   Space: O(n) | Amazon, Microsoft, Flipkart |
| 26 | [LRU Cache Implementation  (LeetCode 146)](Q26_LRUCache.java) | HashMap (key -> node) + Doubly Linked List (order of use). | Time: O(1) per operation   Space: O(capacity) | Microsoft, Uber, Alibaba |
| 27 | [Find a Tour that Visits all Stations](Q27_TourVisitingAllStations.java) | (Queue/sliding idea) Imagine stations in a queue. | Time: O(n)   Space: O(1) | Uber |
