package Collections;

import java.util.*;
class EmpolyeeName {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter N Employees: ");
        int n = scan.nextInt();

        PriorityQueue<String> pq = new PriorityQueue<>();
        for(int i= 0 ; i < n; i++) {
            pq.offer(scan.next());
        }

        while(!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }
}