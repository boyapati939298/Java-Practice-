package Collections;

import java.util.LinkedHashSet;

public class LinkedHashSetExample {
    public static void main(String[] args) {

        LinkedHashSet<String> products = new LinkedHashSet<>();

        products.add("Laptop");
        products.add("Mobile");
        products.add("Tablet");
        products.add("Laptop");

        System.out.println(products);
    }
}
