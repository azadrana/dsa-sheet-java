/*
 * Q5. Find Maximum Height Pyramid from the Given Array of Objects
 * Companies: Flipkart, Amazon
 *
 * Problem : Objects have widths. Build a pyramid where each level has MORE objects and
 *           a larger total width than the level above. Find the maximum number of levels.
 * Example : [40, 100, 20, 30]  ->  2   (level 1: [20], level 2: [30, 40] ... )
 *
 * Approach: After sorting, level i simply takes the next i objects (both conditions hold
 *           automatically). So we need the largest h with 1 + 2 + ... + h <= n.
 * Time: O(sqrt(n))   Space: O(1)
 */
public class Q05_MaxHeightPyramid {

    static int maxLevels(int[] widths) {
        int n = widths.length;
        int levels = 0, used = 0;
        while (used + (levels + 1) <= n) {   // can we add the next level?
            levels++;
            used += levels;                  // level k needs k objects
        }
        return levels;
    }

    public static void main(String[] args) {
        System.out.println(maxLevels(new int[]{40, 100, 20, 30}));             // 2
        System.out.println(maxLevels(new int[]{10, 20, 30, 50, 60, 70}));      // 3
    }
}
