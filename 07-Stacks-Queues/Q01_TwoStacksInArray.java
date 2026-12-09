/*
 * Q1. Implement Two Stacks in an Array
 * Companies: 24*7 Innovation Labs, Microsoft, Samsung, Snapdeal
 *
 * Problem : Use ONE array to implement two stacks efficiently (no wasted space).
 *
 * Approach: Stack 1 grows from the left end, Stack 2 grows from the right end.
 *           Overflow only when the two tops meet.
 * Time: O(1) per operation   Space: O(n)
 */
public class Q01_TwoStacksInArray {

    static int[] arr = new int[5];
    static int top1 = -1;              // stack 1 starts before index 0
    static int top2 = arr.length;      // stack 2 starts after the last index

    static void push1(int x) {
        if (top1 + 1 == top2) { System.out.println("Overflow"); return; }
        arr[++top1] = x;               // move right and store
    }

    static void push2(int x) {
        if (top1 + 1 == top2) { System.out.println("Overflow"); return; }
        arr[--top2] = x;               // move left and store
    }

    static int pop1() {
        if (top1 == -1) return -1;     // stack 1 empty
        return arr[top1--];
    }

    static int pop2() {
        if (top2 == arr.length) return -1;   // stack 2 empty
        return arr[top2++];
    }

    public static void main(String[] args) {
        push1(5); push2(10); push2(15); push1(11); push2(7);
        System.out.println("pop1 = " + pop1());  // 11
        push2(40);
        System.out.println("pop2 = " + pop2());  // 40
    }
}
