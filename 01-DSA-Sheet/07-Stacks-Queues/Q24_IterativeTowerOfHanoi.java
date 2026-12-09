import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Q24. Iterative Tower of Hanoi
 * Companies: Microsoft, Flipkart
 *
 * Problem : Move n disks from rod S to rod D using rod A, without recursion.
 *           Never put a bigger disk on a smaller one. Total moves = 2^n - 1.
 *
 * Approach: Use three stacks as rods. If n is even, swap D and A.
 *   For move i = 1 .. 2^n - 1:
 *     i % 3 == 1 -> legal move between S and D
 *     i % 3 == 2 -> legal move between S and A
 *     i % 3 == 0 -> legal move between A and D
 *   "Legal move" = move the smaller top disk onto the other rod.
 * Time: O(2^n)   Space: O(n)
 */
public class Q24_IterativeTowerOfHanoi {

    static void moveBetween(Deque<Integer> rod1, Deque<Integer> rod2, char name1, char name2) {
        if (rod1.isEmpty()) {
            rod1.push(rod2.pop());
            System.out.println("Move disk " + rod1.peek() + " from " + name2 + " to " + name1);
        } else if (rod2.isEmpty() || rod1.peek() < rod2.peek()) {
            rod2.push(rod1.pop());
            System.out.println("Move disk " + rod2.peek() + " from " + name1 + " to " + name2);
        } else {
            rod1.push(rod2.pop());
            System.out.println("Move disk " + rod1.peek() + " from " + name2 + " to " + name1);
        }
    }

    static void solve(int n) {
        Deque<Integer> source = new ArrayDeque<>(), aux = new ArrayDeque<>(), dest = new ArrayDeque<>();
        char s = 'S', a = 'A', d = 'D';
        for (int disk = n; disk >= 1; disk--) source.push(disk);   // biggest at bottom

        if (n % 2 == 0) {                                          // even n -> swap roles
            char temp = d; d = a; a = temp;
            Deque<Integer> t = dest; dest = aux; aux = t;
        }
        int totalMoves = (1 << n) - 1;
        for (int i = 1; i <= totalMoves; i++) {
            if (i % 3 == 1) moveBetween(source, dest, s, d);
            else if (i % 3 == 2) moveBetween(source, aux, s, a);
            else moveBetween(aux, dest, a, d);
        }
    }

    public static void main(String[] args) {
        solve(3);   // 7 moves
    }
}
