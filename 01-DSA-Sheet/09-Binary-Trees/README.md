# 09 - Binary Trees

Total questions: **33**

Run any file directly (Java 11+):  `java Q01_FileName.java`

| # | Question | Key Idea | Complexity | Companies |
|---|----------|----------|------------|-----------|
| 1 | [Maximum Depth of Binary Tree  (LeetCode 104)](Q01_MaxDepth.java) | Recursion: depth = 1 + max(depth of left, depth of right). | Time: O(n)   Space: O(h)  h = height | Amazon, Cadence India, CouponDunia, D-E-Shaw, FactSet, FreeCharge, MakeMyTrip |
| 2 | [Reverse Level Order Traversal](Q02_ReverseLevelOrder.java) | Normal BFS (left to right), collect values, then reverse. | Time: O(n)   Space: O(n) | Amazon, Microsoft, Flipkart, Adobe |
| 3 | [Subtree of Another Tree  (LeetCode 572)](Q03_SubtreeOfAnotherTree.java) | For every node of root, check if the tree starting there is the same as sub. | Time: O(n * m)   Space: O(h) | Amazon, Microsoft, Facebook |
| 4 | [Invert Binary Tree  (LeetCode 226)](Q04_InvertBinaryTree.java) | Recursion: swap the children of the root, then invert both subtrees. | Time: O(n)   Space: O(h) | Amazon, Hike |
| 5 | [Binary Tree Level Order Traversal  (LeetCode 102)](Q05_LevelOrderTraversal.java) | BFS with a queue. The queue size at the start of each round = nodes in that level. | Time: O(n)   Space: O(n) | Accolite, Adobe, Amazon, Cisco, D-E-Shaw, Flipkart |
| 6 | [Left View of Binary Tree](Q06_LeftView.java) | DFS visiting LEFT child first, carrying the level. | Time: O(n)   Space: O(h) | Microsoft, Adobe, Cisco |
| 7 | [Right View of Binary Tree  (LeetCode 199)](Q07_RightView.java) | DFS visiting RIGHT child first; first node seen at each new level is visible. | Time: O(n)   Space: O(h) | Amdocs |
| 8 | [ZigZag Tree Traversal  (LeetCode 103)](Q08_ZigZagTraversal.java) | Normal BFS by levels. For odd levels, add values at the FRONT of the level list. | Time: O(n)   Space: O(n) | Amazon, Cisco, FactSet, Hike, Snapdeal, Walmart, Microsoft, Flipkart |
| 9 | [Create a Mirror Tree from the Given Binary Tree](Q09_MirrorTree.java) | Recursion: mirror(root) = new node with left = mirror(root.right), right = mirror(root.left). | Time: O(n)   Space: O(n) for the new tree | Accolite, Adobe, Amazon, Belzabar, eBay, Goldman Sachs, Microsoft, Morgan Stanley, Myntra, Ola, Paytm |
| 10 | [Check if all Leaves are at the Same Level](Q10_LeavesAtSameLevel.java) | DFS with the current level. Remember the level of the first leaf found; every other leaf must have the same level. | Time: O(n)   Space: O(h) | Amazon |
| 11 | [Check for Balanced Tree  (LeetCode 110)](Q11_BalancedTree.java) | Bottom-up recursion returning height, or -1 if a subtree is unbalanced. | Time: O(n)   Space: O(h) | Amazon, Walmart, Microsoft |
| 12 | [Transform to Sum Tree](Q12_TransformToSumTree.java) | Post-order recursion that returns the ORIGINAL sum of the subtree | Time: O(n)   Space: O(h) | Amazon, FactSet, Microsoft, Samsung, Walmart |
| 13 | [Check if Tree is Isomorphic](Q13_IsomorphicTrees.java) | Recursion. Roots must match, and either | Time: O(n)   Space: O(h) | Amazon, Microsoft |
| 14 | [Same Tree  (LeetCode 100)](Q14_SameTree.java) | Recursion: both null -> true; one null or values differ -> false; otherwise compare left subtrees and right subtrees. | Time: O(n)   Space: O(h) | Amazon, Microsoft, Flipkart |
| 15 | [Construct Binary Tree from Preorder and Inorder Traversal  (LeetCode 105)](Q15_BuildTreeFromPreorderInorder.java) | The first element of preorder is the root. | Time: O(n)   Space: O(n) | Accolite, Amazon, Microsoft |
| 16 | [Height of Binary Tree (iterative BFS version)](Q16_HeightOfBinaryTree.java) | (Recursive version is in Q01.) Here: BFS, count how many levels we process. | Time: O(n)   Space: O(width) | Amazon, Cadence India, CouponDunia, D-E-Shaw, FactSet, FreeCharge, MakeMyTrip |
| 17 | [Diameter of a Binary Tree  (LeetCode 543)](Q17_DiameterOfBinaryTree.java) | For each node, the longest path through it = height(left) + height(right). | Time: O(n)   Space: O(h) | Amazon, Microsoft, OYO Rooms |
| 18 | [Top View of Binary Tree](Q18_TopView.java) | BFS with horizontal distance (hd): root 0, left child hd-1, right child hd+1. The FIRST node seen at each hd (BFS = top-most) is in the top view. | Time: O(n log n)   Space: O(n) | Microsoft, Adobe, Expedia Group |
| 19 | [Bottom View of Binary Tree](Q19_BottomView.java) | BFS with horizontal distance. Keep OVERWRITING the value for each hd — the last node seen at a column is the bottom-most. | Time: O(n log n)   Space: O(n) | DE Shaw India |
| 20 | [Diagonal Traversal of Binary Tree](Q20_DiagonalTraversal.java) | Queue. For each node taken from the queue, walk along its right chain | Time: O(n)   Space: O(n) | Amazon, Microsoft |
| 21 | [Boundary Traversal of Binary Tree](Q21_BoundaryTraversal.java) | Three helper walks: 1. Left boundary: keep going left (or right if no left), skip leaves. | Time: O(n)   Space: O(h) | Accolite, Amazon, FactSet, Hike, Kritikal Solutions |
| 22 | [Construct Binary Tree from String with Brackets](Q22_TreeFromBracketString.java) | Recursive parsing with a global index: read the number -> node; if next is '(' parse left child, skip ')'; if next is '(' again parse right child, skip ')'. | Time: O(n)   Space: O(h) | Microsoft, Morgan Stanley, OYO Rooms, Payu, Samsung, Snapdeal, Flipkart |
| 23 | [Minimum Swaps Required to Convert Binary Tree to Binary Search Tree](Q23_MinSwapsBinaryTreeToBST.java) | The inorder traversal of a BST is sorted. | Time: O(n log n)   Space: O(n) | Adobe, Amazon |
| 24 | [Check if a Binary Tree has a Duplicate Subtree of Size 2 or More](Q24_DuplicateSubtreeExists.java) | Serialize every subtree as a string (post-order: "left,right,value"). | Time: O(n^2) worst (string building)   Space: O(n^2) | Google |
| 25 | [Check if a Given Graph is a Tree or Not](Q25_IsGraphATree.java) | A tree with n nodes has exactly n - 1 edges. | Time: O(E * alpha(n))   Space: O(n) | Microsoft, Amazon |
| 26 | [Lowest Common Ancestor in a Binary Tree  (LeetCode 236)](Q26_LowestCommonAncestor.java) | Recursion. If the current node is a or b, return it. | Time: O(n)   Space: O(h) | Accolite, Amazon, American Express, Cisco, Expedia, Flipkart, MakeMyTrip, Microsoft, OYO Rooms |
| 27 | [Min Distance between Two Given Nodes of a Binary Tree](Q27_MinDistanceBetweenNodes.java) | distance(a, b) = depth from LCA to a + depth from LCA to b. | Time: O(n)   Space: O(h) | Amazon, Linkedin, MakeMyTrip, Ola Cabs, Qualcomm, Samsung |
| 28 | [Find all Duplicate Subtrees  (LeetCode 652)](Q28_FindDuplicateSubtrees.java) | Serialize each subtree (post-order) and count serializations in a HashMap. | Time: O(n^2) worst   Space: O(n^2) | Ola |
| 29 | [Kth Ancestor of a Node in Binary Tree](Q29_KthAncestor.java) | DFS that returns true when the target is found below. | Time: O(n)   Space: O(h) | Josh Technology Group |
| 30 | [Binary Tree Maximum Path Sum  (LeetCode 124)](Q30_BinaryTreeMaxPathSum.java) | For each node compute the best "downward" path starting at it: gain = node + max(0, leftGain, rightGain)   (ignore negative branches) The best path THROUGH the node = node + max(0,leftGain) + max(0,rightGain). | Time: O(n)   Space: O(h) | Samsung, Facebook |
| 31 | [Serialize and Deserialize Binary Tree  (LeetCode 297)](Q31_SerializeDeserialize.java) | Preorder traversal writing '#' for null children. | Time: O(n)   Space: O(n) | Flipkart, InMobi, Linkedin, MAQ Software, Microsoft, Paytm, Quikr, Yahoo |
| 32 | [Binary Tree to Doubly Linked List (in-place, inorder order)](Q32_BinaryTreeToDLL.java) | Inorder traversal keeping the previously visited node 'prev'. Link prev.right = current and current.left = prev. | Time: O(n)   Space: O(h) | Accolite, Amazon, Goldman Sachs, Microsoft, Morgan Stanley, Salesforce, Snapdeal |
| 33 | [Print all k-Sum Paths in a Binary Tree](Q33_PrintKSumPaths.java) | DFS keeping the current root-to-node path in a list. | Time: O(n * h)   Space: O(h) | Accolite, Amazon, Goldman Sachs |
