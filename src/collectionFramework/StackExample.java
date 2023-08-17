package collectionFramework;

import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        // Create Stack of Integers
        Stack<Integer> stack = new Stack<>();

        // Push elements (add to stack)
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println("Stack: " + stack);

        // Peek element (top element without removing)
        System.out.println("Top element (peek): " + stack.peek());

        // Pop element (remove top element)
        System.out.println("Popped element: " + stack.pop());
        System.out.println("After pop: " + stack);

        // Search element
        System.out.println("Position of 20: " + stack.search(20)); // 1-based index

        // Check if empty
        System.out.println("Is stack empty? " + stack.isEmpty());

        // Iterate stack
        System.out.println("Iterating stack:");
        for (int num : stack) {
            System.out.println(num);
        }
    }
}
// Random comment 18918
// Random comment 4002
// Random comment 7664
// Random comment 22962
// Random change: 18747
// Random change: 19260
// Random change: 3420
