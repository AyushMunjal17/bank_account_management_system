package com.bank.dao;

import com.bank.model.Account;
import com.bank.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class AccountDAO {

    private static final String INSERT_SQL = "INSERT INTO ACCOUNT (balance, customer_id) VALUES (?, ?)";
    private static final String SELECT_SQL = "SELECT account_number, balance, customer_id FROM ACCOUNT WHERE account_number = ?";
    private static final String UPDATE_BALANCE_SQL = "UPDATE ACCOUNT SET balance = ? WHERE account_number = ?";

    public int createAccount(Account account) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_SQL, PreparedStatement.RETURN_GENERATED_KEYS)) {
            statement.setDouble(1, account.getBalance());
            statement.setInt(2, account.getCustomerId());
            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    int accountNumber = keys.getInt(1);
                    account.setAccountNumber(accountNumber);
                    return accountNumber;
                }
                throw new SQLException("Failed to retrieve account number");
            }
        }
    }

    public Optional<Account> findByAccountNumber(int accountNumber) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_SQL)) {
            statement.setInt(1, accountNumber);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Account account = new Account(
                            resultSet.getInt("account_number"),
                            resultSet.getDouble("balance"),
                            resultSet.getInt("customer_id")
                    );
                    return Optional.of(account);
                }
                return Optional.empty();
            }
        }
    }

    public void updateBalance(int accountNumber, double newBalance) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_BALANCE_SQL)) {
            statement.setDouble(1, newBalance);
            statement.setInt(2, accountNumber);
            if (statement.executeUpdate() == 0) {
                throw new SQLException("Account not found for balance update");
            }
        }
    }
}
