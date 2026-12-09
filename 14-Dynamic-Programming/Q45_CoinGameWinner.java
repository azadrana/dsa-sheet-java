/*
 * Q45. Coin Game Winner (each move removes 1, x or y coins)
 * Companies: Ola
 *
 * Problem : n coins. Players A and B alternate; a move removes 1, x or y coins.
 *           The player who takes the LAST coin wins. A moves first. Who wins?
 * Example : n = 5, x = 3, y = 4  ->  A;   n = 2, x = 3, y = 4  ->  B
 *
 * Approach: win[i] = true if the player to move with i coins can force a win.
 *           win[i] = true if any move leads to a losing position for the opponent:
 *           !win[i-1] or !win[i-x] or !win[i-y].
 * Time: O(n)   Space: O(n)
 */
public class Q45_CoinGameWinner {

    static char findWinner(int n, int x, int y) {
        boolean[] win = new boolean[n + 1];             // win[0] = false (no coins, you lost)
        for (int i = 1; i <= n; i++) {
            if (!win[i - 1]) win[i] = true;                         // take 1
            else if (i >= x && !win[i - x]) win[i] = true;          // take x
            else if (i >= y && !win[i - y]) win[i] = true;          // take y
        }
        return win[n] ? 'A' : 'B';
    }

    public static void main(String[] args) {
        System.out.println(findWinner(5, 3, 4)); // A
        System.out.println(findWinner(2, 3, 4)); // B
    }
}
