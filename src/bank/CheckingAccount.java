package bank;

/**
 * CheckingAccount represents a daily transaction account with overdraft capability.
 * Demonstrates inheritance and method overriding.
 */
public class CheckingAccount extends BankAccount {
    private final double overdraftLimit; // Maximum negative balance allowed (e.g., 500.00)
    private final double overdraftFee;    // Fee charged when overdraft is utilized (e.g., 2.50)

    public CheckingAccount(String accountNumber, String accountHolder, double initialBalance, double overdraftLimit, double overdraftFee) {
        super(accountNumber, accountHolder, initialBalance);
        this.overdraftLimit = overdraftLimit;
        this.overdraftFee = overdraftFee;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public double getOverdraftFee() {
        return overdraftFee;
    }

    /**
     * Overridden withdraw method.
     * Allows withdrawing beyond the current balance, up to the overdraftLimit.
     * Applies an overdraft fee if overdraft is utilized.
     */
    @Override
    public boolean withdraw(double amount, String type, String notes) {
        if (amount <= 0) {
            addTransaction(new Transaction(type, amount, getBalance(), "Failed", "Withdrawal amount must be positive"));
            return false;
        }

        double currentBalance = getBalance();

        // Case 1: Standard withdrawal without overdraft
        if (currentBalance >= amount) {
            setBalance(currentBalance - amount);
            addTransaction(new Transaction(type, amount, getBalance(), "Success", notes));
            return true;
        }

        // Case 2: Overdraft is required
        double totalRequired = amount + overdraftFee;
        double availableOverdraft = currentBalance + overdraftLimit;

        if (totalRequired > availableOverdraft) {
            String errorMsg = String.format("Transaction declined: Exceeds overdraft limit. Remaining overdraft limit: $%,.2f (Fee: $%,.2f)", 
                                            availableOverdraft, overdraftFee);
            addTransaction(new Transaction(type, amount, currentBalance, "Failed", errorMsg));
            return false;
        }

        // Apply withdrawal and fee
        setBalance(currentBalance - amount);
        addTransaction(new Transaction(type + " (OD)", amount, getBalance(), "Success", notes + " (Overdraft used)"));
        
        // Apply overdraft fee
        setBalance(getBalance() - overdraftFee);
        addTransaction(new Transaction("Overdraft Fee", overdraftFee, getBalance(), "Success", "Overdraft service charge"));
        return true;
    }

    /**
     * Overridden displayDetails method.
     * Invokes the base class details and adds checking-specific details.
     */
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.printf("  %-18s: Checking Account\n", "Account Type");
        System.out.printf("  %-18s: $%,.2f\n", "Overdraft Limit", overdraftLimit);
        System.out.printf("  %-18s: $%,.2f\n", "Overdraft Fee", overdraftFee);
    }
}
