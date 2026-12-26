package Collections;

import java.util.ArrayList;

public class RemoveDuplicatesByArrayList {

    public static void main(String[] args) {

        // Create an ArrayList
        ArrayList<Integer> list = new ArrayList<>();

        // Add elements
        list.add(10);
        list.add(20);
        list.add(10);
        list.add(30);
        list.add(20);
        list.add(40);

        // Create another ArrayList
        ArrayList<Integer> uniqueList = new ArrayList<>();

        // Iterate through the original list
        for (int i = 0; i < list.size(); i++) {

            // Get the current element
            int num = list.get(i);

            // Check if element is not already present
            if (!uniqueList.contains(num)) {

                // Add unique element
                uniqueList.add(num);
            }
        }

        // Print original list
        System.out.println("Original List: " + list);

        // Print unique list
        System.out.println("Unique List: " + uniqueList);
    }
}
