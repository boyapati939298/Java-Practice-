package Collections;
import java.util.*;

public class LibraryBook {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Create an ArrayList to store borrowed books
        List<String> store = new ArrayList<>();

        // Read input for the number of books borrowed
        int books = scan.nextInt();

        // Add books to the borrowed list, prevent duplicates
        for (int i = 0; i < books; i++) {
            //scan the next input
            String title = scan.next();
            //store.contains() checks if the specified element is present in this list
            if (!store.contains(title)) {
                //store.add() adds the specified element to the end of this list
                store.add(title);
            }
        }

        // Read input for the number of books returned
        int returnBooks = scan.nextInt();

        // Remove returned books from the borrowed list
        for (int i = 0; i < returnBooks; i++) {
            //scan the next input
            String title = scan.next();
            //store.remove() removes the first occurrence of the specified element from this list, if it is present.
            store.remove(title);
        }

        // Print the current list of borrowed books
        System.out.println(String.join(", ", store));
    }
}
/*Sample Input

3
TheGreatGatsby
1984
ToKillAMockingbird
1
1984
Sample Output

TheGreatGatsby, ToKillAMockingbird */