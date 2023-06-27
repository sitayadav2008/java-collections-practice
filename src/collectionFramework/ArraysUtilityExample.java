package collectionFramework;

import java.util.Arrays;

public class ArraysUtilityExample {
    public static void main(String[] args) {
        int[] numbers = {4, 2, 7, 1, 3};

        System.out.println("Original Array: " + Arrays.toString(numbers));

        // Sort the array
        Arrays.sort(numbers);
        System.out.println("Sorted Array: " + Arrays.toString(numbers));

        // Search for an element (binary search requires sorted array)
        int index = Arrays.binarySearch(numbers, 3);
        System.out.println("Index of element 3: " + index);

        // Fill array with a single value
        int[] filledArray = new int[5];
        Arrays.fill(filledArray, 9);
        System.out.println("Filled Array: " + Arrays.toString(filledArray));

        // Copy array
        int[] copiedArray = Arrays.copyOf(numbers, numbers.length);
        System.out.println("Copied Array: " + Arrays.toString(copiedArray));
    }
}
// Random comment 20337
// Random comment 20388
// Random comment 12301
// Random change: 26231
