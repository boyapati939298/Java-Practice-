package Classes;

public class Exception {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;

        try {
            int result = a / b;                 // risky code
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");   // the fix
        } finally {
            System.out.println("This always runs");
        }

        System.out.println("Program finished");   // now it runs
    }
}