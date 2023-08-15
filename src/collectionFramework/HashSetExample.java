package collectionFramework;

import java.util.HashSet;

public class HashSetExample {
    public static void main(String[] args) {
        // Create HashSet of Strings
        HashSet<String> set = new HashSet<>();

        // Add elements
        set.add("Apple");
        set.add("Banana");
        set.add("Orange");
        set.add("Mango");
        set.add("Apple"); // duplicate (ignored)

        System.out.println("HashSet: " + set);

        // Check if element exists
        System.out.println("Contains Mango? " + set.contains("Mango"));
        System.out.println("Contains Grapes? " + set.contains("Grapes"));

        // Remove element
        set.remove("Banana");
        System.out.println("After removing Banana: " + set);

        // Iterate using for-each loop
        System.out.println("Iterating HashSet:");
        for (String fruit : set) {
            System.out.println(fruit);
        }

        // Size
        System.out.println("Size of HashSet: " + set.size());
    }
}

// Random comment 13556
// Random comment 23173
// Random comment 5489
// Random comment 14196
// Random comment 9164
// Random comment 5284
// Random change: 20754
// Random change: 9243
// Random change: 8809
// Random change: 24344
