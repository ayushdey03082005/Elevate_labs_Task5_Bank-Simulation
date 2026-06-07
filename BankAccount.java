import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    protected double balance;
    private List<Transaction> transactionHistory;
    private static int accountCounter = 1000;

    // Constructor overloading — with initial deposit
    public BankAccount(String accountHolder) {
        this(accountHolder, 0.0);
    }

    public BankAccount(String accountHolder, double initialDeposit) {
        this.accountHolder = accountHolder;
        this.balance = 0.0;
        this.transactionHistory = new ArrayList<>();
        this.accountNumber = "ACC" + (++accountCounter);
        if (initialDeposit > 0) {
            deposit(initialDeposit);
        }
    }

    // Deposit method
    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("  [ERROR] Deposit amount must be positive.");
            return false;
        }
        balance += amount;
        transactionHistory.add(new Transaction("DEPOSIT", amount, balance));
        System.out.printf("  [SUCCESS] Deposited ₹%.2f | New Balance: ₹%.2f%n", amount, balance);
        return true;
    }

    // Withdraw method — overridden in subclasses
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("  [ERROR] Withdrawal amount must be positive.");
            return false;
        }
        if (amount > balance) {
            System.out.printf("  [ERROR] Insufficient funds. Available: ₹%.2f%n", balance);
            return false;
        }
        balance -= amount;
        transactionHistory.add(new Transaction("WITHDRAWAL", amount, balance));
        System.out.printf("  [SUCCESS] Withdrew ₹%.2f | New Balance: ₹%.2f%n", amount, balance);
        return true;
    }

    // Transfer to another account
    public boolean transfer(BankAccount target, double amount) {
        System.out.printf("  Transferring ₹%.2f to %s (%s)...%n",
                amount, target.getAccountHolder(), target.getAccountNumber());
        if (this.withdraw(amount)) {
            target.deposit(amount);
            transactionHistory.add(new Transaction("TRANSFER OUT", amount, balance));
            return true;
        }
        return false;
    }

    public void printStatement() {
        System.out.println("\n  ╔══════════════════════════════════════════════════════════════════╗");
        System.out.printf("  ║  ACCOUNT STATEMENT — %-44s║%n", accountHolder);
        System.out.printf("  ║  Account No: %-53s║%n", accountNumber);
        System.out.println("  ╠══════════════════════════════════════════════════════════════════╣");
        if (transactionHistory.isEmpty()) {
            System.out.println("  ║  No transactions found.                                          ║");
        } else {
            for (Transaction t : transactionHistory) {
                System.out.println(t);
            }
        }
        System.out.println("  ╠══════════════════════════════════════════════════════════════════╣");
        System.out.printf("  ║  Current Balance: ₹%-47.2f║%n", balance);
        System.out.println("  ╚══════════════════════════════════════════════════════════════════╝");
    }

    public String getAccountType() { return "SAVINGS"; }

    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public double getBalance() { return balance; }
    public List<Transaction> getTransactionHistory() { return transactionHistory; }

    @Override
    public String toString() {
        return String.format("  Account: %-10s | Holder: %-20s | Type: %-10s | Balance: ₹%.2f",
                accountNumber, accountHolder, getAccountType(), balance);
    }
}
