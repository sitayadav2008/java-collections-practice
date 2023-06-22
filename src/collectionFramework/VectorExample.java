package collectionFramework;

import java.util.Vector;

public class VectorExample {
    public static void main(String[] args) {
        // Create Vector of Strings
        Vector<String> vector = new Vector<>();

        // Add elements
        vector.add("Java");
        vector.add("Python");
        vector.add("C++");
        vector.add("JavaScript");

        System.out.println("Vector: " + vector);

        // Access element
        System.out.println("Element at index 2: " + vector.get(2));

        // Update element
        vector.set(1, "Kotlin");
        System.out.println("After update: " + vector);

        // Remove element
        vector.remove(0);
        System.out.println("After remove: " + vector);

        // Iterating using for-each loop
        System.out.println("Iterating Vector:");
        for (String lang : vector) {
            System.out.println(lang);
        }

        // Size and Capacity
        System.out.println("Size: " + vector.size());
        System.out.println("Capacity: " + vector.capacity());
    }
}
// Random comment 23198
// Random change: 1976
