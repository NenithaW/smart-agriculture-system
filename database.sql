-- Create Database
CREATE DATABASE IF NOT EXISTS smart_agriculture_db;
USE smart_agriculture_db;

-- 1. Users Table (Authentication & Role Management)
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(20) NOT NULL
);

-- 2. Seasons Table (Managing Crop Seasons)
CREATE TABLE IF NOT EXISTS seasons (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    start_date DATE,
    end_date DATE
);

-- 3. Crops Table (Crop Management)
CREATE TABLE IF NOT EXISTS crops (
    id INT AUTO_INCREMENT PRIMARY KEY,
    farmer_id INT,
    season_id INT,
    crop_name VARCHAR(100) NOT NULL,
    land_area DOUBLE NOT NULL,
    expected_harvest_date DATE,
    expected_quantity DOUBLE,
    FOREIGN KEY (farmer_id) REFERENCES users(id) ON DELETE SET NULL,
    FOREIGN KEY (season_id) REFERENCES seasons(id) ON DELETE SET NULL
);

-- Default Data Injection
INSERT INTO users (username, password, role) 
SELECT * FROM (SELECT 'admin' AS u, 'admin' AS p, 'Administrator' AS r) AS tmp
WHERE NOT EXISTS (
    SELECT username FROM users WHERE username = 'admin'
) LIMIT 1;

INSERT INTO seasons (id, name, start_date, end_date)
SELECT * FROM (SELECT 1 AS id, 'Default Season (2026)' AS n, '2026-01-01' AS s, '2026-12-31' AS e) AS tmp
WHERE NOT EXISTS (
    SELECT id FROM seasons WHERE id = 1
) LIMIT 1;
