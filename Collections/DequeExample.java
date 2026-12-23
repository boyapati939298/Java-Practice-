package Collections;

import java.util.*;

public class DequeExample {
    public static void main(String[] args) {

        Deque<Integer> dq = new ArrayDeque<>();

        // Add elements at both ends
        dq.addFirst(10);
        dq.addLast(20);
        dq.addFirst(5);
        dq.addLast(30);

        System.out.println("Deque: " + dq);

        // Delete from front
        System.out.println("Deleted First: " + dq.removeFirst());

        // Delete from rear
        System.out.println("Deleted Last: " + dq.removeLast());

        System.out.println("Final Deque: " + dq);
    }
}

