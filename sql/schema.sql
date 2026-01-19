CREATE TABLE IF NOT EXISTS CUSTOMER (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    email       VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS ACCOUNT (
    account_number INT AUTO_INCREMENT PRIMARY KEY,
    balance        DOUBLE      NOT NULL,
    customer_id    INT         NOT NULL,
    CONSTRAINT fk_account_customer
        FOREIGN KEY (customer_id) REFERENCES CUSTOMER(customer_id)
        ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS `TRANSACTION` (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    type           VARCHAR(20)    NOT NULL,
    amount         DOUBLE         NOT NULL,
    timestamp      DATETIME       NOT NULL,
    account_number INT            NOT NULL,
    CONSTRAINT fk_transaction_account
        FOREIGN KEY (account_number) REFERENCES ACCOUNT(account_number)
        ON DELETE CASCADE
);
