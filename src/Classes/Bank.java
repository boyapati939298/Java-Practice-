package Classes;

public class Bank {
    int balance = 1000;

    void withdraw(int amount) throws java.lang.Exception {
        if (amount > balance) {
            throw new java.lang.Exception("Insufficient balance");
        }

        balance = balance - amount;
        System.out.println("Withdrawn: " + amount);
    }
}