/*
 * Tower of Hanoi (classic recursion)
 * Move n disks from rod A to rod C using rod B. Rules: move one disk at a time,
 * and never put a bigger disk on a smaller one.
 *
 * Think recursively (trust the recursion!):
 *   1. Move the top n-1 disks from A to B (using C)
 *   2. Move the biggest disk from A to C
 *   3. Move the n-1 disks from B to C (using A)
 * Moves = 2^n - 1   Time: O(2^n)   Space: O(n) stack
 */
public class TowerOfHanoi {

    static int moves = 0;

    static void hanoi(int n, char from, char to, char helper) {
        if (n == 0) return;                          // no disk to move
        hanoi(n - 1, from, helper, to);              // step 1
        System.out.println("Move disk " + n + " from " + from + " to " + to);  // step 2
        moves++;
        hanoi(n - 1, helper, to, from);              // step 3
    }

    public static void main(String[] args) {
        hanoi(3, 'A', 'C', 'B');
        System.out.println("Total moves: " + moves);   // 7 (= 2^3 - 1)
    }
}
