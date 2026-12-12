package Classes;
import java.util.Scanner;

class Students {
    String name;
    int marks;

    void showDetails() {
        System.out.println(name + " got " + marks + " Marks");
    }
}

public class Main {
    public static void main(String args[]) {

        Scanner s = new Scanner(System.in);
        Students std = new Students();

        System.out.print("Enter name Student: ");
        std.name = s.nextLine();

        System.out.print("Enter Marks: ");
        std.marks = s.nextInt();

        std.showDetails();

        s.close();
    }
}