# 05 - Linear Data Structures (Array, Linked List, Stack, Queue)

> "Linear" = elements are arranged one after another. Knowing **how they work inside**
> lets you pick the right one and explain its complexity in interviews.

## 1. At a glance

| Structure | Access i-th | Search | Insert/Delete at front | Insert/Delete at end | Insert/Delete in middle | Java class |
|-----------|-------------|--------|------------------------|----------------------|-------------------------|-----------|
| Array | O(1) | O(n) | O(n) | — (fixed size) | O(n) | `int[]` |
| Dynamic array | O(1) | O(n) | O(n) | O(1) amortized | O(n) | `ArrayList` |
| Singly linked list | O(n) | O(n) | O(1) | O(1) with tail | O(1) once you are there | — |
| Doubly linked list | O(n) | O(n) | O(1) | O(1) | O(1) given the node | `LinkedList` |
| Stack | top only | — | — | push/pop O(1) | — | `ArrayDeque` |
| Queue | front only | — | poll O(1) | offer O(1) | — | `ArrayDeque`, `LinkedList` |
| Deque | both ends | — | O(1) | O(1) | — | `ArrayDeque` |

## 2. Array vs dynamic array

- **Array**: fixed size, elements stored side by side in memory → `arr[i]` is O(1)
  (address = start + i × size).
- **Dynamic array (`ArrayList`)**: wraps an array; when full it creates a bigger one
  (Java: 1.5×) and copies. That copy is O(n), but it happens rarely, so `add` is
  **O(1) amortized**. See [DynamicArray.java](DynamicArray.java).

## 3. Linked list

```
Singly:   head → [10|•] → [20|•] → [30|null]
Doubly:   null ← [10] ⇄ [20] ⇄ [30] → null
```

- Nodes are scattered in memory; each stores the address of the next (and previous).
- **No random access**: reaching index i means walking i steps.
- **Cheap insert/delete** once you have the node: just change pointers.
- **Dummy (sentinel) nodes** remove the special cases for empty list, head and tail.

Code: [SinglyLinkedList](SinglyLinkedList.java) (add, remove, reverse) ·
[DoublyLinkedList](DoublyLinkedList.java) (O(1) unlink with dummy head/tail)

**Reverse a linked list** (asked everywhere):
```java
Node prev = null, curr = head;
while (curr != null) {
    Node next = curr.next;  // save
    curr.next = prev;       // flip
    prev = curr;            // move
    curr = next;
}
head = prev;
```

## 4. ArrayList vs LinkedList (interview favourite)

| | ArrayList | LinkedList |
|---|----------|-----------|
| Inside | dynamic array | doubly linked list |
| `get(i)` | O(1) | O(n) |
| add/remove at end | O(1) amortized | O(1) |
| add/remove at front | O(n) (shifting) | O(1) |
| Memory | compact | extra 2 pointers per node |
| CPU cache | friendly (contiguous) | poor (scattered) |
| **Use** | almost always | frequent add/remove at both ends (or just use `ArrayDeque`) |

## 5. Stack (LIFO) and Queue (FIFO)

```
Stack:  push → [ 3 ]  ← pop          Queue:  offer → [ 3 | 2 | 1 ] → poll
               [ 2 ]                          rear            front
               [ 1 ]
```

- Stack uses: undo/redo, back button, function call stack, balanced brackets, DFS,
  next-greater-element (monotonic stack).
- Queue uses: BFS, scheduling, buffering, producer-consumer.
- **Circular queue**: `rear = (front + size) % capacity` reuses freed space at the front.

Code: [StackImplementation](StackImplementation.java) (array + linked + balanced brackets) ·
[QueueImplementation](QueueImplementation.java) (circular array + Java Deque/PriorityQueue)

**In Java use `ArrayDeque`** for both stack and queue. `Stack` is an old synchronized class
(it extends `Vector`) and is slower.

| Need | Java code |
|------|-----------|
| Stack | `Deque<Integer> st = new ArrayDeque<>(); st.push(x); st.pop(); st.peek();` |
| Queue | `Queue<Integer> q = new ArrayDeque<>(); q.offer(x); q.poll(); q.peek();` |
| Deque | `offerFirst / offerLast / pollFirst / pollLast / peekFirst / peekLast` |
| Min-heap | `new PriorityQueue<>()` |
| Max-heap | `new PriorityQueue<>(Collections.reverseOrder())` |

`offer/poll/peek` return `false/null` on failure; `add/remove/element` throw exceptions.

## 6. Common mistakes

- Losing the rest of a linked list by changing `next` before saving it.
- Null pointer errors: always check `node != null` (and `node.next != null` for fast pointers).
- Using `Stack`/`Vector` in new code.
- Calling `pop()` on an empty `ArrayDeque` throws `NoSuchElementException`. Check `isEmpty()` first.
- `ArrayDeque` does not allow `null` elements.

## 7. Interview questions

1. **Why is ArrayList `add` O(1) if it sometimes copies?** Amortized analysis: doubling means n adds cause at most about 2n copies in total, so O(1) each on average.
2. **Implement a queue using two stacks.** Push into `in`. On poll, if `out` is empty, move everything from `in` to `out`, then pop `out`. Amortized O(1).
3. **Implement a stack using queues.** On push, add to the queue, then rotate the previous size elements behind it. Push O(n), pop O(1).
4. **Detect a cycle in a linked list.** Floyd's slow/fast pointers: if they meet, there is a cycle. O(1) space.
5. **Find the middle of a linked list in one pass.** Slow moves 1 step and fast moves 2. When fast reaches the end, slow is at the middle.
6. **Why does LRU cache use HashMap + doubly linked list?** The HashMap finds the node in O(1), and the DLL moves or removes it in O(1).

## 8. Practice

[06-Linked-List](../../01-DSA-Sheet/06-Linked-List/) · [07-Stacks-Queues](../../01-DSA-Sheet/07-Stacks-Queues/)

## 9. Quick revision

- Array: O(1) access, fixed size. ArrayList: grows ×1.5, add O(1) amortized.
- Linked list: O(1) insert/delete given a node, O(n) access. Reverse = save, flip, move.
- Stack LIFO, queue FIFO, both O(1). Use `ArrayDeque`.
- Circular queue uses `% capacity`.
- Slow/fast pointers: middle and cycle detection.
