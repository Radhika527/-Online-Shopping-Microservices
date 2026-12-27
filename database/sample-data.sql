USE productdb;
INSERT IGNORE INTO products (id, name, description, price, quantity)
VALUES (1, 'Laptop', 'Dell Inspiron Laptop', 55000.00, 10);

USE userdb;
INSERT IGNORE INTO users (id, name, email, phone)
VALUES (1, 'Asha Rao', 'asha@example.com', '9876543210');

-- Order and payment rows are omitted.
-- Create them through APIs so the Order Service performs validation,
-- stock update, payment request, and event publishing.
