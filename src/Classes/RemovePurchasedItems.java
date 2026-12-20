package Classes;

import java.util.*;

public class RemovePurchasedItems {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        List<String> items = new ArrayList<>();

        int n  = scan.nextInt();
        System.out.println("Enter your items to the cart to Store: ");

        for (int i = 0;i<n;i++) {
            items.add(scan.next());
        }

        int purchasedCount = scan.nextInt();
        for (int i = 0;i<purchasedCount;i++) {
            String purchasedItem = scan.next();
            items.remove(purchasedItem);
        }

        System.out.println(String.join(", ", items));

        scan.close();
    }
}