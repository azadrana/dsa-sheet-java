# 10 - Binary Search Trees

Total questions: **21**

Run any file directly (Java 11+):  `java Q01_FileName.java`

| # | Question | Key Idea | Complexity | Companies |
|---|----------|----------|------------|-----------|
| 1 | [Lowest Common Ancestor of a Binary Search Tree  (LeetCode 235)](Q01_LowestCommonAncestorBST.java) | Use the BST property. If both values are smaller, LCA is in the left subtree; if both are bigger, it is in the right subtree; otherwise current node splits them -> it is the LCA. | Time: O(h)   Space: O(1) | Accolite, Amazon, Flipkart, MAQ Software, Microsoft, Samsung, Synopsys |
| 2 | [Binary Search Tree: Search and Insertion](Q02_SearchAndInsertBST.java) | At each node go left if the value is smaller, right if bigger. | Time: O(h)   Space: O(1) iterative search, O(h) recursive insert | Accolite, Amazon, Microsoft, Paytm, Samsung |
| 3 | [Minimum Element in BST](Q03_MinimumElementBST.java) | The smallest value is the leftmost node. | Time: O(h)   Space: O(1) | Microsoft |
| 4 | [Inorder Predecessor and Successor in BST](Q04_PredecessorSuccessor.java) | Walk from the root like a search: node.data < key -> it is a predecessor candidate, go right node.data > key -> it is a successor candidate, go left equal           -> pre = max of left subtree, suc = min of right subtree | Time: O(h)   Space: O(1) | Google, Adobe, Goldman Sachs, Directi |
| 5 | [Check whether BST Contains a Dead End](Q05_BSTDeadEnd.java) | Pass the allowed range (min, max) down the tree. | Time: O(n)   Space: O(h) | Walmart |
| 6 | [Binary Tree to BST (keep the same structure)](Q06_BinaryTreeToBST.java) | 1. Store all values (any traversal) and sort them. | Time: O(n log n)   Space: O(n) | HSBC |
| 7 | [Kth Largest Element in BST](Q07_KthLargestInBST.java) | REVERSE inorder (right, node, left) visits values from largest to smallest. | Time: O(h + k)   Space: O(h) | Accolite, Amazon, Samsung, SAP Labs, Microsoft |
| 8 | [Validate Binary Search Tree  (LeetCode 98)](Q08_ValidateBST.java) | Pass a valid range (min, max) down. | Time: O(n)   Space: O(h) | OYO Rooms, Qualcomm, Samsung, Snapdeal, VMWare, Walmart, Amazon, Facebook |
| 9 | [Kth Smallest Element in a BST  (LeetCode 230)](Q09_KthSmallestInBST.java) | Iterative inorder traversal with a stack (inorder = sorted order). | Time: O(h + k)   Space: O(h) | Accolite, Amazon, Google |
| 10 | [Delete Node in a BST  (LeetCode 450)](Q10_DeleteNodeInBST.java) | Find the node. - 0 or 1 child: replace the node by its child. | Time: O(h)   Space: O(h) | Adobe, Barclays |
| 11 | [Flatten BST to Sorted List](Q11_FlattenBSTToSortedList.java) | Inorder traversal with a 'prev' pointer starting at a dummy node. | Time: O(n)   Space: O(h) | Microsoft |
| 12 | [Preorder to Postorder of a BST](Q12_PreorderToPostorder.java) | Walk the preorder with allowed ranges (min, max), exactly like building the BST: take the current value as root if it fits, process left range, then right range, then output the root (post-order). | Time: O(n)   Space: O(h) | Amazon, Linkedin, Flipkart |
| 13 | [Count BST Nodes that Lie in a Given Range](Q13_CountNodesInRange.java) | Recursion with pruning: value < low  -> only the right subtree can have answers value > high -> only the left subtree otherwise    -> count 1 + both subtrees | Time: O(h + k)  k = nodes in range   Space: O(h) | D-E-Shaw, Google |
| 14 | [Populate Inorder Successor for all Nodes](Q14_PopulateInorderSuccessor.java) | REVERSE inorder (right, node, left). | Time: O(n)   Space: O(h) | SAP Labs |
| 15 | [Convert a Normal BST to a Balanced BST](Q15_NormalBSTToBalanced.java) | 1. Inorder traversal -> sorted list of nodes. | Time: O(n)   Space: O(n) | Paytm |
| 16 | [Merge Two BSTs (print all elements in sorted order)](Q16_MergeTwoBSTs.java) | Two iterative inorder traversals running together (two stacks). | Time: O(n + m)   Space: O(h1 + h2) | DE Shaw India |
| 17 | [Given n Appointments, Find all Conflicting Appointments](Q17_ConflictingAppointments.java) | Interval Tree = BST ordered by start time, where every node also stores 'max' = largest end time in its subtree. | Time: O(n * h)   Space: O(n) | Samsung |
| 18 | [Replace Every Element with the Least Greater Element on its Right](Q18_ReplaceWithLeastGreaterOnRight.java) | Traverse from RIGHT to LEFT inserting into a BST. While inserting x, every time we go LEFT at a node, that node is greater than x -> it is a candidate successor (the last one is the least greater). | Time: O(n * h)  (O(n log n) average)   Space: O(n) | Samsung |
| 19 | [Construct BST from Given Preorder Traversal  (LeetCode 1008)](Q19_BSTFromPreorder.java) | Use an upper bound. Take the next preorder value as root if it is below the bound; its left subtree gets bound = root value, right subtree keeps the old bound. | Time: O(n)   Space: O(h) | Adobe, Morgan Stanley, Microsoft |
| 20 | [Find Median of BST in O(n) Time and O(1) Space](Q20_MedianOfBSTMorris.java) | Morris Inorder Traversal (threads the tree temporarily, O(1) space). | Time: O(n)   Space: O(1) | Amazon |
| 21 | [Largest BST in a Binary Tree   [IMPORTANT]](Q21_LargestBSTInBinaryTree.java) | Post-order. Each call returns info about the subtree: {isBST, size, min, max}. A node forms a BST if both children are BSTs and left.max < node < right.min. | Time: O(n)   Space: O(h) | Amazon, D-E-Shaw, Samsung, Microsoft, Flipkart |
