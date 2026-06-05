package bank;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class representing a generic bank account.
 * Demonstrates abstraction, encapsulation, and common inheritance patterns.
 */
public abstract class BankAccount {
    private final String accountNumber;
    private final String accountHolder;
    private double balance;
    private final List<Transaction> transactions;

    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
        
        // Log the account creation as a transaction
        addTransaction(new Transaction("Account Open", initialBalance, initialBalance, "Success", "Initial deposit"));
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public List<Transaction> getTransactions() {
        return new ArrayList<>(transactions); // Return copy to prevent external mutation
    }

    public void addTransaction(Transaction tx) {
        transactions.add(tx);
    }

    /**
     * Deposits a positive amount into the bank account.
     * @param amount the sum to deposit
     * @return true if successful, false otherwise
     */
    public boolean deposit(double amount) {
        if (amount <= 0) {
            addTransaction(new Transaction("Deposit", amount, balance, "Failed", "Deposit amount must be positive"));
            return false;
        }
        balance += amount;
        addTransaction(new Transaction("Deposit", amount, balance, "Success", "Cash deposit"));
        return true;
    }

    /**
     * Standard withdrawal calling the overloaded polymorphic implementation.
     */
    public boolean withdraw(double amount) {
        return withdraw(amount, "Withdrawal", "Cash withdrawal");
    }

    /**
     * Abstract method to be overridden by specific types of accounts.
     * Enforces polymorphism and method overriding.
     * @param amount the sum to withdraw
     * @param type custom transaction type description
     * @param notes custom notes for log output
     * @return true if withdrawal was successful, false otherwise
     */
    public abstract boolean withdraw(double amount, String type, String notes);

    /**
     * Formats and prints the account details. Subclasses should override this
     * to show specific properties.
     */
    public void displayDetails() {
        System.out.printf("  %-18s: %s\n", "Account Number", accountNumber);
        System.out.printf("  %-18s: %s\n", "Account Holder", accountHolder);
        System.out.printf("  %-18s: $%,.2f\n", "Current Balance", balance);
    }

    /**
     * Prints a beautiful, formatted transaction statement/history.
     */
    public void printStatement() {
        System.out.println("\n==================================================================================================");
        System.out.printf("                       STATEMENT FOR ACCOUNT: %s (%s)\n", accountNumber, accountHolder);
        System.out.println("==================================================================================================");
        System.out.printf("%-20s | %-18s | %-12s | %-12s | %-8s | %s\n", 
                          "Date & Time", "Transaction Type", "Amount", "Post Balance", "Status", "Notes");
        System.out.println("--------------------------------------------------------------------------------------------------");
        
        for (Transaction tx : transactions) {
            String colorCode = "";
            String resetCode = "";
            
            // Apply simple CLI colors if the system environment supports it
            if (tx.getStatus().equals("Success")) {
                if (tx.getType().contains("Deposit") || tx.getType().contains("Interest") || tx.getType().contains("Transfer In") || tx.getType().contains("Open")) {
                    colorCode = "\u001B[32m"; // Green for additions
                } else {
                    colorCode = "\u001B[36m"; // Cyan for withdrawals
                }
            } else {
                colorCode = "\u001B[31m"; // Red for failures
            }
            resetCode = "\u001B[0m";

            System.out.printf(colorCode + "%-20s | %-18s | $%-11.2f | $%-11.2f | %-8s | %s" + resetCode + "\n",
                    tx.getFormattedTimestamp(),
                    tx.getType(),
                    tx.getAmount(),
                    tx.getPostBalance(),
                    tx.getStatus(),
                    tx.getNotes());
        }
        System.out.println("==================================================================================================");
    }
}
