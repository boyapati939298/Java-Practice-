package Collections;
import java.util.*;

public class StsckExample {
    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        // Adding elements
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack: " + stack);

        // See top element
        System.out.println("Top element: " + stack.peek());

        // Remove top element
        System.out.println("Removed: " + stack.pop());

        // Stack after removal
        System.out.println("Stack after pop: " + stack);
    }
}
