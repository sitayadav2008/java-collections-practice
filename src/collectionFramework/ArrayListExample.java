package collectionFramework;

import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        // ArrayList of String
        ArrayList<String> names = new ArrayList<>();

        // Add elements
        names.add("Sita");
        names.add("Sneha");
        names.add("Ravi");
        names.add("Aman");

        // Print list
        System.out.println("ArrayList: " + names);

        // Access element
        System.out.println("First element: " + names.get(0));

        // Update element
        names.set(1, "Priya");
        System.out.println("After update: " + names);

        // Remove element
        names.remove(2);
        System.out.println("After remove: " + names);

        // Iterate
        System.out.println("Iterating:");
        for (String name : names) {
            System.out.println(name);
        }
    }
}
// Random comment 13097
// Random comment 2302
// Random comment 30263
// Random change: 34
// Random change: 3145
