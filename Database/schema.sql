
-- =========================================
-- STUDENT MANAGEMENT SYSTEM
-- Database Schema - V4
-- =========================================

CREATE DATABASE IF NOT EXISTS student_management;

USE student_management;

-- =========================================
-- STUDENTS TABLE
-- =========================================

CREATE TABLE IF NOT EXISTS students (
    student_id INT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    age INT CHECK (age > 0 AND age < 100),
    email VARCHAR(254) UNIQUE NOT NULL,
    status VARCHAR(8) NOT NULL,
    CHECK (status IN ('ACTIVE', 'INACTIVE'))
);

-- =========================================
-- FEES TABLE
-- =========================================

CREATE TABLE IF NOT EXISTS fees (
    student_id INT PRIMARY KEY,
    total_amount DECIMAL(10,2) NOT NULL,
    paid_amount DECIMAL(10,2) NOT NULL,

    CHECK (total_amount > 0),
    CHECK (paid_amount >= 0),
    CHECK (paid_amount <= total_amount)
);
