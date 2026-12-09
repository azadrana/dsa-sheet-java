/*
 * Q27. Find a Tour that Visits all Stations
 * Companies: Uber
 *
 * Problem : Same idea as Circular Tour: gas[i] fuel at station i, cost[i] fuel needed to
 *           reach station i+1. Return the starting station index that lets you visit all
 *           stations in a circle, or -1.
 * Example : gas = [1, 2, 3, 4, 5], cost = [3, 4, 5, 1, 2]  ->  3
 *
 * Approach: (Queue/sliding idea) Imagine stations in a queue. Keep adding stations from
 *           the back while fuel stays >= 0; when fuel goes negative, remove stations from
 *           the front (move the start). Equivalent greedy single pass shown below.
 * Time: O(n)   Space: O(1)
 */
public class Q27_TourVisitingAllStations {

    static int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGas = 0, totalCost = 0;
        for (int i = 0; i < gas.length; i++) {
            totalGas += gas[i];
            totalCost += cost[i];
        }
        if (totalGas < totalCost) return -1;      // impossible overall

        int start = 0, fuel = 0;
        for (int i = 0; i < gas.length; i++) {
            fuel += gas[i] - cost[i];
            if (fuel < 0) {                       // stuck before reaching i+1
                start = i + 1;                    // all stations up to i are bad starts
                fuel = 0;
            }
        }
        return start;
    }

    public static void main(String[] args) {
        System.out.println(canCompleteCircuit(new int[]{1, 2, 3, 4, 5}, new int[]{3, 4, 5, 1, 2})); // 3
        System.out.println(canCompleteCircuit(new int[]{2, 3, 4}, new int[]{3, 4, 3}));             // -1
    }
}
