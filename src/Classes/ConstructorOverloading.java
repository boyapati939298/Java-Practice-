package Classes;

class StudentOverload  {
    String name;
    int marks;

    // constructor 1: no parameters
    StudentOverload () {
        name = "Unknown";
        marks = 0;
    }

    // constructor 2: with parameters
    StudentOverload (String n, int m) {
        name = n;
        marks = m;
    }

    void showDetails() {
        System.out.println(name + " got " + marks + " marks");
    }
}

public class ConstructorOverloading {
    public static void main(String[] args) {
        StudentOverload  s1 = new StudentOverload ();             // calls constructor 1
        StudentOverload  s2 = new StudentOverload ("Ravi", 80);   // calls constructor 2

        s1.showDetails();   // Unknown got 0 marks
        s2.showDetails();   // Ravi got 80 marks
    }
}