package Classes;

public class WithoutException {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;

        int result = a / b;   // problem: divide by zero
        System.out.println("Result: " + result);
        System.out.println("Program finished");   // never runs
    }
}
