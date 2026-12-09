import java.util.Arrays;

/*
 * Q26. Cheapest Flights Within K Stops  (LeetCode 787)
 * Companies: Uber, PayPal
 *
 * Problem : Cheapest price from src to dst using at most k stops (k + 1 flights). -1 if none.
 * Example : n = 4, flights (0,1,100) (1,2,100) (2,0,100) (1,3,600) (2,3,200), src 0, dst 3, k = 1  ->  700
 *
 * Approach: Bellman-Ford limited to k + 1 rounds. Each round allows one more flight.
 *           Use a COPY of the previous round's prices so a round adds only one edge.
 * Time: O(k * E)   Space: O(n)
 */
public class Q26_CheapestFlightsKStops {

    static int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] price = new int[n];
        Arrays.fill(price, Integer.MAX_VALUE);
        price[src] = 0;

        for (int round = 0; round <= k; round++) {
            int[] next = price.clone();                       // prices after this round
            for (int[] f : flights) {
                int from = f[0], to = f[1], cost = f[2];
                if (price[from] != Integer.MAX_VALUE && price[from] + cost < next[to]) {
                    next[to] = price[from] + cost;
                }
            }
            price = next;
        }
        return price[dst] == Integer.MAX_VALUE ? -1 : price[dst];
    }

    public static void main(String[] args) {
        int[][] flights = {{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}};
        System.out.println(findCheapestPrice(4, flights, 0, 3, 1)); // 700
        System.out.println(findCheapestPrice(4, flights, 0, 3, 2)); // 400
    }
}
