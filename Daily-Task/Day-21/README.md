
# Day 21 - Bank Transfer Lab

## Objective
Practise MySQL transaction management and concurrency
control using a bank account transfer simulation.

## Database
Database Name: bank_lab

Table: Accounts

Columns:
- account_id (Primary Key)
- account_holder
- balance

## 1. COMMIT
Transferred money between two bank accounts.

- Arun transferred Rs. 2000 to Priya.
- Used START TRANSACTION.
- Updated both account balances.
- Used COMMIT to save the changes.

## 2. ROLLBACK
Simulated a transaction failure using a duplicate
primary key insertion.

- Deducted Rs. 1000 from Kavin.
- Forced a duplicate primary key error.
- Used ROLLBACK.
- Verified that the original balance was restored.

## 3. Lost Update Problem
Used two separate MySQL sessions.

- Both sessions read the same account balance.
- Session A added Rs. 1000.
- Session B added Rs. 2000 using its stale value.
- The final balance was incorrect.

## 4. Lost Update Prevention

Used SELECT ... FOR UPDATE.

- Session A locked the account row.
- Session B waited for the lock.
- Session A updated and committed.
- Session B read the latest balance.
- Both updates were applied correctly.

## SQL Concepts Practised

- START TRANSACTION
- COMMIT
- ROLLBACK
- SELECT ... FOR UPDATE
- Row-level locking
- Concurrent transactions
- Lost update problem

## Learning Outcome

Learned how to manage bank transfers safely,
undo failed transactions, understand lost updates,
and prevent concurrent update problems using row locks.
