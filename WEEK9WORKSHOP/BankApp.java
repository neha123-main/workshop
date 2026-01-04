package WEEK9WORKSHOP;


/**
 * Write a description of class B here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankApp {
    public static void main(String[] args) {

        // Savings Account object
        SavingsAccount sa = new SavingsAccount(101, "Ram", 5000, 5);
        sa.deposit(2000);
        sa.addInterest();
        System.out.println("Savings Balance: " + sa.getBalance());

        System.out.println("--------------------------------");

        // Current Account object
        CurrentAccount ca = new CurrentAccount(201, "Sita", 3000, 2000);
        ca.deposit(1000);
        ca.withdraw(5000);
        System.out.println("Current Balance: " + ca.getBalance());
    }
}
