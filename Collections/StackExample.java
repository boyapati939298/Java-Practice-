package Collections;

import java.util.*;

public class StackExample {
    public static void main(String[] args) {

        Stack<Integer> s = new Stack<>();

        // Add elements
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);

        System.out.println("Stack: " + s);

        // Delete element
        System.out.println("Deleted: " + s.pop());

        System.out.println("After deletion: " + s);

        // Add another element
        s.push(50);

        System.out.println("Final Stack: " + s);
    }
}

