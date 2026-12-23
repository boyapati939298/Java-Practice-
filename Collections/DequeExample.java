
package Collections;

import java.util.*;

public class DequeExample {
    public static void main(String[] args) {

        Deque<Integer> dq = new ArrayDeque<>();

        // Add elements
        dq.addFirst(10);
        dq.addLast(20);

        System.out.println("Deque: " + dq);

        // Offer elements
        System.out.println("Offer First: " + dq.offerFirst(5));
        System.out.println("Offer Last: " + dq.offerLast(30));

        System.out.println("After Offer: " + dq);

        // Delete elements
        System.out.println("Deleted First: " + dq.removeFirst());
        System.out.println("Deleted Last: " + dq.removeLast());

        System.out.println("Final Deque: " + dq);
    }
}
