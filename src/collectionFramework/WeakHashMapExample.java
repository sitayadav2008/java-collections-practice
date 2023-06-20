package collectionFramework;

import java.util.Map;
import java.util.WeakHashMap;

public class WeakHashMapExample {
    public static void main(String[] args) throws InterruptedException {
        Map<Integer, String> map = new WeakHashMap<>();

        Integer key1 = new Integer(1);
        Integer key2 = new Integer(2);

        map.put(key1, "Apple");
        map.put(key2, "Banana");

        System.out.println("Before nullifying keys: " + map);

        // Remove strong reference to key1
        key1 = null;

        // Request garbage collection
        System.gc();

        // Wait for a bit to let GC do its work
        Thread.sleep(1000);

        System.out.println("After GC and nullifying key1: " + map);
    }
}
// Random comment 23995
// Random comment 13665
// Random comment 21269
// Random change: 19393
// Random change: 5597
