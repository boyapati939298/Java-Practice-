package Collections;

import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        // Adding elements
        queue.add(10);
        queue.add(20);
        queue.add(30);

        System.out.println("Queue: " + queue);

        // See first element
        System.out.println("Front element: " + queue.peek());

        // Remove first element
        System.out.println("Removed: " + queue.poll());

        // Queue after removal
        System.out.println("Queue after poll: " + queue);
    }
}
