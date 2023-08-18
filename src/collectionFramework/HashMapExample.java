import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    public static void main(String[] args) {
        // Creating a HashMap
        Map<Integer, String> map = new HashMap<>();
        
        // Adding key-value pairs
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Cherry");
        
        // Displaying the HashMap
        System.out.println("Original HashMap: " + map);
        
        // Accessing a value by key
        System.out.println("Value for key 2: " + map.get(2));
        
        // Removing a key-value pair
        map.remove(1);
        System.out.println("HashMap after removal of key 1: " + map);
        
        // Checking if a key exists
        System.out.println("Does key 3 exist? " + map.containsKey(3));
        
        // Checking if a value exists
        System.out.println("Does value 'Banana' exist? " + map.containsValue("Banana"));
        
        // Iterating over the HashMap
        System.out.println("Iterating over the HashMap:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
// Random comment 12150
// Random comment 2880
// Random change: 28451
// Random change: 12532
// Random change: 11803
// Random change: 32514
