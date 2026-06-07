import java.util.Scanner;

public class BankApp {
    private static Scanner scanner = new Scanner(System.in);
    private static Bank bank = new Bank("ElevateLabs Bank");
    private static BankAccount currentAccount = null;

    public static void main(String[] args) {
        printBanner();
        boolean running = true;

        while (running) {
            if (currentAccount == null) {
                running = showMainMenu();
            } else {
                showAccountMenu();
            }
        }

        System.out.println("\n  Thank you for using " + bank.getBankName() + ". Goodbye!");
        scanner.close();
    }

    // ─── BANNERS ────────────────────────────────────────────────────────────

    static void printBanner() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════════╗");
        System.out.println("  ║        ELEVATELABS BANK SIMULATION           ║");
        System.out.println("  ║      Java OOP — Bank Account System          ║");
        System.out.println("  ╚══════════════════════════════════════════════╝");
        System.out.println();
    }

    static void printDivider() {
        System.out.println("  " + "─".repeat(50));
    }

    // ─── MAIN MENU ──────────────────────────────────────────────────────────

    static boolean showMainMenu() {
        System.out.println("\n  ╔══════════ MAIN MENU ══════════╗");
        System.out.println("  ║  1. Create Savings Account    ║");
        System.out.println("  ║  2. Create Current Account    ║");
        System.out.println("  ║  3. Login to Account          ║");
        System.out.println("  ║  4. View All Accounts         ║");
        System.out.println("  ║  5. Exit                      ║");
        System.out.println("  ╚═══════════════════════════════╝");
        System.out.print("  Choice: ");

        int choice = getIntInput();
        switch (choice) {
            case 1 -> createAccount("SAVINGS");
            case 2 -> createAccount("CURRENT");
            case 3 -> loginToAccount();
            case 4 -> bank.listAllAccounts();
            case 5 -> { return false; }
            default -> System.out.println("  [ERROR] Invalid option.");
        }
        return true;
    }

    static void createAccount(String type) {
        System.out.print("  Enter account holder name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) { System.out.println("  [ERROR] Name cannot be empty."); return; }

        System.out.print("  Enter initial deposit (₹): ");
        double deposit = getDoubleInput();

        if (type.equals("SAVINGS")) {
            bank.createSavingsAccount(name, deposit);
        } else {
            bank.createCurrentAccount(name, deposit);
        }
    }

    static void loginToAccount() {
        System.out.print("  Enter Account Number (e.g. ACC1001): ");
        String accNo = scanner.nextLine().trim().toUpperCase();
        BankAccount acc = bank.findAccount(accNo);
        if (acc == null) {
            System.out.println("  [ERROR] Account not found: " + accNo);
        } else {
            currentAccount = acc;
            System.out.printf("%n  Welcome, %s! [%s Account]%n",
                    acc.getAccountHolder(), acc.getAccountType());
        }
    }

    // ─── ACCOUNT MENU ───────────────────────────────────────────────────────

    static void showAccountMenu() {
        System.out.printf("%n  ╔══════ ACCOUNT MENU [%s] ══════╗%n", currentAccount.getAccountNumber());
        System.out.println("  ║  1. Check Balance              ║");
        System.out.println("  ║  2. Deposit                    ║");
        System.out.println("  ║  3. Withdraw                   ║");
        System.out.println("  ║  4. Transfer Funds             ║");
        System.out.println("  ║  5. View Statement             ║");
        if (currentAccount instanceof SavingsAccount) {
            System.out.println("  ║  6. Apply Interest             ║");
        }
        System.out.println("  ║  0. Logout                     ║");
        System.out.println("  ╚════════════════════════════════╝");
        System.out.print("  Choice: ");

        int choice = getIntInput();
        switch (choice) {
            case 1 -> checkBalance();
            case 2 -> depositFunds();
            case 3 -> withdrawFunds();
            case 4 -> transferFunds();
            case 5 -> currentAccount.printStatement();
            case 6 -> applyInterest();
            case 0 -> {
                System.out.println("  Logged out successfully.");
                currentAccount = null;
            }
            default -> System.out.println("  [ERROR] Invalid option.");
        }
    }

    static void checkBalance() {
        System.out.printf("%n  Account Holder : %s%n", currentAccount.getAccountHolder());
        System.out.printf("  Account Number : %s%n", currentAccount.getAccountNumber());
        System.out.printf("  Account Type   : %s%n", currentAccount.getAccountType());
        System.out.printf("  Balance        : ₹%.2f%n", currentAccount.getBalance());
        if (currentAccount instanceof CurrentAccount ca) {
            System.out.printf("  Overdraft Limit: ₹%.2f%n", ca.getOverdraftLimit());
        }
        if (currentAccount instanceof SavingsAccount sa) {
            System.out.printf("  Interest Rate  : %.1f%% p.a.%n", sa.getInterestRate());
        }
    }

    static void depositFunds() {
        System.out.print("  Enter amount to deposit (₹): ");
        double amount = getDoubleInput();
        currentAccount.deposit(amount);
    }

    static void withdrawFunds() {
        System.out.print("  Enter amount to withdraw (₹): ");
        double amount = getDoubleInput();
        currentAccount.withdraw(amount);
    }

    static void transferFunds() {
        System.out.print("  Enter destination account number: ");
        String targetNo = scanner.nextLine().trim().toUpperCase();
        BankAccount target = bank.findAccount(targetNo);
        if (target == null) {
            System.out.println("  [ERROR] Destination account not found.");
            return;
        }
        if (target.getAccountNumber().equals(currentAccount.getAccountNumber())) {
            System.out.println("  [ERROR] Cannot transfer to the same account.");
            return;
        }
        System.out.print("  Enter amount to transfer (₹): ");
        double amount = getDoubleInput();
        currentAccount.transfer(target, amount);
    }

    static void applyInterest() {
        if (currentAccount instanceof SavingsAccount sa) {
            sa.applyInterest();
        } else {
            System.out.println("  [ERROR] Interest only applies to Savings Accounts.");
        }
    }

    // ─── INPUT HELPERS ──────────────────────────────────────────────────────

    static int getIntInput() {
        try {
            int val = Integer.parseInt(scanner.nextLine().trim());
            return val;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static double getDoubleInput() {
        try {
            double val = Double.parseDouble(scanner.nextLine().trim());
            return val;
        } catch (NumberFormatException e) {
            System.out.println("  [ERROR] Invalid amount. Using 0.");
            return 0;
        }
    }
}
