-- Database Schema for ResultSetExtractor Demo
-- Run this script in MySQL to create the database and table

-- Create database
CREATE DATABASE IF NOT EXISTS employeedb;

-- Use the database
USE employeedb;

-- Drop table if exists (for clean setup)
DROP TABLE IF EXISTS employee;

-- Create employee table
CREATE TABLE employee (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    salary DECIMAL(10, 2) NOT NULL
);

-- Optional: Insert sample data
-- INSERT INTO employee (id, name, department, salary) VALUES (101, 'John Smith', 'IT', 55000.00);
-- INSERT INTO employee (id, name, department, salary) VALUES (102, 'Jane Doe', 'HR', 48000.00);
-- INSERT INTO employee (id, name, department, salary) VALUES (103, 'Bob Johnson', 'IT', 62000.00);
-- INSERT INTO employee (id, name, department, salary) VALUES (104, 'Alice Williams', 'HR', 51000.00);
-- INSERT INTO employee (id, name, department, salary) VALUES (105, 'Charlie Brown', 'IT', 58000.00);

-- Verify table creation
DESCRIBE employee;
