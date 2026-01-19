package com.bank.dao;

import com.bank.model.Transaction;
import com.bank.model.TransactionType;
import com.bank.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    private static final String INSERT_SQL = "INSERT INTO `TRANSACTION` (type, amount, timestamp, account_number) VALUES (?, ?, ?, ?)";
    private static final String SELECT_BY_ACCOUNT_SQL = "SELECT transaction_id, type, amount, timestamp, account_number FROM `TRANSACTION` WHERE account_number = ? ORDER BY timestamp DESC";

    public void save(Transaction transaction) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_SQL)) {
            statement.setString(1, transaction.getType().name());
            statement.setDouble(2, transaction.getAmount());
            statement.setTimestamp(3, Timestamp.valueOf(transaction.getTimestamp()));
            statement.setInt(4, transaction.getAccountNumber());
            statement.executeUpdate();
        }
    }

    public List<Transaction> findByAccountNumber(int accountNumber) throws SQLException {
        List<Transaction> transactions = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_BY_ACCOUNT_SQL)) {
            statement.setInt(1, accountNumber);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    transactions.add(mapRow(resultSet));
                }
            }
        }
        return transactions;
    }

    private Transaction mapRow(ResultSet rs) throws SQLException {
        int id = rs.getInt("transaction_id");
        TransactionType type = TransactionType.valueOf(rs.getString("type"));
        double amount = rs.getDouble("amount");
        LocalDateTime timestamp = rs.getTimestamp("timestamp").toLocalDateTime();
        int accountNumber = rs.getInt("account_number");
        return new Transaction(id, type, amount, timestamp, accountNumber);
    }
}
