-- Math Storm Database Setup for "strom" database
-- Run this script in MySQL Workbench to create the database and tables

CREATE DATABASE IF NOT EXISTS strom;
USE strom;

-- Users table
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    high_score INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Scores table for tracking all game sessions
CREATE TABLE IF NOT EXISTS scores (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    score INT NOT NULL,
    date_achieved TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Insert sample data (optional)
INSERT INTO users (username, password, high_score) VALUES 
('player1', 'password123', 850),
('mathwiz', 'secure456', 1200),
('quickmath', 'pass789', 950);

-- View to get leaderboard
CREATE VIEW leaderboard AS
SELECT 
    u.username,
    u.high_score,
    u.created_at as joined_date
FROM users u
WHERE u.high_score > 0
ORDER BY u.high_score DESC;

-- Show tables
SHOW TABLES;
DESCRIBE users;
DESCRIBE scores;