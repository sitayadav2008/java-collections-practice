package collectionFramework;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapExample {
    public static void main(String[] args) {
        ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<>();

        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Cherry");

        System.out.println("Initial ConcurrentHashMap:");
        map.forEach((key, value) -> System.out.println(key + ": " + value));

        // Simulate concurrent update
        map.putIfAbsent(4, "Date");
        System.out.println("\nAfter putIfAbsent (key 4):");
        map.forEach((key, value) -> System.out.println(key + ": " + value));

        // Remove an entry
        map.remove(2);
        System.out.println("\nAfter removing key 2:");
        map.forEach((key, value) -> System.out.println(key + ": " + value));
    }
}
// Random comment 30772
// Random comment 29707
// Random comment 5875
// Random comment 9850
// Random change: 21115
// Random change: 27467
