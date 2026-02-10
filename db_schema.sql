-- Create Database
CREATE DATABASE IF NOT EXISTS smart_agriculture_db;
USE smart_agriculture_db;

-- Users Table (for Authentication and Roles)
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('FARMER', 'FIELD_OFFICER', 'BUYER') NOT NULL
);

-- Seasons Table
CREATE TABLE seasons (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL, -- e.g., 'Yala', 'Maha'
    start_date DATE,
    end_date DATE
);

-- Farmers Table
CREATE TABLE farmers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    name VARCHAR(100) NOT NULL,
    contact VARCHAR(15),
    address TEXT,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Field Officers Table
CREATE TABLE field_officers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    name VARCHAR(100) NOT NULL,
    designation VARCHAR(50),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Buyers Table
CREATE TABLE buyers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    name VARCHAR(100) NOT NULL,
    company_name VARCHAR(100),
    contact VARCHAR(15),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Crops Table (Seasonal Registration)
CREATE TABLE crops (
    id INT AUTO_INCREMENT PRIMARY KEY,
    farmer_id INT,
    season_id INT,
    crop_name VARCHAR(50) NOT NULL,
    land_area DOUBLE, -- in acres
    expected_harvest_date DATE,
    expected_quantity DOUBLE, -- in kg
    FOREIGN KEY (farmer_id) REFERENCES farmers(id),
    FOREIGN KEY (season_id) REFERENCES seasons(id)
);

-- Crop Health Table
CREATE TABLE crop_health (
    id INT AUTO_INCREMENT PRIMARY KEY,
    crop_id INT,
    officer_id INT,
    status ENUM('Healthy', 'Moderate', 'Diseased') NOT NULL,
    inspection_notes TEXT,
    inspection_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (crop_id) REFERENCES crops(id),
    FOREIGN KEY (officer_id) REFERENCES field_officers(id)
);

-- Harvest Table
CREATE TABLE harvest (
    id INT AUTO_INCREMENT PRIMARY KEY,
    crop_id INT,
    actual_quantity DOUBLE,
    harvest_date DATE,
    quality_grade VARCHAR(10),
    FOREIGN KEY (crop_id) REFERENCES crops(id)
);

-- Supply Requests Table
CREATE TABLE supply_requests (
    id INT AUTO_INCREMENT PRIMARY KEY,
    buyer_id INT,
    harvest_id INT,
    requested_quantity DOUBLE,
    request_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    status ENUM('Pending', 'Approved', 'Delivered', 'Cancelled') DEFAULT 'Pending',
    FOREIGN KEY (buyer_id) REFERENCES buyers(id),
    FOREIGN KEY (harvest_id) REFERENCES harvest(id)
);

-- Insert Sample Data
INSERT INTO seasons (name, start_date, end_date) VALUES ('Yala 2026', '2026-05-01', '2026-08-31');
INSERT INTO seasons (name, start_date, end_date) VALUES ('Maha 2026', '2026-10-01', '2027-03-31');

-- Default Admin/Test Users
INSERT INTO users (username, password, role) VALUES ('farmer1', 'password123', 'FARMER');
INSERT INTO users (username, password, role) VALUES ('officer1', 'password123', 'FIELD_OFFICER');
INSERT INTO users (username, password, role) VALUES ('buyer1', 'password123', 'BUYER');

INSERT INTO farmers (user_id, name, contact) VALUES (1, 'John Doe', '0771234567');
INSERT INTO field_officers (user_id, name, designation) VALUES (2, 'Officer Smith', 'District Health Monitor');
INSERT INTO buyers (user_id, name, company_name) VALUES (3, 'Super Foods Ltd', 'FastMarket Corp');
