package Classes;

class Student {
    String name;
    int marks;

    // constructor: same name as the class, no return type
    Student(String n, int m) {
        name = n;
        marks = m;
    }

    void showDetails() {
        System.out.println(name + " got " + marks + " marks");
    }
}

public class Constructor {
    public static void main(String[] args) {
        // one line each, values set at creation
        Student s1 = new Student("Ravi", 80);
        Student s2 = new Student("Sita", 90);

        s1.showDetails();   // Ravi got 80 marks
        s2.showDetails();   // Sita got 90 marks
    }
}


//Without constructor:           With constructor:
//Student s1 = new Student();    Student s1 = new Student("Ravi", 80);
//s1.name = "Ravi";
//s1.marks = 80;