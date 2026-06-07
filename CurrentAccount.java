// Demonstrates inheritance and method overriding
public class CurrentAccount extends BankAccount {
    private double overdraftLimit;
    private static final double DEFAULT_OVERDRAFT = 10000.0;

    public CurrentAccount(String accountHolder) {
        this(accountHolder, 0.0, DEFAULT_OVERDRAFT);
    }

    public CurrentAccount(String accountHolder, double initialDeposit) {
        this(accountHolder, initialDeposit, DEFAULT_OVERDRAFT);
    }

    public CurrentAccount(String accountHolder, double initialDeposit, double overdraftLimit) {
        super(accountHolder, initialDeposit);
        this.overdraftLimit = overdraftLimit;
    }

    // Method overriding — CurrentAccount allows overdraft
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("  [ERROR] Withdrawal amount must be positive.");
            return false;
        }
        if (amount > balance + overdraftLimit) {
            System.out.printf("  [ERROR] Exceeds overdraft limit. Max withdrawable: ₹%.2f%n",
                    balance + overdraftLimit);
            return false;
        }
        balance -= amount;
        String label = balance < 0 ? "OVERDRAFT" : "WITHDRAWAL";
        getTransactionHistory().add(new Transaction(label, amount, balance));
        System.out.printf("  [SUCCESS] Withdrew ₹%.2f | New Balance: ₹%.2f%s%n",
                amount, balance, balance < 0 ? " (OVERDRAFT)" : "");
        return true;
    }

    @Override
    public String getAccountType() { return "CURRENT"; }

    public double getOverdraftLimit() { return overdraftLimit; }
}
