-- ===================================================================
-- Database Setup Script for Employee Management System
-- ===================================================================

-- Step 1: Create Database
CREATE DATABASE IF NOT EXISTS employee_db;

-- Step 2: Switch to Database
USE employee_db;

-- Step 3 (Optional - Hibernate auto-generates this with ddl-auto=update):
-- Table Structure:
-- CREATE TABLE IF NOT EXISTS employees (
--     id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
--     name VARCHAR(255) NOT NULL,
--     email VARCHAR(255) NOT NULL UNIQUE,
--     department VARCHAR(255) NOT NULL,
--     salary DOUBLE NOT NULL
-- ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
