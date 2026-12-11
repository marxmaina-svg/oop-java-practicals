package banking;

public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // Default constructor
    public BankAccount() {
        this.accountNumber = "1000";
        this.accountHolder = "Marx Maina";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    // Parameterized constructor
    public BankAccount(String accountNumber, String accountHolder, String accountType, double balance) {
        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);
        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.balance = balance;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // Setters with validation
    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty");
        }
        this.accountNumber = accountNumber.trim();
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty");
        }
        this.accountHolder = accountHolder.trim();
    }

    public void setAccountType(String accountType) {
        if (!"Savings".equalsIgnoreCase(accountType) && !"Current".equalsIgnoreCase(accountType)) {
            throw new IllegalArgumentException("Invalid account type: must be Savings or Current");
        }
        this.accountType = accountType.substring(0, 1).toUpperCase() + accountType.substring(1).toLowerCase();
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        this.balance += amount;
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if (amount > this.balance) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        this.balance -= amount;
    }

    // Display account summary
    public void displayAccountInfo() {
        System.out.printf("Account: %s | Holder: %s | Type: %s | Balance: %.2f%n",
                accountNumber, accountHolder, accountType, balance);
    }
}
