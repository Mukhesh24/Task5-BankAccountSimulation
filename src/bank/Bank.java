package bank;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Manages the collection of bank accounts and coordinates operations like transfers.
 */
public class Bank {
    private final Map<String, BankAccount> accounts;

    public Bank() {
        this.accounts = new HashMap<>();
    }

    /**
     * Registers a new account in the bank directory.
     * @param account the bank account to add
     * @return true if successful, false if the account number already exists
     */
    public boolean addAccount(BankAccount account) {
        if (account == null || accounts.containsKey(account.getAccountNumber())) {
            return false;
        }
        accounts.put(account.getAccountNumber(), account);
        return true;
    }

    /**
     * Finds an account by its unique account number.
     * @param accountNumber the account number to search for
     * @return the BankAccount instance, or null if not found
     */
    public BankAccount getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    /**
     * Returns a collection of all registered accounts.
     * @return collection of BankAccount
     */
    public Collection<BankAccount> getAllAccounts() {
        return accounts.values();
    }

    /**
     * Executes a fund transfer between two accounts.
     * Demonstrates coordination, error checking, and polymorphic withdrawal checks.
     * @param fromAccountNumber sender account number
     * @param toAccountNumber receiver account number
     * @param amount the sum to transfer
     * @return true if successful, false otherwise
     */
    public boolean transfer(String fromAccountNumber, String toAccountNumber, double amount) {
        if (amount <= 0) {
            return false;
        }

        BankAccount sender = getAccount(fromAccountNumber);
        BankAccount receiver = getAccount(toAccountNumber);

        if (sender == null) {
            System.out.println("\u001B[31mError: Sender account not found.\u001B[0m");
            return false;
        }

        if (receiver == null) {
            System.out.println("\u001B[31mError: Recipient account not found.\u001B[0m");
            return false;
        }

        if (sender == receiver) {
            System.out.println("\u001B[31mError: Cannot transfer to the same account.\u001B[0m");
            return false;
        }

        // Attempt withdrawal from sender using the custom withdraw overload to customize statement entry
        String senderNotes = String.format("Transfer to %s (%s)", receiver.getAccountNumber(), receiver.getAccountHolder());
        boolean withdrawSuccess = sender.withdraw(amount, "Transfer Out", senderNotes);

        if (!withdrawSuccess) {
            return false;
        }

        // Deposit into receiver's account. Deposit is standard but we want to customize the transaction log.
        // We will adjust the receiver's balance and write the transaction manually to make the statement clean.
        receiver.setBalance(receiver.getBalance() + amount);
        String receiverNotes = String.format("Transfer from %s (%s)", sender.getAccountNumber(), sender.getAccountHolder());
        receiver.addTransaction(new Transaction("Transfer In", amount, receiver.getBalance(), "Success", receiverNotes));

        return true;
    }
}
