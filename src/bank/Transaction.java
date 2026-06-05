package bank;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single financial transaction on a bank account.
 */
public class Transaction {
    private final LocalDateTime timestamp;
    private final String type;
    private final double amount;
    private final double postBalance;
    private final String status;
    private final String notes;

    public Transaction(String type, double amount, double postBalance, String status, String notes) {
        this.timestamp = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.postBalance = postBalance;
        this.status = status;
        this.notes = notes;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getPostBalance() {
        return postBalance;
    }

    public String getStatus() {
        return status;
    }

    public String getNotes() {
        return notes;
    }

    public String getFormattedTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return timestamp.format(formatter);
    }

    @Override
    public String toString() {
        return String.format("%s | %-18s | $%-10.2f | $%-12.2f | %-8s | %s",
                getFormattedTimestamp(), type, amount, postBalance, status, notes);
    }
}
