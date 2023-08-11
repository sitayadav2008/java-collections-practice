package collectionFramework;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapExample {
    public static void main(String[] args) {
        // Create a ConcurrentHashMap
        ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<>();

        // Adding key-value pairs
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Cherry");

        // Print map
        System.out.println("Map: " + map);

        // Add if absent
        map.putIfAbsent(4, "Date");
        System.out.println("Map after putIfAbsent: " + map);

        // Remove a key
        map.remove(2);
        System.out.println("Map after removal: " + map);
    }
}

// Random comment 17745
// Random change: 24876
// Random change: 29075
// Random change: 9252
