CREATE TABLE Users (
    Id INT PRIMARY KEY,
    Name NVARCHAR(100),
    Email NVARCHAR(100),
    City NVARCHAR(100)
);

CREATE TABLE Products (
    product_id INT PRIMARY KEY,
    product_name NVARCHAR(255),
    category NVARCHAR(100),
    price DECIMAL(10,2),
    stock INT
);

