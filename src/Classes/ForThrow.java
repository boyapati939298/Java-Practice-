package Classes;

public class ForThrow {
    public static void main(String[] args) {

        Bank b = new Bank();

        try {
            b.withdraw(500);
            b.withdraw(2000);
        }
        catch (java.lang.Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Program finished");
    }
}