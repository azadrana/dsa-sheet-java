# DSA Sheet in Java: 375 Interview Questions

Topic-wise solutions to a 375-question DSA interview sheet, written in **simple Java** with
comments on every step. Each file runs on its own and prints its expected output.

## Topics

| # | Topic | Questions |
|---|-------|-----------|
| 01 | [Arrays](01-Arrays/) | 26 |
| 02 | [Strings](02-Strings/) | 22 |
| 03 | [2D Arrays (Matrix)](03-2D-Arrays/) | 10 |
| 04 | [Searching & Sorting](04-Searching-Sorting/) | 23 |
| 05 | [Backtracking](05-Backtracking/) | 21 |
| 06 | [Linked List](06-Linked-List/) | 26 |
| 07 | [Stacks & Queues](07-Stacks-Queues/) | 27 |
| 08 | [Greedy](08-Greedy/) | 22 |
| 09 | [Binary Trees](09-Binary-Trees/) | 33 |
| 10 | [Binary Search Trees](10-Binary-Search-Trees/) | 21 |
| 11 | [Heaps & Hashing](11-Heaps-Hashing/) | 28 |
| 12 | [Graphs](12-Graphs/) | 40 |
| 13 | [Tries](13-Tries/) | 6 |
| 14 | [Dynamic Programming](14-Dynamic-Programming/) | 54 |
| 15 | [Bit Manipulation](15-Bit-Manipulation/) | 10 |
| 16 | [Segment Trees & Fenwick Trees](16-Segment-Trees/) | 6 |
| | **Total** | **375** |

Each topic folder has its own `README.md` with a revision table: question, key idea,
time/space complexity and companies.

## How every solution file is written

```
/*
 * Q3. Maximum Subarray  (LeetCode 53)          <- question
 * Companies: Microsoft, Facebook               <- where it was asked
 *
 * Problem : ...                                <- short statement
 * Example : ...                                <- input -> output
 *
 * Approach: ...                                <- the idea in plain words
 * Time: O(n)   Space: O(1)                     <- complexity
 */
public class Q03_MaximumSubarray {
    static int maxSubArray(int[] nums) { ... }       // solution, every step commented
    public static void main(String[] args) { ... }   // runs examples, expected output in comments
}
```

- File names start with the question number (`Q01_`, `Q02_` ...), so folders stay in sheet order.
- Variable names are plain English (`left`, `right`, `maxSum`, `visited` ...).
- Where both an easy method and a more optimal one exist, the comments say which is which.

## Running the code

Java 11 or newer can run a single file directly:

```bash
java 01-DSA-Sheet/01-Arrays/Q03_MaximumSubarray.java
```

From the repo root, compile and run solutions (GitHub Actions runs the same check on every push):

```bash
bash run-all.sh                          # whole repo
bash run-all.sh 01-DSA-Sheet             # only the sheet
bash run-all.sh 01-DSA-Sheet/12-Graphs   # one topic
```

## Suggested study plan

| Level  | Ideal time per question |
|--------|-------------------------|
| Easy   | 5-10 min                |
| Medium | 15-20 min               |
| Hard   | 40-60 min               |

1. Solve about **5 questions a day**, in folder order.
2. Try each question yourself first. Open the solution only after the ideal time is up.
3. Read the **Approach** comment, close the file, and write the code again from memory.
4. Tick the question in [PROGRESS.md](PROGRESS.md).
5. Revision: go through a topic's `README.md` table and recall the key idea for each row.
   Open the file only for the ones you can't recall.

## Folder layout

```
01-DSA-Sheet/
|-- 01-Arrays/ ... 16-Segment-Trees/   one folder per topic (QNN_Name.java + README.md)
|-- PROGRESS.md                        checkbox tracker for all 375 questions
`-- README.md                          this file
```

To learn the concepts behind these questions first, see [02-DSA-Fundamentals](../02-DSA-Fundamentals/).
