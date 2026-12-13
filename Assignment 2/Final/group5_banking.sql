CREATE DATABASE IF NOT EXISTS group5_banking CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE group5_banking;
CREATE TABLE IF NOT EXISTS accounts (
 account_number VARCHAR(30) PRIMARY KEY, account_holder VARCHAR(120) NOT NULL,
 account_type ENUM('SAVINGS','CURRENT','FIXED_DEPOSIT') NOT NULL,
 balance DECIMAL(15,2) NOT NULL DEFAULT 0.00, annual_interest_rate DECIMAL(8,6) NOT NULL DEFAULT 0,
 minimum_balance DECIMAL(15,2) NULL, overdraft_limit DECIMAL(15,2) NULL,
 maturity_period_months INT NULL, opening_date DATE NULL, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
 CONSTRAINT chk_rate CHECK(annual_interest_rate>=0)
);
CREATE TABLE IF NOT EXISTS transactions (
 transaction_id VARCHAR(36) PRIMARY KEY, account_number VARCHAR(30) NOT NULL,
 transaction_type ENUM('DEPOSIT','WITHDRAWAL','INTEREST_CREDIT') NOT NULL,
 amount DECIMAL(15,2) NOT NULL, transaction_time DATETIME NOT NULL, description VARCHAR(255),
 CONSTRAINT fk_transaction_account FOREIGN KEY(account_number) REFERENCES accounts(account_number),
 CONSTRAINT chk_amount CHECK(amount>0), INDEX idx_account_time(account_number,transaction_time)
);
