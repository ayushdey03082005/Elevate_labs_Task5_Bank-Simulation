// Inherits from BankAccount — demonstrates single inheritance
public class SavingsAccount extends BankAccount {
    private double interestRate;
    private static final double DEFAULT_INTEREST_RATE = 4.0; // 4% per annum

    public SavingsAccount(String accountHolder) {
        this(accountHolder, 0.0, DEFAULT_INTEREST_RATE);
    }

    public SavingsAccount(String accountHolder, double initialDeposit) {
        this(accountHolder, initialDeposit, DEFAULT_INTEREST_RATE);
    }

    public SavingsAccount(String accountHolder, double initialDeposit, double interestRate) {
        super(accountHolder, initialDeposit);
        this.interestRate = interestRate;
    }

    // Apply annual interest
    public void applyInterest() {
        double interest = balance * (interestRate / 100);
        System.out.printf("  Applying %.1f%% interest: ₹%.2f%n", interestRate, interest);
        deposit(interest);
    }

    // Method overriding — SavingsAccount has no overdraft
    @Override
    public boolean withdraw(double amount) {
        if (balance - amount < 500) { // Minimum balance ₹500
            System.out.printf("  [ERROR] Savings account requires min balance ₹500. Available to withdraw: ₹%.2f%n",
                    Math.max(0, balance - 500));
            return false;
        }
        return super.withdraw(amount);
    }

    @Override
    public String getAccountType() { return "SAVINGS"; }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double rate) { this.interestRate = rate; }
}
