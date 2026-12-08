
# Day 20 - Task 2: Constraints, Indexes, Views and Cascading Deletes

## Objective
Improve the E-commerce database using MySQL constraints,
composite indexes, reporting views, and cascading deletes.

## 1. Constraints Practised

- NOT NULL: Prevents NULL customer emails.
- UNIQUE: Prevents duplicate customer emails.
- CHECK: Ensures product prices are positive.
- CHECK: Ensures order quantities are positive.
- CHECK: Ensures order item prices are positive.
- CHECK: Restricts order status to permitted values.

Tested invalid INSERT statements to verify that
the constraints reject bad data.

## 2. Composite Index

Created:
idx_customer_orderdate

Columns:
- customer_id
- order_date

Used EXPLAIN before and after creating the index
to compare query execution plans.

## 3. Reporting View

Created:
category_revenue_report

Displays:
- Category ID
- Category name
- Total revenue
- Total quantity sold

## 4. Cascading Deletes

Configured ON DELETE CASCADE for:

- Customers -> Orders
- Orders -> Order_Items

Inserted temporary test records and deleted the
parent customer to verify automatic child deletion.

## Learning Outcomes

- Applied database constraints.
- Tested invalid data insertion.
- Created and inspected a composite index.
- Compared EXPLAIN execution plans.
- Created a reporting view.
- Tested cascading foreign key relationships.
