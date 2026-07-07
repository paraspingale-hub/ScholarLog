CREATE DATABASE StudyTrackerDB;

USE StudyTrackerDB;

CREATE TABLE StudyLogs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    log_date DATE,
    subject VARCHAR(255),
    duration DOUBLE,
    description TEXT
);