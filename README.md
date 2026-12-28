# CENG 201 – Lab 5: Queue (FIFO)

## Student Information

- **Name:** SAFİYE ZEYNEP DEMİRYÜLEK
- **Student ID:** 240440010
- **Date:** 16/11/2026

## Project Structure

```text
CENG201_LAB5/
├── README.md
├── .gitignore
├── Exercise1/
│   ├── Queue.java
│   └── QueueUsingArrayDemo.java
├── Exercise2/
│   ├── Node.java
│   ├── Queue.java
│   ├── Bank.java
│   └── BankDemo.java
└── Exercise3/
    ├── Stack.java
    ├── Queue.java
    └── PalindromeDemo.java
```

> Each exercise is compiled separately because Exercises 1, 2, and 3 intentionally contain classes named `Queue` in separate folders.

## Exercise 1 – Generic Array Queue

The generic `Queue<T>` follows FIFO (First In, First Out). It stores elements in an array and tracks `front`, `rear`, and `count`. The implementation is a **linear** queue: dequeue advances `front`, but the freed positions at the beginning are not reused.

### Compile and run

```bash
cd Exercise1
javac Queue.java QueueUsingArrayDemo.java
java QueueUsingArrayDemo
```

### Expected output

```text
Original queue: [Ali, Ayse, Mehmet, Zeynep, Can, Deniz, Ece, Mert, Elif, Burak]
Queue size: 10
First student: Ali
Dequeued: Ali
Dequeued: Ayse
Dequeued: Mehmet
Remaining queue: [Zeynep, Can, Deniz, Ece, Mert, Elif, Burak]
Remaining size: 7
```

### Linear queue limitation and circular queue solution

After filling a capacity-10 linear queue, `rear` equals index 9. Removing three elements moves `front` to index 3, but `rear` remains 9. A further enqueue is rejected because the linear implementation has reached the physical end of the array, even though indices 0–2 are free. A circular queue reuses those positions by advancing indices with modulo arithmetic: `rear = (rear + 1) % capacity`.

## Exercise 2 – Bank Waiting Line

The bank uses a singly linked-list queue. Three tellers are represented by a `String[3]`; `null` means available. Customers who cannot be assigned immediately join the FIFO waiting queue. When a transaction finishes, the next waiting customer is assigned to that teller.

### Compile and run

```bash
cd Exercise2
javac Node.java Queue.java Bank.java BankDemo.java
java BankDemo
```

### Expected output

```text
Ali arrives.
Ali is assigned to teller 1.
Ayse arrives.
Ayse is assigned to teller 2.
Mehmet arrives.
Mehmet is assigned to teller 3.
Zeynep arrives.
Zeynep joins the waiting queue.
Can arrives.
Can joins the waiting queue.
----- Bank Status -----
Teller 1: Ali
Teller 2: Ayse
Teller 3: Mehmet
Waiting queue: Zeynep -> Can
Waiting count: 2

Ayse completes the transaction at teller 2.
Zeynep is assigned to teller 2.
----- Bank Status -----
Teller 1: Ali
Teller 2: Zeynep
Teller 3: Mehmet
Waiting queue: Can
Waiting count: 1

Ali completes the transaction at teller 1.
Can is assigned to teller 1.
----- Bank Status -----
Teller 1: Can
Teller 2: Zeynep
Teller 3: Mehmet
Waiting queue: None
Waiting count: 0
```

The linked queue's `dequeue()` sets `rear = null` when removing the final node. This prevents `rear` from pointing to a node after the queue becomes empty.

## Exercise 3 – Palindrome Checker

This exercise uses a custom `char[]` stack and a custom circular `char[]` queue. It does not use Java's built-in `Stack`, `Queue`, or `LinkedList`. Each input character is pushed and enqueued; comparing stack pops with queue dequeues checks the word against its reverse.

### Compile and run

```bash
cd Exercise3
javac Stack.java Queue.java PalindromeDemo.java
java PalindromeDemo
```

### Example runs

```text
Enter a word: HELLO
HELLO is not a palindrome.
```

```text
Enter a word: RADAR
RADAR is a palindrome.
```

The comparison is case-sensitive and includes spaces and punctuation exactly as entered.

## Queue Implementations – Comparison

| Feature | Linear Array Queue | Circular Array Queue |
|---|---|---|
| Storage | Fixed-size array | Fixed-size array |
| Index movement | Moves forward only | Wraps with modulo |
| Reuses dequeued slots | No | Yes |
| Full condition | `rear == capacity - 1` in this implementation | `count == capacity` |
| Enqueue/dequeue | O(1) | O(1) |

| Feature | Array Queue | Linked List Queue |
|---|---|---|
| Capacity | Fixed | Dynamic (until memory is exhausted) |
| Memory | Contiguous array | Nodes allocated individually |
| Enqueue | O(1) | O(1) with rear pointer |
| Dequeue | O(1) | O(1) with front pointer |
| Extra per-element memory | No node pointer | One link reference per node |

## Complexity Analysis

| Operation | Array Queue | Linked List Queue | Circular Queue |
|---|---:|---:|---:|
| Enqueue | O(1) | O(1) | O(1) |
| Dequeue | O(1) | O(1) | O(1) |
| Peek/front access | O(1) | O(1) | O(1) |
| Search | O(n) | O(n) | O(n) |
| Storage | O(n) | O(n) | O(n) |

## Important Implementation Details

1. Queue order is FIFO: the first inserted element is removed first.
2. The array queue checks for overflow before enqueue and underflow before dequeue/peek.
3. The linked queue resets both `front` and `rear` when its last node is removed.
4. The circular queue advances both indices using `% items.length`.
5. The palindrome checker compares characters in reverse order using the custom stack and queue.

## Git and GitHub Submission

Run these commands from the `CENG201_LAB5` project root:

```bash
git init
git checkout -b lab5-queue

git add Exercise1
git commit -m "feat: implement generic array queue"

git add Exercise2
git commit -m "feat: implement linked queue bank simulation"

git add Exercise3
git commit -m "feat: implement palindrome checker with stack and circular queue"

git add README.md .gitignore
git commit -m "docs: add lab 5 documentation"

git remote add origin https://github.com/zeynepdemiryyy/CENG201_LAB5.git
git push -u origin lab5-queue
```

## Common Grading Pitfalls

1. **Demo class/file mismatch:** the public class must be `QueueUsingArrayDemo` in `QueueUsingArrayDemo.java`.
2. **Linked queue rear pointer:** after dequeuing the final node, set `rear = null` as well as advancing `front`.
3. **Circular queue modulo arithmetic:** update indices with `(rear + 1) % capacity` and `(front + 1) % capacity` to wrap around correctly.
