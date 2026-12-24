package Collections;
import java.util.*;

public class BookStore {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Create an ArrayList to store the book orders
        List bookOrders = new ArrayList();
        
        // Read input for the number of books ordered
        int booksOrdered = scan.nextInt();
        
        // Add books and their quantities to the order list
        for (int i = 0; i < booksOrdered; i++) {
            String bookName = scan.next();
            int quantity = scan.nextInt();
            bookOrders.add(bookName + " - Quantity " + quantity);
        }
        // Read input for updates or removals
        int updates = scan.nextInt();
        for (int i = 0; i < updates; i++) {
            String bookName = scan.next();
            String actionOrQty = scan.next();

            if (actionOrQty.equals("remove")) {
                bookOrders.removeIf(order -> order.toString().startsWith(bookName + " - "));
            } else {
                for (int j = 0; j < bookOrders.size(); j++) {
                    if (bookOrders.get(j).toString().startsWith(bookName + " - ")) {
                        bookOrders.set(j, bookName + " - Quantity " + actionOrQty);
                        break;
                    }
                }
            }
        }
        // Print the final order summary
        System.out.println(String.join(", ", bookOrders));
    }
}

/*Sample Input

3
HarryPotter 2
TheHobbit 1
TheAlchemist 3
2
HarryPotter 4
TheHobbit remove


Sample Output

HarryPotter - Quantity 4, TheAlchemist - Quantity 3*/
