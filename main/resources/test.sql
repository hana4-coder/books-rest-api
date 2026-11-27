</SQL>
SHOW DATABASES;
CREATE DATABASE book;
USE book;

CREATE TABLE book(
    id VARCHAR(36) PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    published_date DATE,
    price DECIMAL(10, 2) NOT NULL,
    description TEXT);