package banking;

public class Main {
    public static void main(String[] args) {
        // Object 1: Created using parameterized constructor
        BankAccount account1 = new BankAccount("ACC-101", "Marx Maina", "Savings", 15000.0);
        account1.deposit(5000.0);
        account1.withdraw(2500.0);
        account1.displayAccountInfo();

        // Object 2: Created using default constructor and setters
        BankAccount account2 = new BankAccount();
        account2.setAccountNumber("ACC-102");
        account2.setAccountHolder("Grace Wanjiku");
        account2.setAccountType("Current");
        account2.deposit(8000.0);
        account2.displayAccountInfo();

        // Testing validation rules
        try {
            account2.withdraw(20000.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation caught: " + e.getMessage());
        }

        try {
            account1.setAccountType("Fixed");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation caught: " + e.getMessage());
        }
    }
}
