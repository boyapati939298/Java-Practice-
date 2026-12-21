package Collections;

import java.util.HashSet;

public class HashSetExample {
    public static void main(String[] args) {

        HashSet<Integer> employeeIds = new HashSet<>();

        employeeIds.add(101);
        employeeIds.add(102);
        employeeIds.add(103);
        employeeIds.add(101);

        System.out.println(employeeIds);
    }
}
