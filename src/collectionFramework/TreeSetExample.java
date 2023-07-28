package collectionFramework;

import java.util.TreeSet;

public class TreeSetExample {
    public static void main(String[] args) {
        // Create TreeSet of Strings
        TreeSet<String> set = new TreeSet<>();

        // Add elements
        set.add("Banana");
        set.add("Apple");
        set.add("Mango");
        set.add("Orange");
        set.add("Apple"); // duplicate (ignored)

        // Print TreeSet (sorted order)
        System.out.println("TreeSet: " + set);

        // First and Last element
        System.out.println("First element: " + set.first());
        System.out.println("Last element: " + set.last());

        // Higher and Lower
        System.out.println("Element higher than 'Banana': " + set.higher("Banana"));
        System.out.println("Element lower than 'Mango': " + set.lower("Mango"));

        // Remove element
        set.remove("Orange");
        System.out.println("After removing Orange: " + set);

        // Iterating TreeSet
        System.out.println("Iterating TreeSet:");
        for (String fruit : set) {
            System.out.println(fruit);
        }

        // Size
        System.out.println("Size: " + set.size());
    }
}

// Random comment 864
// Random comment 12212
// Random comment 22028
// Random comment 31123
// Random change: 10219
// Random change: 28614
// Random change: 15739
// Random change: 14301
