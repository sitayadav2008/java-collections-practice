package collectionFramework;

import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {
        // Create LinkedList of Integers
        LinkedList<Integer> numbers = new LinkedList<>();

        // Add elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.addFirst(5);   // add at beginning
        numbers.addLast(40);   // add at end

        System.out.println("LinkedList: " + numbers);

        // Access elements
        System.out.println("First element: " + numbers.getFirst());
        System.out.println("Last element: " + numbers.getLast());

        // Remove elements
        numbers.removeFirst();
        numbers.removeLast();
        System.out.println("After removing first & last: " + numbers);

        // Iterate using for-each loop
        System.out.println("Iterating LinkedList:");
        for (int num : numbers) {
            System.out.println(num);
        }
    }
}
// Random comment 19501
// Random change: 6952
