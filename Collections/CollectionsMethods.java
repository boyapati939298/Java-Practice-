package Collections;

import java.util.*;

public class CollectionsMethods {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(50);
        list.add(20);
        list.add(40);
        list.add(10);
        list.add(30);
        list.add(20);

        System.out.println("Original List: " + list);

        // 1. Sort in ascending order
        Collections.sort(list);
        System.out.println("Sort: " + list);

        // 2. Sort in descending order
        Collections.sort(list, Collections.reverseOrder());
        System.out.println("Reverse Order Sort: " + list);

        // 3. Reverse the list
        Collections.reverse(list);
        System.out.println("Reverse: " + list);

        // 4. Shuffle the list
        Collections.shuffle(list);
        System.out.println("Shuffle: " + list);

        // 5. Find minimum element
        System.out.println("Minimum: " + Collections.min(list));

        // 6. Find maximum element
        System.out.println("Maximum: " + Collections.max(list));

        // 7. Swap two elements
        Collections.swap(list, 0, 2);
        System.out.println("Swap: " + list);

        // 8. Find frequency of an element
        System.out.println("Frequency of 20: " +
                Collections.frequency(list, 20));

        // 9. Replace all occurrences
        Collections.replaceAll(list, 20, 100);
        System.out.println("Replace All: " + list);

        // 10. Fill all elements with same value
        Collections.fill(list, 5);
        System.out.println("Fill: " + list);

        // 11. Copy one list into another
        ArrayList<Integer> source = new ArrayList<>(
                Arrays.asList(1, 2, 3, 4, 5));

        ArrayList<Integer> destination = new ArrayList<>(
                Arrays.asList(0, 0, 0, 0, 0));

        Collections.copy(destination, source);
        System.out.println("Copy: " + destination);

        // 12. Rotate elements
        Collections.rotate(source, 2);
        System.out.println("Rotate: " + source);

        // 13. Disjoint - checks whether lists have no common elements
        ArrayList<Integer> a = new ArrayList<>(
                Arrays.asList(1, 2, 3));

        ArrayList<Integer> b = new ArrayList<>(
                Arrays.asList(4, 5, 6));

        System.out.println("Disjoint: " +
                Collections.disjoint(a, b));

        // 14. Binary Search (list must be sorted)
        ArrayList<Integer> numbers = new ArrayList<>(
                Arrays.asList(10, 20, 30, 40, 50));

        System.out.println("Binary Search for 30: " +
                Collections.binarySearch(numbers, 30));

        // 15. Reverse Order Comparator
        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println("Descending: " + numbers);
    }
}
