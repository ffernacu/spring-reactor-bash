CREATE TABLE IF NOT EXISTS bash (
    id INT AUTO_INCREMENT PRIMARY KEY,
    operation_number VARCHAR(255) UNIQUE,
    quantity INT,
    amount DECIMAL
);
