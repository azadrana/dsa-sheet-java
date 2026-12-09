/*
 * Q21. Minimize Cash Flow among a Given Set of Friends who have Borrowed Money
 *
 * Problem : graph[i][j] = amount person i must pay person j. Settle all debts with the
 *           minimum number of transactions.
 * Example : graph = [[0,1000,2000],[0,0,5000],[0,0,0]]
 *           -> Person 1 pays 4000 to Person 2, Person 0 pays 3000 to Person 2
 *
 * Approach: Compute everyone's net amount (received - paid).
 *   Greedy: the person who owes the most pays the person who should receive the most
 *   min(debt, credit). One of them becomes 0. Repeat.
 * Time: O(n^2)   Space: O(n)
 */
public class Q21_MinimizeCashFlow {

    static void minCashFlow(int[][] graph) {
        int n = graph.length;
        int[] net = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                net[i] += graph[j][i] - graph[i][j];   // incoming - outgoing
            }
        }
        settle(net);
    }

    static void settle(int[] net) {
        int maxCredit = 0, maxDebit = 0;
        for (int i = 0; i < net.length; i++) {
            if (net[i] > net[maxCredit]) maxCredit = i;   // should receive most
            if (net[i] < net[maxDebit]) maxDebit = i;     // owes most
        }
        if (net[maxCredit] == 0 && net[maxDebit] == 0) return;   // all settled

        int amount = Math.min(-net[maxDebit], net[maxCredit]);
        net[maxCredit] -= amount;
        net[maxDebit] += amount;
        System.out.println("Person " + maxDebit + " pays " + amount + " to Person " + maxCredit);
        settle(net);                                       // repeat for the rest
    }

    public static void main(String[] args) {
        int[][] graph = {{0, 1000, 2000}, {0, 0, 5000}, {0, 0, 0}};
        minCashFlow(graph);
    }
}
