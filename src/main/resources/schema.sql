CREATE TABLE IF NOT EXISTS bash (
    id INT AUTO_INCREMENT PRIMARY KEY,
    customer_type VARCHAR(255),
    customer_number VARCHAR(255),
    customer_name VARCHAR(255),
    account_type VARCHAR(255),
    account_number VARCHAR(255),
    amount DECIMAL,
    status VARCHAR(255)
);
