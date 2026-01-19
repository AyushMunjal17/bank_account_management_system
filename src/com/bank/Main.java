package com.bank;

import com.bank.dao.AccountDAO;
import com.bank.dao.CustomerDAO;
import com.bank.dao.TransactionDAO;
import com.bank.exception.InsufficientBalanceException;
import com.bank.model.Transaction;
import com.bank.service.BankService;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        CustomerDAO customerDAO = new CustomerDAO();
        AccountDAO accountDAO = new AccountDAO();
        TransactionDAO transactionDAO = new TransactionDAO();
        BankService bankService = new BankService(customerDAO, accountDAO, transactionDAO);

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Select an option: ");
            try {
                switch (choice) {
                    case 1 -> createCustomer(bankService);
                    case 2 -> openAccount(bankService);
                    case 3 -> deposit(bankService);
                    case 4 -> withdraw(bankService);
                    case 5 -> checkBalance(bankService);
                    case 6 -> viewTransactions(bankService);
                    case 7 -> running = false;
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            } catch (SQLException | InsufficientBalanceException | IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }

        System.out.println("Thank you for using the Bank Account Management System.");
    }

    private static void printMenu() {
        System.out.println("\n=== Bank Account Management System ===");
        System.out.println("1. Create customer");
        System.out.println("2. Open account");
        System.out.println("3. Deposit money");
        System.out.println("4. Withdraw money");
        System.out.println("5. Check balance");
        System.out.println("6. View transaction history");
        System.out.println("7. Exit");
    }

    private static void createCustomer(BankService bankService) throws SQLException {
        System.out.print("Enter customer name: ");
        String name = SCANNER.nextLine().trim();
        System.out.print("Enter customer email: ");
        String email = SCANNER.nextLine().trim();
        int customerId = bankService.createCustomer(name, email);
        System.out.println("Customer created with ID: " + customerId);
    }

    private static void openAccount(BankService bankService) throws SQLException {
        int customerId = readInt("Enter customer ID: ");
        double initialDeposit = readDouble("Enter initial deposit amount: ");
        int accountNumber = bankService.openAccount(customerId, initialDeposit);
        System.out.println("Account created with number: " + accountNumber);
    }

    private static void deposit(BankService bankService) throws SQLException {
        int accountNumber = readInt("Enter account number: ");
        double amount = readDouble("Enter deposit amount: ");
        double newBalance = bankService.deposit(accountNumber, amount);
        System.out.printf("Deposit successful. New balance: %.2f%n", newBalance);
    }

    private static void withdraw(BankService bankService) throws SQLException, InsufficientBalanceException {
        int accountNumber = readInt("Enter account number: ");
        double amount = readDouble("Enter withdrawal amount: ");
        double newBalance = bankService.withdraw(accountNumber, amount);
        System.out.printf("Withdrawal successful. New balance: %.2f%n", newBalance);
    }

    private static void checkBalance(BankService bankService) throws SQLException {
        int accountNumber = readInt("Enter account number: ");
        double balance = bankService.checkBalance(accountNumber);
        System.out.printf("Current balance: %.2f%n", balance);
    }

    private static void viewTransactions(BankService bankService) throws SQLException {
        int accountNumber = readInt("Enter account number: ");
        List<Transaction> transactions = bankService.getTransactionHistory(accountNumber);
        if (transactions.isEmpty()) {
            System.out.println("No transactions found for this account.");
            return;
        }
        System.out.println("Transaction History:");
        transactions.forEach(System.out::println);
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(SCANNER.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(SCANNER.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid amount. Please try again.");
            }
        }
    }
}
