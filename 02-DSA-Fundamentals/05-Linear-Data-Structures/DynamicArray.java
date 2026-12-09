/*
 * Dynamic Array (how ArrayList works inside)
 * A normal array has a fixed size. A dynamic array keeps an internal array and, when it is
 * full, creates a new array of DOUBLE the size and copies everything over.
 *   get / set      : O(1)
 *   add at end     : O(1) amortized (the occasional O(n) copy is spread over many adds)
 *   add/remove at i: O(n) (elements must shift)
 * Java's ArrayList grows by 1.5x instead of 2x, same idea.
 */
import java.util.Arrays;

public class DynamicArray {

    static class MyArrayList {
        private int[] data = new int[2];   // small starting capacity
        private int size = 0;              // number of elements actually stored

        void add(int value) {
            if (size == data.length) grow();     // full -> make room
            data[size] = value;
            size++;
        }

        int get(int index) {
            checkIndex(index);
            return data[index];
        }

        void set(int index, int value) {
            checkIndex(index);
            data[index] = value;
        }

        // Insert at index: shift everything from index one step right.
        void insert(int index, int value) {
            if (index < 0 || index > size) throw new IndexOutOfBoundsException("index " + index);
            if (size == data.length) grow();
            for (int i = size; i > index; i--) data[i] = data[i - 1];
            data[index] = value;
            size++;
        }

        // Remove at index: shift everything after index one step left.
        int removeAt(int index) {
            checkIndex(index);
            int removed = data[index];
            for (int i = index; i < size - 1; i++) data[i] = data[i + 1];
            size--;
            return removed;
        }

        int size() { return size; }

        private void grow() {
            int newCapacity = data.length * 2;
            System.out.println("  (grow " + data.length + " -> " + newCapacity + ")");
            data = Arrays.copyOf(data, newCapacity);   // O(n) copy
        }

        private void checkIndex(int index) {
            if (index < 0 || index >= size) throw new IndexOutOfBoundsException("index " + index);
        }

        @Override
        public String toString() {
            return Arrays.toString(Arrays.copyOf(data, size));
        }
    }

    public static void main(String[] args) {
        MyArrayList list = new MyArrayList();
        for (int i = 1; i <= 5; i++) list.add(i * 10);   // grows 2 -> 4 -> 8
        System.out.println(list);                         // [10, 20, 30, 40, 50]
        list.insert(1, 15);
        System.out.println(list);                         // [10, 15, 20, 30, 40, 50]
        System.out.println(list.removeAt(0));             // 10
        System.out.println(list + " size=" + list.size()); // [15, 20, 30, 40, 50] size=5
        try {
            list.get(9);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());   // Error: index 9
        }
    }
}
