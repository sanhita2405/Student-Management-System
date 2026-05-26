-- Student Management System - Database Setup Script
-- This script creates the database and tables needed for the application

-- Create Database
CREATE DATABASE IF NOT EXISTS student_management_db;
USE student_management_db;

-- Create Students Table
CREATE TABLE IF NOT EXISTS students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(15) NOT NULL,
    department VARCHAR(50) NOT NULL,
    cgpa DECIMAL(3, 2) NOT NULL CHECK (cgpa >= 0 AND cgpa <= 10),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_name (name),
    INDEX idx_email (email),
    INDEX idx_department (department)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Sample Data (Optional - uncomment to insert)
-- INSERT INTO students (name, email, phone, department, cgpa) VALUES
-- ('Rajesh Kumar', 'rajesh@email.com', '9876543210', 'CSE', 8.5),
-- ('Priya Sharma', 'priya@email.com', '9123456789', 'ECE', 9.2),
-- ('Amit Patel', 'amit@email.com', '8765432109', 'ME', 7.8),
-- ('Neha Singh', 'neha@email.com', '7654321098', 'CSE', 9.0),
-- ('Vikram Desai', 'vikram@email.com', '6543210987', 'IT', 8.3);

-- Verify Table Creation
SELECT 'Students table created successfully!' AS Status;
SHOW TABLES;
DESCRIBE students;
