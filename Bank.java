import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String bankName;
    private List<BankAccount> accounts;

    public Bank(String bankName) {
        this.bankName = bankName;
        this.accounts = new ArrayList<>();
    }

    public BankAccount createSavingsAccount(String holder, double initialDeposit) {
        SavingsAccount acc = new SavingsAccount(holder, initialDeposit);
        accounts.add(acc);
        System.out.printf("  [CREATED] Savings Account for %s | Acc No: %s%n",
                holder, acc.getAccountNumber());
        return acc;
    }

    public BankAccount createCurrentAccount(String holder, double initialDeposit) {
        CurrentAccount acc = new CurrentAccount(holder, initialDeposit);
        accounts.add(acc);
        System.out.printf("  [CREATED] Current Account for %s | Acc No: %s%n",
                holder, acc.getAccountNumber());
        return acc;
    }

    public BankAccount findAccount(String accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equalsIgnoreCase(accountNumber)) {
                return acc;
            }
        }
        return null;
    }

    public void listAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("  No accounts found.");
            return;
        }
        System.out.println("\n  All Accounts in " + bankName + ":");
        System.out.println("  " + "─".repeat(75));
        for (BankAccount acc : accounts) {
            System.out.println(acc);
        }
        System.out.println("  " + "─".repeat(75));
    }

    public String getBankName() { return bankName; }
    public List<BankAccount> getAccounts() { return accounts; }
}
