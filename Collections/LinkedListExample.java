package Collections;

import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {

        LinkedList<String> stations = new LinkedList<>();

        stations.add("Bangalore");
        stations.add("Chennai");
        stations.add("Hyderabad");
        stations.add("Mumbai");

        stations.addFirst("Mysore");
        stations.addLast("Delhi");

        System.out.println(stations);
    }
}