-- Database Setup Script for Employee Application
-- Run this script in MySQL to create the database and table

-- Create Database
CREATE DATABASE IF NOT EXISTS employee_db;

-- Use the database
USE employee_db;

-- Drop existing table if exists
DROP TABLE IF EXISTS employee;

-- Create Employee Table
CREATE TABLE employee (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    salary DECIMAL(10, 2) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Optional: Insert sample data
-- INSERT INTO employee (name, department, salary, email) VALUES
-- ('Sample Employee', 'Sample Dept', 50000.00, 'sample@company.com');

-- Verify table structure
DESCRIBE employee;
