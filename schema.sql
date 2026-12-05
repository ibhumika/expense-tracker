CREATE DATABASE IF NOT EXISTS expense_tracker;
USE expense_tracker;

CREATE TABLE IF NOT EXISTS expense (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    title         VARCHAR(100)  NOT NULL,
    category      VARCHAR(30)   NOT NULL,
    amount        DECIMAL(10,2) NOT NULL CHECK (amount > 0),
    expense_date  DATE          NOT NULL,
    created_at    TIMESTAMP     DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_expense_date ON expense (expense_date);

INSERT INTO expense (title, category, amount, expense_date) VALUES
('Groceries from market',  'FOOD',          850.00, '2026-12-01'),
('Metro card recharge',    'TRAVEL',        500.00, '2026-12-02'),
('Electricity bill',       'BILLS',        1420.50, '2026-12-03'),
('Dinner with friends',    'FOOD',          640.00, '2026-12-04'),
('Online course',          'EDUCATION',     499.00, '2026-11-20'),
('Movie tickets',          'ENTERTAINMENT', 360.00, '2026-11-25');