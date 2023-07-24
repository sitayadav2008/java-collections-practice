package collectionFramework;

import java.util.Hashtable;
import java.util.Map;

public class HashtableExample {
    public static void main(String[] args) {
        Hashtable<Integer, String> hashtable = new Hashtable<>();

        hashtable.put(1, "Apple");
        hashtable.put(2, "Banana");
        hashtable.put(3, "Cherry");
        hashtable.put(4, "Date");

        System.out.println("Hashtable (key-value pairs):");
        for (Map.Entry<Integer, String> entry : hashtable.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

        // Check if contains key or value
        System.out.println("\nContains key 2? " + hashtable.containsKey(2));
        System.out.println("Contains value 'Cherry'? " + hashtable.containsValue("Cherry"));

        // Remove a key
        hashtable.remove(3);
        System.out.println("\nAfter removing key 3:");
        hashtable.forEach((key, value) -> System.out.println(key + ": " + value));
    }
}
// Random comment 5404
// Random comment 21497
// Random comment 25047
// Random change: 12585
// Random change: 19689
// Random change: 3426
