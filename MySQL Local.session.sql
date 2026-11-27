CREATE DATABASE IF NOT EXISTS book;
USE book;

-- 2. Create a sample table
CREATE TABLE IF NOT EXISTS books (
    id VARCHAR(36) PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    published_date DATE,
    price DECIMAL(10, 2) NOT NULL,
    description TEXT);
);

-- 3. Insert sample data
INSERT INTO books (id, author, title, genre, price, published_date, description)
VALUES ('bk101', 'Gambardella, Matthew', 'XML Developer\'s Guide', 'Computer', 44.95, '2026-10-01', 'An in-depth look at creating applications with XML.'),
       ('bk102', 'Ralls, Kim', 'Midnight Rain', 'Fantasy', 5.95, '2026-12-15', 'A former architect battles corporate zombies.');

-- 4. View the data
SELECT * FROM books;