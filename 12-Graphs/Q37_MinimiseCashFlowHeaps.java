import java.util.PriorityQueue;

/*
 * Q37. Minimise the Cash Flow (heap version)
 * Companies: Intuit, Uber
 *
 * Problem : graph[i][j] = money i must give j. Settle with the fewest transactions.
 *           (Recursive version is in Greedy/Q21.)
 * Example : [[0,1000,2000],[0,0,5000],[0,0,0]]
 *           -> Person 1 pays 4000 to Person 2, Person 0 pays 3000 to Person 2
 *
 * Approach: Net amount per person. Max-heap of creditors and max-heap of debtors.
 *           Repeatedly match the biggest debtor with the biggest creditor; push back whatever
 *           is left over.
 * Time: O(n log n)   Space: O(n)
 */
public class Q37_MinimiseCashFlowHeaps {

    static void minCashFlow(int[][] graph) {
        int n = graph.length;
        int[] net = new int[n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) net[i] += graph[j][i] - graph[i][j];

        PriorityQueue<int[]> creditors = new PriorityQueue<>((a, b) -> b[1] - a[1]);   // {person, amount}
        PriorityQueue<int[]> debtors = new PriorityQueue<>((a, b) -> b[1] - a[1]);
        for (int i = 0; i < n; i++) {
            if (net[i] > 0) creditors.add(new int[]{i, net[i]});
            else if (net[i] < 0) debtors.add(new int[]{i, -net[i]});
        }

        while (!creditors.isEmpty() && !debtors.isEmpty()) {
            int[] credit = creditors.poll(), debit = debtors.poll();
            int amount = Math.min(credit[1], debit[1]);
            System.out.println("Person " + debit[0] + " pays " + amount + " to Person " + credit[0]);
            if (credit[1] > amount) creditors.add(new int[]{credit[0], credit[1] - amount});
            if (debit[1] > amount) debtors.add(new int[]{debit[0], debit[1] - amount});
        }
    }

    public static void main(String[] args) {
        minCashFlow(new int[][]{{0, 1000, 2000}, {0, 0, 5000}, {0, 0, 0}});
    }
}
