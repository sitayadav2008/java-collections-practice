package collectionFramework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsUtilityExample {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(3);
        numbers.add(1);
        numbers.add(4);
        numbers.add(2);

        System.out.println("Original List: " + numbers);

        // Sorting the list
        Collections.sort(numbers);
        System.out.println("Sorted List: " + numbers);

        // Finding the maximum and minimum elements
        System.out.println("Max Element: " + Collections.max(numbers));
        System.out.println("Min Element: " + Collections.min(numbers));

        // Reversing the list
        Collections.reverse(numbers);
        System.out.println("Reversed List: " + numbers);

        // Shuffling the list
        Collections.shuffle(numbers);
        System.out.println("Shuffled List: " + numbers);
    }
}
// Random comment 5214
// Random comment 31191
// Commit for 2023-08-21 : 7928
// Commit for 2023-08-21 : 14464
// Random change: 18157
// Random change: 31728
