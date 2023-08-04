package collectionFramework;

import java.util.EnumMap;

enum Fruit {
    APPLE, BANANA, CHERRY, DATE
}

public class EnumMapExample {
    public static void main(String[] args) {
        // Create an EnumMap with Fruit as key and String as value
        EnumMap<Fruit, String> map = new EnumMap<>(Fruit.class);

        // Put some key-value pairs
        map.put(Fruit.APPLE, "Red");
        map.put(Fruit.BANANA, "Yellow");
        map.put(Fruit.CHERRY, "Dark Red");

        // Print the EnumMap
        System.out.println("EnumMap: " + map);

        // Get a value
        System.out.println("Color of BANANA: " + map.get(Fruit.BANANA));

        // Remove a key
        map.remove(Fruit.CHERRY);
        System.out.println("After removing CHERRY: " + map);
    }
}

// Random comment 13589
// Random change: 20442
// Random change: 553
