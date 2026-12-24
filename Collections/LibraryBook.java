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
            String title = scan.next();
            if (!store.contains(title)) {
                store.add(title);
            }
        }

        // Read input for the number of books returned
        int returnBooks = scan.nextInt();

        // Remove returned books from the borrowed list
        for (int i = 0; i < returnBooks; i++) {
            String title = scan.next();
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