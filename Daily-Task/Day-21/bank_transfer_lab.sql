
USE bank_lab;

-- Start transaction
START TRANSACTION;

-- Deduct money from Arun
UPDATE Accounts
SET balance = balance - 2000
WHERE account_id = 101
AND balance >= 2000;

-- Add money to Priya
UPDATE Accounts
SET balance = balance + 2000
WHERE account_id = 102;

-- Check balances before committing
SELECT * FROM Accounts
WHERE account_id IN (101, 102);

-- Save changes permanently
COMMIT;

-- Verify final balances
SELECT * FROM Accounts;


-- DAY 21: BANK TRANSFER LAB

CREATE DATABASE IF NOT EXISTS bank_lab;
USE bank_lab;

DROP TABLE IF EXISTS Accounts;

CREATE TABLE Accounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(50) NOT NULL,
    balance DECIMAL(12,2) NOT NULL,
    CHECK (balance >= 0)
);

-- Insert sample bank accounts
INSERT INTO Accounts VALUES
(101, 'Arun', 10000.00),
(102, 'Priya', 5000.00),
(103, 'Kavin', 8000.00);

-- Check account balances
SELECT * FROM Accounts;


USE bank_lab;

-- Check Kavin's original balance
SELECT * FROM Accounts WHERE account_id = 103;

-- Start transaction
START TRANSACTION;

-- Step 1: Deduct 1000 from Kavin
UPDATE Accounts
SET balance = balance - 1000
WHERE account_id = 103;

-- Step 2: Force a failure using a duplicate primary key
INSERT INTO Accounts
VALUES (101, 'Duplicate Account', 3000.00);

-- EXPECTED ERROR:
-- Duplicate entry '101' for key 'PRIMARY'

-- Step 3: Execute this separately after the error
ROLLBACK;

-- Verify that Kavin's balance is restored
SELECT * FROM Accounts WHERE account_id = 103;
