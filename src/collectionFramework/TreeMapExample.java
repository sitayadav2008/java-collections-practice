package collectionFramework;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {
    public static void main(String[] args) {
        TreeMap<Integer, String> treeMap = new TreeMap<>();

        treeMap.put(3, "Banana");
        treeMap.put(1, "Apple");
        treeMap.put(4, "Date");
        treeMap.put(2, "Cherry");

        System.out.println("TreeMap sorts keys in natural order:");
        for (Map.Entry<Integer, String> entry : treeMap.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

        // First and last entry
        System.out.println("\nFirst Entry: " + treeMap.firstEntry());
        System.out.println("Last Entry: " + treeMap.lastEntry());

        // HeadMap and TailMap examples
        System.out.println("\nHeadMap (keys less than 3): " + treeMap.headMap(3));
        System.out.println("TailMap (keys greater than or equal to 3): " + treeMap.tailMap(3));
    }
}
// Random comment 29007
// Random comment 17476
// Random comment 20799
// Random comment 13781
// Random change: 12827
// Random change: 4603
// Random change: 12974
