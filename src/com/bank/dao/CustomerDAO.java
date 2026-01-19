package com.bank.dao;

import com.bank.model.Customer;
import com.bank.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerDAO {

    private static final String INSERT_SQL = "INSERT INTO CUSTOMER (name, email) VALUES (?, ?)";
    private static final String SELECT_BY_ID_SQL = "SELECT customer_id, name, email FROM CUSTOMER WHERE customer_id = ?";
    private static final String SELECT_ALL_SQL = "SELECT customer_id, name, email FROM CUSTOMER";

    public int createCustomer(Customer customer) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_SQL, PreparedStatement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, customer.getName());
            statement.setString(2, customer.getEmail());
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int customerId = generatedKeys.getInt(1);
                    customer.setCustomerId(customerId);
                    return customerId;
                }
                throw new SQLException("Failed to retrieve customer ID");
            }
        }
    }

    public Optional<Customer> findById(int customerId) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_BY_ID_SQL)) {
            statement.setInt(1, customerId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Customer customer = new Customer(
                            resultSet.getInt("customer_id"),
                            resultSet.getString("name"),
                            resultSet.getString("email")
                    );
                    return Optional.of(customer);
                }
                return Optional.empty();
            }
        }
    }

    public List<Customer> findAll() throws SQLException {
        List<Customer> customers = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL_SQL);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                customers.add(new Customer(
                        resultSet.getInt("customer_id"),
                        resultSet.getString("name"),
                        resultSet.getString("email")
                ));
            }
        }
        return customers;
    }
}
