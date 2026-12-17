# Lab 7: Recursive Algorithms and Sorting Algorithms

**Name:** Fatma Kübra Sağlam  
**Student ID:** 250444023

---

## Exercise 1 - Questions

### 1. What would happen if we placed `queue2.enqueue(value)` before the recursive call?
The elements would be inserted into `queue2` in their **original order** (`10 -> 20 -> 30 -> 40 -> 50`) instead of reversed order. Each value would be enqueued immediately upon being dequeued from `queue1` before the recursion reaches the base case, rather than during the call stack unwinding phase.

### 2. What is the time complexity?
**$O(n)$**, where $n$ is the number of elements in `queue1`. Each element is dequeued once in $O(1)$ time, triggers one recursive call, and is enqueued into `queue2` once in $O(1)$ time, resulting in linear time complexity. (Space complexity is also $O(n)$ due to the recursion stack and `queue2`.)

---

## Exercise 2 - Part D: Time Complexity Analysis

| Data Structure / Algorithm | Operation | Best Case | Worst Case |
| :--- | :--- | :---: | :---: |
| Queue | Enqueue (with rear) | $O(1)$ | $O(1)$ |
| Queue | Dequeue | $O(1)$ | $O(1)$ |
| Doubly Linked List | Insert at end (with tail) | $O(1)$ | $O(1)$ |
| Doubly Linked List | Search by ID | $O(1)$ | $O(n)$ |
| Doubly Linked List | Delete by ID | $O(1)$ | $O(n)$ |
| Selection Sort | Sorting | $O(n^2)$ | $O(n^2)$ |
| Insertion Sort | Sorting | $O(n)$ | $O(n^2)$ |

### Why do the sorting algorithms have different complexities?
- **Selection Sort:** **$O(n^2)$ in all cases.** Even when the list is already sorted, Selection Sort has no early-exit mechanism; it always scans the entire remaining unsorted part of the list on each pass to confirm the minimum element.
- **Insertion Sort:** **Best case: $O(n)$.** When the list is already sorted in ascending order, each element is compared only once with its previous node, the inner loop stops immediately without shifting any data, and the entire list is traversed only once. (In the worst case—reverse order—each element must move past all preceding nodes, resulting in $O(n^2)$.)