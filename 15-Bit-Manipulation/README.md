# 15 - Bit Manipulation

Total questions: **10**

Run any file directly (Java 11+):  `java Q01_FileName.java`

| # | Question | Key Idea | Complexity | Companies |
|---|----------|----------|------------|-----------|
| 1 | [Count Set Bits in an Integer](Q01_CountSetBits.java) | Brian Kernighan's trick: n & (n - 1) removes the LOWEST set bit. | Time: O(number of set bits)   Space: O(1) | Adobe, Apple |
| 2 | [Find the Two Non-Repeating Elements in an Array of Repeating Elements](Q02_TwoNonRepeatingElements.java) | 1. XOR of all = a ^ b (pairs cancel out). | Time: O(n)   Space: O(1) | Accolite, Amazon, FactSet, Google, MakeMyTrip, Microsoft, Qualcomm, Samsung |
| 3 | [Program to Find Whether a Number is a Power of Two](Q03_PowerOfTwo.java) | A power of two has exactly ONE set bit, so n & (n - 1) == 0 (and n > 0). | Time: O(1)   Space: O(1) | Adobe |
| 4 | [Find Position of the Only Set Bit](Q04_PositionOfOnlySetBit.java) | Check n is a power of two. Then shift right until n becomes 1, counting shifts. | Time: O(log n)   Space: O(1) | Microsoft |
| 5 | [Count Number of Bits to be Flipped to Convert A to B](Q05_BitsToFlipAToB.java) | A ^ B has 1s exactly where they differ. | Time: O(number of set bits)   Space: O(1) | MAQ Software |
| 6 | [Count Total Set Bits in all Numbers from 1 to n](Q06_TotalSetBitsOneToN.java) | Count bit by bit. For bit i, the pattern of 0s and 1s repeats every 2^(i+1) numbers, with 2^i ones in each full cycle. | Time: O(log n)   Space: O(1) | Microsoft |
| 7 | [Copy Set Bits in a Range](Q07_CopySetBitsInRange.java) | Build a mask with 1s in positions l..r:  ((1 << (r - l + 1)) - 1) << (l - 1). | Time: O(1)   Space: O(1) | Facebook |
| 8 | [Calculate Square of a Number without using *, / and pow()](Q08_SquareWithoutMultiply.java) | n * n = sum of (n << i) for every bit i set in n (binary multiplication). | Time: O(log n)   Space: O(1) | Amazon |
| 9 | [Divide Two Integers without using Multiplication, Division and Mod  (LeetCode 29)](Q09_DivideWithoutOperators.java) | Work with positive longs. Subtract the LARGEST (divisor << k) that fits, add (1 << k) to the quotient, and repeat — like long division in binary. | Time: O(log^2 n)   Space: O(1) | Microsoft |
| 10 | [Power Set (all subsets)](Q10_PowerSet.java) | Numbers 0 .. 2^n - 1 represent subsets: bit j set => include element j. | Time: O(n * 2^n)   Space: O(n * 2^n) for the output | Google, Adobe, Paytm |
