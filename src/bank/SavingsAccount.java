package bank;

/**
 * SavingsAccount represents an interest-bearing account with minimum balance restrictions.
 * Demonstrates inheritance and method overriding.
 */
public class SavingsAccount extends BankAccount {
    private final double interestRate; // Annual interest rate percentage (e.g., 3.5 for 3.5%)
    private final double minimumBalance; // Minimum balance required to avoid penalty / allow withdrawal

    public SavingsAccount(String accountNumber, String accountHolder, double initialBalance, double interestRate, double minimumBalance) {
        super(accountNumber, accountHolder, initialBalance);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getMinimumBalance() {
        return minimumBalance;
    }

    /**
     * Overridden withdraw method.
     * Prevents withdrawal if the remaining balance would fall below the minimum balance.
     */
    @Override
    public boolean withdraw(double amount, String type, String notes) {
        if (amount <= 0) {
            addTransaction(new Transaction(type, amount, getBalance(), "Failed", "Withdrawal amount must be positive"));
            return false;
        }

        if (getBalance() - amount < minimumBalance) {
            String errorMsg = String.format("Transaction declined: Savings account must maintain a minimum balance of $%,.2f", minimumBalance);
            addTransaction(new Transaction(type, amount, getBalance(), "Failed", errorMsg));
            return false;
        }

        setBalance(getBalance() - amount);
        addTransaction(new Transaction(type, amount, getBalance(), "Success", notes));
        return true;
    }

    /**
     * Overridden displayDetails method.
     * Invokes the base class details and adds savings-specific details.
     */
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.printf("  %-18s: Savings Account\n", "Account Type");
        System.out.printf("  %-18s: %.2f%%\n", "Interest Rate", interestRate);
        System.out.printf("  %-18s: $%,.2f\n", "Min Balance Limit", minimumBalance);
    }

    /**
     * Applies monthly/periodic interest calculation to the account.
     */
    public void applyInterest() {
        double interestEarned = getBalance() * (interestRate / 100);
        if (interestEarned > 0) {
            setBalance(getBalance() + interestEarned);
            addTransaction(new Transaction("Interest Credit", interestEarned, getBalance(), "Success", 
                    String.format("Interest applied at rate of %.2f%%", interestRate)));
        }
    }
}
