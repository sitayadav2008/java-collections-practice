package collectionFramework;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapExample {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> linkedMap = new LinkedHashMap<>();

        linkedMap.put(1, "Apple");
        linkedMap.put(2, "Banana");
        linkedMap.put(3, "Cherry");
        linkedMap.put(4, "Date");

        System.out.println("LinkedHashMap maintains insertion order:");
        for (Map.Entry<Integer, String> entry : linkedMap.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

        // Check if map contains a key or value
        System.out.println("\nContains key 2? " + linkedMap.containsKey(2));
        System.out.println("Contains value 'Cherry'? " + linkedMap.containsValue("Cherry"));

        // Remove a key
        linkedMap.remove(3);
        System.out.println("\nAfter removing key 3:");
        linkedMap.forEach((key, value) -> System.out.println(key + ": " + value));
    }
}

// Random comment 23311
// Random change: 9349
// Random change: 24891
// Random change: 5462
// Random change: 3262
// Random change: 28124
