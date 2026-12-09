import java.util.Arrays;

/*
 * Q22. Efficiently Implement k Stacks in a Single Array
 * Companies: Flipkart
 *
 * Problem : Implement k stacks in one array of size n, using space efficiently
 *           (any stack can use any free slot).
 *
 * Approach: Three arrays:
 *   arr[]   -> the actual values
 *   top[k]  -> index of the top element of each stack (-1 = empty)
 *   next[n] -> for a used slot: index of the element below it in the same stack
 *              for a free slot: index of the next free slot
 *   'free'  -> start of the free-slot list
 * Time: O(1) push/pop   Space: O(n + k)
 */
public class Q22_KStacksInSingleArray {

    int[] arr, top, next;
    int free;

    Q22_KStacksInSingleArray(int k, int n) {
        arr = new int[n];
        top = new int[k];
        next = new int[n];
        Arrays.fill(top, -1);                         // all stacks empty
        for (int i = 0; i < n - 1; i++) next[i] = i + 1;   // all slots free, linked
        next[n - 1] = -1;
        free = 0;
    }

    void push(int stackNumber, int value) {
        if (free == -1) { System.out.println("Overflow"); return; }
        int slot = free;                  // take a free slot
        free = next[slot];                // next free slot
        arr[slot] = value;
        next[slot] = top[stackNumber];    // link to previous top
        top[stackNumber] = slot;          // new top
    }

    int pop(int stackNumber) {
        if (top[stackNumber] == -1) return -1;  // empty stack
        int slot = top[stackNumber];
        top[stackNumber] = next[slot];          // top moves down
        next[slot] = free;                      // slot becomes free
        free = slot;
        return arr[slot];
    }

    public static void main(String[] args) {
        Q22_KStacksInSingleArray stacks = new Q22_KStacksInSingleArray(3, 10);
        stacks.push(2, 15); stacks.push(2, 45);
        stacks.push(1, 17); stacks.push(1, 49); stacks.push(1, 39);
        stacks.push(0, 11); stacks.push(0, 9); stacks.push(0, 7);
        System.out.println("Popped from stack 2: " + stacks.pop(2)); // 45
        System.out.println("Popped from stack 1: " + stacks.pop(1)); // 39
        System.out.println("Popped from stack 0: " + stacks.pop(0)); // 7
    }
}
