package Classes;
class Students {
    String name;
    int marks;

    void display() {
        System.out.println(name + " got " + marks + " Marks");
    }
}

public class ClassObject {
    public static void main(String[] args) {

        Students std1 = new Students();
        std1.name = "Boyapati";
        std1.marks = 95;
        std1.display();

        Students std2 = new Students();
        std2.name = "Siri";
        std2.marks = 85;
        std2.display();
    }
}