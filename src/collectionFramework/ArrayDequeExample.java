package collectionFramework;

import java.util.ArrayDeque;

public class ArrayDequeExample {
    public static void main(String[] args) {
        // Create ArrayDeque of Strings
        ArrayDeque<String> deque = new ArrayDeque<>();

        // Add elements at both ends
        deque.add("A");
        deque.add("B");
        deque.addFirst("Start");
        deque.addLast("End");

        System.out.println("ArrayDeque: " + deque);

        // Peek elements
        System.out.println("First element: " + deque.peekFirst());
        System.out.println("Last element: " + deque.peekLast());

        // Remove elements
        deque.removeFirst();
        deque.removeLast();
        System.out.println("After removing first & last: " + deque);

        // Iterating deque
        System.out.println("Iterating ArrayDeque:");
        for (String s : deque) {
            System.out.println(s);
        }

        // Size
        System.out.println("Size: " + deque.size());
    }
}
// Random comment 31673
// Random comment 23380
// Random comment 2684
// Random change: 1769
// Random change: 9474
