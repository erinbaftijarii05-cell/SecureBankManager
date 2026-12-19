CREATE DATABASE IF NOT EXISTS secure_bank;
USE secure_bank;


CREATE TABLE IF NOT EXISTS accounts(
    account_id INT AUTO_INCREMENT PRIMARY KEY,
    owner_name VARCHAR(100) NOT NULL,
    account_type VARCHAR(10) NOT NULL,
    balance DECIMAL(12,2) NOT NULL DEFAULT 0
    );

    CREATE TABLE IF NOT EXISTS transactions(
           transactions_id INT AUTO_INCREMENT PRIMARY KEY,
           account_id INT NOT NULL,
           type VARCHAR(10) NOT NULL,
           amount DECIMAL(12,2) NOT NULL,
           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
           FOREIGN KEY (account_id) REFERENCES accounts(account_id)

);
