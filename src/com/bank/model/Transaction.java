package com.bank.model;

import java.time.LocalDateTime;

public class Transaction {
    private int transactionId;
    private TransactionType type;
    private double amount;
    private LocalDateTime timestamp;
    private int accountNumber;

    public Transaction() {
    }

    public Transaction(int transactionId, TransactionType type, double amount, LocalDateTime timestamp, int accountNumber) {
        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.timestamp = timestamp;
        this.accountNumber = accountNumber;
    }

    public Transaction(TransactionType type, double amount, LocalDateTime timestamp, int accountNumber) {
        this.type = type;
        this.amount = amount;
        this.timestamp = timestamp;
        this.accountNumber = accountNumber;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId=" + transactionId +
                ", type=" + type +
                ", amount=" + amount +
                ", timestamp=" + timestamp +
                ", accountNumber=" + accountNumber +
                '}';
    }
}
