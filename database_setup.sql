-- ============================================
-- DATABASE SETUP SCRIPT
-- Run this in MySQL Workbench or terminal
-- ============================================

CREATE DATABASE IF NOT EXISTS ecommerce_db;
USE ecommerce_db;

-- Users Table
CREATE TABLE IF NOT EXISTS Users (
    UserID INT AUTO_INCREMENT PRIMARY KEY,
    Name VARCHAR(100) NOT NULL,
    Email VARCHAR(100) UNIQUE NOT NULL,
    Password VARCHAR(255) NOT NULL,
    Role VARCHAR(20) DEFAULT 'user'
);

-- Products Table
CREATE TABLE IF NOT EXISTS Products (
    ProductID INT AUTO_INCREMENT PRIMARY KEY,
    Name VARCHAR(200) NOT NULL,
    Price DOUBLE NOT NULL,
    Stock INT NOT NULL,
    Category VARCHAR(100),
    Description TEXT
);

-- Orders Table
CREATE TABLE IF NOT EXISTS Orders (
    OrderID INT AUTO_INCREMENT PRIMARY KEY,
    UserID INT NOT NULL,
    OrderDate DATE NOT NULL,
    Status VARCHAR(50) DEFAULT 'Pending',
    TotalAmount DOUBLE,
    FOREIGN KEY (UserID) REFERENCES Users(UserID)
);

-- Cart Table
CREATE TABLE IF NOT EXISTS Cart (
    CartID INT AUTO_INCREMENT PRIMARY KEY,
    UserID INT NOT NULL,
    ProductID INT NOT NULL,
    Quantity INT NOT NULL,
    FOREIGN KEY (UserID) REFERENCES Users(UserID),
    FOREIGN KEY (ProductID) REFERENCES Products(ProductID)
);

-- ============================================
-- SAMPLE DATA
-- ============================================

-- Admin user (password: admin123)
INSERT INTO Users (Name, Email, Password, Role) VALUES
('Admin User', 'admin@shop.com', 'admin123', 'admin');

-- Sample users (password: user123)
INSERT INTO Users (Name, Email, Password, Role) VALUES
('Rahul Sharma', 'rahul@gmail.com', 'user123', 'user'),
('Priya Singh', 'priya@gmail.com', 'user123', 'user');

-- Sample products
INSERT INTO Products (Name, Price, Stock, Category, Description) VALUES
('Apple iPhone 15', 79999.00, 50, 'Electronics', 'Latest Apple iPhone with A16 chip'),
('Samsung Galaxy S24', 69999.00, 30, 'Electronics', 'Samsung flagship with AI features'),
('Sony WH-1000XM5 Headphones', 24999.00, 100, 'Electronics', 'Noise cancelling wireless headphones'),
('Nike Running Shoes', 5999.00, 200, 'Footwear', 'Lightweight running shoes for men'),
('Levi''s Jeans 511', 3499.00, 150, 'Clothing', 'Slim fit stretch jeans'),
('Organic Green Tea 250g', 499.00, 500, 'Food', 'Premium Darjeeling green tea');
