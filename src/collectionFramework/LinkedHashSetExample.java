package collectionFramework;

import java.util.LinkedHashSet;

public class LinkedHashSetExample {
    public static void main(String[] args) {
        // Create LinkedHashSet of Integers
        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        // Add elements
        set.add(100);
        set.add(50);
        set.add(150);
        set.add(75);
        set.add(100); // duplicate (ignored)

        // Print LinkedHashSet (insertion order is maintained)
        System.out.println("LinkedHashSet: " + set);

        // Check for an element
        System.out.println("Contains 75? " + set.contains(75));
        System.out.println("Contains 200? " + set.contains(200));

        // Remove an element
        set.remove(50);
        System.out.println("After removing 50: " + set);

        // Iterating elements
        System.out.println("Iterating LinkedHashSet:");
        for (int num : set) {
            System.out.println(num);
        }

        // Size
        System.out.println("Size: " + set.size());
    }
}
// Random comment 15705
// Random comment 2137
// Random change: 28031
// Random change: 19320
