CREATE DATABASE library_book_db;

USE library_book_db;

CREATE TABLE books (
    book_id INT PRIMARY KEY,
    book_name VARCHAR(100),
    author VARCHAR(100),
    category VARCHAR(50),
    available_copies INT
);

INSERT INTO books VALUES
(101, 'Java Programming', 'James Gosling', 'Programming', 10),
(102, 'Python Basics', 'Guido van Rossum', 'Programming', 8),
(103, 'Effective Java', 'James Gosling', 'Programming', 5),
(104, 'Wings of Fire', 'A.P.J. Abdul Kalam', 'Biography', 12),
(105, 'The Alchemist', 'Paulo Coelho', 'Fiction', 7);