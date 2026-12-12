package Classes;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        Students std = new Students();

        System.out.print("Enter student name: ");
        std.name = s.nextLine();

        System.out.print("Enter marks: ");
        std.marks = s.nextInt();

        std.display();

        s.close();
    }
}