


USE ecommerce_db;

ALTER TABLE Customers
MODIFY email VARCHAR(100) NOT NULL;

ALTER TABLE Customers
ADD CONSTRAINT uq_customer_email UNIQUE (email);

ALTER TABLE Products
ADD CONSTRAINT chk_product_price
CHECK (price > 0);
ALTER TABLE Order_Items
ADD CONSTRAINT chk_order_quantity
CHECK (quantity > 0);


ALTER TABLE Order_Items
ADD CONSTRAINT chk_order_unit_price
CHECK (unit_price > 0);


-- 5. Order status must be one of the permitted values
ALTER TABLE Orders
ADD CONSTRAINT chk_order_status
CHECK (status IN ('Pending', 'Shipped', 'Delivered', 'Cancelled'));


-- B. PROVE THAT CONSTRAINTS REJECT BAD DATA
-- Run each test statement separately.
-- Each statement below is EXPECTED TO FAIL.

-- Test 1: Duplicate customer email
INSERT INTO Customers
VALUES (8, 'Test Customer', 'arun@gmail.com', 'Chennai');
-- Expected: Duplicate entry error (UNIQUE constraint).

-- Test 2: NULL customer email
INSERT INTO Customers
VALUES (8, 'Test Customer', NULL, 'Chennai');
-- Expected: Column cannot be NULL error (NOT NULL constraint).

-- Test 3: Negative product price
INSERT INTO Products
VALUES (111, 'Invalid Product', 1, 1, -500);
-- Expected: CHECK constraint violation.

-- Test 4: Zero quantity
INSERT INTO Order_Items
VALUES (17, 1001, 101, 0, 55000);
-- Expected: CHECK constraint violation.

-- Test 5: Invalid order status
INSERT INTO Orders
VALUES (1009, 1, '2026-03-10', 'Processing');
-- Expected: CHECK constraint violation.

-- Verify existing data remains valid
SELECT * FROM Customers;
SELECT * FROM Products;
SELECT * FROM Order_Items;
SELECT * FROM Orders;



USE ecommerce_db;

-- EXPLAIN BEFORE INDEX
EXPLAIN
SELECT *
FROM Orders
WHERE customer_id = 1
AND order_date BETWEEN '2026-01-01' AND '2026-02-01';


CREATE INDEX idx_customer_orderdate
ON Orders(customer_id, order_date);


-- EXPLAIN AFTER INDEX
EXPLAIN
SELECT *
FROM Orders
WHERE customer_id = 1
AND order_date BETWEEN '2026-01-01' AND '2026-02-01';

SHOW INDEX FROM Orders;


-- CREATE REPORTING VIEW

CREATE OR REPLACE VIEW category_revenue_report AS
SELECT
    c.category_id,
    c.category_name,
    SUM(oi.quantity * oi.unit_price) AS total_revenue,
    SUM(oi.quantity) AS total_quantity_sold
FROM Categories c
JOIN Products p
    ON c.category_id = p.category_id
JOIN Order_Items oi
    ON p.product_id = oi.product_id
GROUP BY c.category_id, c.category_name;

-- VIEW THE REPORT
SELECT * FROM category_revenue_report;

-- SORT BY HIGHEST REVENUE
SELECT *
FROM category_revenue_report
ORDER BY total_revenue DESC;


SHOW FULL TABLES
WHERE Table_type = 'VIEW';

SHOW CREATE TABLE Orders;
SHOW CREATE TABLE Order_Items;


-- Remove the existing customer foreign key
ALTER TABLE Orders
DROP FOREIGN KEY orders_ibfk_1;

-- Add customer foreign key with CASCADE
ALTER TABLE Orders
ADD CONSTRAINT fk_orders_customer
FOREIGN KEY (customer_id)
REFERENCES Customers(customer_id)
ON DELETE CASCADE;


-- Remove the existing order foreign key
ALTER TABLE Order_Items
DROP FOREIGN KEY order_items_ibfk_1;

-- Add order foreign key with CASCADE
ALTER TABLE Order_Items
ADD CONSTRAINT fk_items_order
FOREIGN KEY (order_id)
REFERENCES Orders(order_id)
ON DELETE CASCADE;


-- Insert a temporary customer
INSERT INTO Customers
VALUES (99, 'Cascade Test', 'cascade@gmail.com', 'Erode');

-- Insert an order for that customer
INSERT INTO Orders
VALUES (9999, 99, '2026-03-15', 'Pending');

-- Insert an order item for that order
INSERT INTO Order_Items
VALUES (9999, 9999, 101, 1, 55000);

-- Check the records before deletion
SELECT * FROM Customers WHERE customer_id = 99;
SELECT * FROM Orders WHERE order_id = 9999;
SELECT * FROM Order_Items WHERE order_id = 9999;



DELETE FROM Customers
WHERE customer_id = 99;

-- Verify customer deletion
SELECT * FROM Customers
WHERE customer_id = 99;

-- Verify related order deletion
SELECT * FROM Orders
WHERE order_id = 9999;

-- Verify related order item deletion
SELECT * FROM Order_Items
WHERE order_id = 9999;
