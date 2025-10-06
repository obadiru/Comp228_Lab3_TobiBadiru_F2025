

public class BankAccount_TB {

    private final String accountNumber;
    protected double balance;

    // Constructor with validation of parameterized inputs
    public BankAccount_TB(String accountNumber, double initialBalance) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("accountNumber must be non-empty.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber.trim();
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
        System.out.printf("Deposited $%.2f; New balance: $%.2f%n", amount, balance);
    }

    // Base withdraw: allow if enough funds (no $50 floor here)
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds for withdrawal.");
        }
        balance -= amount;
        System.out.printf("Withdrew $%.2f; New balance: $%.2f%n", amount, balance);
    }

    @Override
    public String toString() {
        return "BankAccount_TB{accountNumber='" + accountNumber + "', balance=$" + String.format("%.2f", balance) + "}";
    }
}
