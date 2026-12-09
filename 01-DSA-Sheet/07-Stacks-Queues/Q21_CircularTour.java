/*
 * Q21. Circular Tour (Gas Station)  (LeetCode 134)
 * Companies: Codenation, Flipkart
 *
 * Problem : Petrol pumps in a circle: petrol[i] available, distance[i] to the next pump.
 *           Find the first pump from which a truck can complete the circle (-1 if none).
 * Example : petrol = [4, 6, 7, 4], distance = [6, 5, 3, 5]  ->  1
 *
 * Approach: Greedy, one pass.
 *   If the tank goes negative at pump i, no pump between start and i can be the answer,
 *   so start again from i + 1. If total petrol >= total distance, the last start works.
 * Time: O(n)   Space: O(1)
 */
public class Q21_CircularTour {

    static int tour(int[] petrol, int[] distance) {
        int start = 0, tank = 0, total = 0;
        for (int i = 0; i < petrol.length; i++) {
            int gain = petrol[i] - distance[i];
            tank += gain;
            total += gain;
            if (tank < 0) {          // can't reach pump i+1 from 'start'
                start = i + 1;       // try starting from the next pump
                tank = 0;
            }
        }
        return total >= 0 ? start : -1;
    }

    public static void main(String[] args) {
        System.out.println(tour(new int[]{4, 6, 7, 4}, new int[]{6, 5, 3, 5})); // 1
    }
}
