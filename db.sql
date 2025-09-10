create database testdb;
use testdb;

CREATE TABLE device (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    brand VARCHAR(50) NOT NULL,
    state ENUM('AVAILABLE', 'IN_USE', 'INACTIVE') NOT NULL,
    creation_time LONG
) ENGINE=InnoDB;