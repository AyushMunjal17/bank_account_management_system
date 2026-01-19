package com.bank.service;

import com.bank.dao.AccountDAO;
import com.bank.dao.CustomerDAO;
import com.bank.dao.TransactionDAO;
import com.bank.exception.InsufficientBalanceException;
import com.bank.model.Account;
import com.bank.model.Customer;
import com.bank.model.Transaction;
import com.bank.model.TransactionType;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class BankService {

    private final CustomerDAO customerDAO;
    private final AccountDAO accountDAO;
    private final TransactionDAO transactionDAO;

    public BankService(CustomerDAO customerDAO, AccountDAO accountDAO, TransactionDAO transactionDAO) {
        this.customerDAO = customerDAO;
        this.accountDAO = accountDAO;
        this.transactionDAO = transactionDAO;
    }

    public int createCustomer(String name, String email) throws SQLException {
        Customer customer = new Customer(name, email);
        return customerDAO.createCustomer(customer);
    }

    public int openAccount(int customerId, double initialDeposit) throws SQLException {
        validateAmount(initialDeposit);
        Account account = new Account(initialDeposit, customerId);
        return accountDAO.createAccount(account);
    }

    public double deposit(int accountNumber, double amount) throws SQLException {
        validateAmount(amount);
        Account account = getAccount(accountNumber);
        double newBalance = account.getBalance() + amount;
        accountDAO.updateBalance(accountNumber, newBalance);
        recordTransaction(accountNumber, TransactionType.DEPOSIT, amount);
        return newBalance;
    }

    public double withdraw(int accountNumber, double amount) throws SQLException, InsufficientBalanceException {
        validateAmount(amount);
        Account account = getAccount(accountNumber);
        if (account.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient funds. Available balance: " + account.getBalance());
        }
        double newBalance = account.getBalance() - amount;
        accountDAO.updateBalance(accountNumber, newBalance);
        recordTransaction(accountNumber, TransactionType.WITHDRAWAL, amount);
        return newBalance;
    }

    public double checkBalance(int accountNumber) throws SQLException {
        return getAccount(accountNumber).getBalance();
    }

    public List<Transaction> getTransactionHistory(int accountNumber) throws SQLException {
        return transactionDAO.findByAccountNumber(accountNumber);
    }

    private Account getAccount(int accountNumber) throws SQLException {
        Optional<Account> accountOpt = accountDAO.findByAccountNumber(accountNumber);
        if (accountOpt.isEmpty()) {
            throw new SQLException("Account not found: " + accountNumber);
        }
        return accountOpt.get();
    }

    private void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    private void recordTransaction(int accountNumber, TransactionType type, double amount) throws SQLException {
        Transaction transaction = new Transaction(type, amount, LocalDateTime.now(), accountNumber);
        transactionDAO.save(transaction);
    }
}
