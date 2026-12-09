import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/*
 * Q21. Snakes and Ladders (minimum dice throws)
 * Companies: Goldman Sachs, MakeMyTrip
 *
 * Problem : Board cells 1..30. move[i] = destination of a snake/ladder starting at i (or -1).
 *           You control the dice (1..6). Minimum throws to reach cell 30 from cell 1.
 * Example : ladders 3->22, 5->8, 11->26, 20->29; snakes 27->1, 21->9, 17->4, 19->7  ->  3
 *
 * Approach: BFS on cells. From cell c, a throw reaches c+1..c+6 (then follow snake/ladder).
 *           BFS level = number of throws.
 * Time: O(n * 6)   Space: O(n)
 */
public class Q21_SnakesAndLadders {

    static int minThrows(int n, int[] move) {
        int[] throwsNeeded = new int[n + 1];
        Arrays.fill(throwsNeeded, -1);
        Queue<Integer> queue = new LinkedList<>();
        queue.add(1);
        throwsNeeded[1] = 0;

        while (!queue.isEmpty()) {
            int cell = queue.poll();
            if (cell == n) return throwsNeeded[cell];
            for (int dice = 1; dice <= 6 && cell + dice <= n; dice++) {
                int next = cell + dice;
                if (move[next] != -1) next = move[next];      // snake or ladder
                if (throwsNeeded[next] == -1) {
                    throwsNeeded[next] = throwsNeeded[cell] + 1;
                    queue.add(next);
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int n = 30;
        int[] move = new int[n + 1];
        Arrays.fill(move, -1);
        move[3] = 22; move[5] = 8; move[11] = 26; move[20] = 29;   // ladders
        move[27] = 1; move[21] = 9; move[17] = 4; move[19] = 7;    // snakes
        System.out.println(minThrows(n, move)); // 3
    }
}
