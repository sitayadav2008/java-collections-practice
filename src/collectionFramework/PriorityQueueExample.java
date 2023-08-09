package collectionFramework;

import java.util.PriorityQueue;

public class PriorityQueueExample {
    public static void main(String[] args) {
        // Create PriorityQueue of Integers (min-heap by default)
        PriorityQueue<Integer> queue = new PriorityQueue<>();

        // Add elements
        queue.add(50);
        queue.add(10);
        queue.add(30);
        queue.add(20);
        queue.add(40);

        // Print PriorityQueue (order not guaranteed)
        System.out.println("PriorityQueue: " + queue);

        // Peek (smallest element - head)
        System.out.println("Peek element: " + queue.peek());

        // Poll elements (removes head one by one in sorted order)
        System.out.println("Polling elements:");
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }

        // After poll, queue is empty
        System.out.println("Is queue empty? " + queue.isEmpty());
    }
}
s// Random comment 30113
// Random comment 32683
// Random change: 2801
// Random change: 1551
// Random change: 14993
// Random change: 2506
