public class SavingsAccount_TB extends BankAccount_TB {

    // Minimum required balance after any withdrawal
    private static final double MIN_BALANCE = 50.0;

    public SavingsAccount_TB(String accountNumber, double initialBalance) {
        super(accountNumber, initialBalance);
        if (initialBalance < MIN_BALANCE) {
            throw new IllegalArgumentException("Initial balance for Savings must be at least $" + MIN_BALANCE);
        }
    }

    // Override to enforce $50 floor after withdrawal
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        double projected = balance - amount;
        if (projected < MIN_BALANCE) {
            throw new IllegalArgumentException(
                String.format("Withdrawal denied: Savings balance cannot fall below $%.2f (projected $%.2f).", MIN_BALANCE, projected)
            );
        }
        balance = projected;
        System.out.printf("Withdrew $%.2f; New savings balance: $%.2f%n", amount, balance);
    }
}
