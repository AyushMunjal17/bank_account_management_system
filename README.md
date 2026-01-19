# Bank Account Management System

A Core Java console-based application that demonstrates clean OOP design, JDBC integration, and MySQL persistence for managing customers, bank accounts, and transactions. This project is intentionally lightweight so it can be discussed during a fresher-level software engineering interview.

## Features
- Customer onboarding and bank account creation with referential integrity.
- Deposit, withdrawal (with custom `InsufficientBalanceException`), and balance inquiry flows.
- Transaction history persisted to MySQL using `PreparedStatement`.
- Menu-driven console UI with robust input validation and graceful error handling.

## Project Structure
```
├── README.md
├── sql
│   └── schema.sql
└── src
    └── com
        └── bank
            ├── Main.java
            ├── dao
            │   ├── AccountDAO.java
            │   ├── CustomerDAO.java
            │   └── TransactionDAO.java
            ├── exception
            │   └── InsufficientBalanceException.java
            ├── model
            │   ├── Account.java
            │   ├── Customer.java
            │   ├── Transaction.java
            │   └── TransactionType.java
            ├── service
            │   └── BankService.java
            └── util
                └── DatabaseConnection.java
```

## Prerequisites
1. **Java SDK** 17+ (works with Java 11 as well).
2. **MySQL Server** (5.7+). Ensure you have the credentials below (update `DatabaseConnection` if you change them):
   - Host: `localhost`
   - Port: `3306`
   - Database: `bank_db`
   - Username: `bank_user`
   - Password: `StrongPassword123`
3. **MySQL JDBC Driver** (`mysql-connector-j`). Place the JAR on your classpath when compiling/running.

## Database Setup
1. Log in to MySQL and create the database/user if you haven't already:
   ```sql
   CREATE DATABASE IF NOT EXISTS bank_db;
   CREATE USER IF NOT EXISTS 'bank_user'@'localhost' IDENTIFIED BY 'StrongPassword123';
   GRANT ALL PRIVILEGES ON bank_db.* TO 'bank_user'@'localhost';
   FLUSH PRIVILEGES;
   ```
2. Execute [`sql/schema.sql`](sql/schema.sql) to create the tables.

## Build & Run
```bash
# From project root
javac -cp lib/mysql-connector-j-8.4.0.jar -d out $(find src -name "*.java")
java -cp out;lib/mysql-connector-j-8.4.0.jar com.bank.Main
```
- Replace the JAR version/path with the connector you downloaded.
- On Windows PowerShell, use ``Get-ChildItem -Recurse -Filter *.java | % FullName`` to list source files if `find` isn't available.

## Usage Tips
- Input validation ensures the app keeps running even if bad data is entered.
- Keep the console open; the menu reappears after every operation until you choose **Exit**.
- Extend DAO/service classes for additional banking scenarios (transfers, statements, etc.).
