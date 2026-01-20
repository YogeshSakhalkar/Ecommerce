INSERT INTO orders_tbl (order_status, total_price) VALUES
('CONFIRMED', 1200.00),
('PENDING',   850.00),
('DELIVERED', 1500.00),
('CANCELLED', 600.00),
('CONFIRMED', 2000.00);


INSERT INTO order_items (product_id, quantity, order_id) VALUES
(101, 2, 1),
(102, 1, 1),

(103, 3, 2),
(104, 2, 2),

(105, 1, 3),
(106, 4, 3),

(107, 2, 4),
(108, 1, 4),

(109, 5, 5),
(110, 2, 5);
