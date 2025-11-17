package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Transaction model class
 * Follows Single Responsibility Principle (SRP) - only handles transaction data
 */
public class Transaction {
    private final String id;
    private final double amount;
    private final String country;
    private final String senderId;
    private final String receiverId;
    private final LocalDateTime timestamp;
    private TransactionStatus status;

    public enum TransactionStatus {
        PENDING, PROCESSED, SUSPICIOUS, BLOCKED
    }

    public Transaction(double amount, String country, String senderId, String receiverId) {
        this.id = "TXN-" + System.currentTimeMillis();
        this.amount = amount;
        this.country = country;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.timestamp = LocalDateTime.now();
        this.status = TransactionStatus.PENDING;
    }

    // Getters
    public String getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getCountry() {
        return country;
    }

    public String getSenderId() {
        return senderId;
    }

    public String getReceiverId() {
        return receiverId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("Transaction{id='%s', amount=%.2f, country='%s', from='%s', to='%s', time='%s', status=%s}",
                id, amount, country, senderId, receiverId, timestamp.format(formatter), status);
    }
}
