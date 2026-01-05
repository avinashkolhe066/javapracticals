-- MySQL Database Setup Script for Spring Hibernate CRUD Application
-- Run these commands in MySQL before running the application

-- Create the database
CREATE DATABASE IF NOT EXISTS employee_db;

-- Use the database
USE employee_db;

-- The 'employee' table will be auto-created by Hibernate (hbm2ddl.auto=update)
-- But if you want to create it manually:

-- CREATE TABLE employee (
--     id INT AUTO_INCREMENT PRIMARY KEY,
--     name VARCHAR(100),
--     department VARCHAR(100)
-- );
