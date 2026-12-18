-- Database cho bài tập: Category, Publisher, Book
DROP DATABASE IF EXISTS book_store_sh;
CREATE DATABASE book_store_sh CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE book_store_sh;

CREATE TABLE category (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    description VARCHAR(255)
);

CREATE TABLE publisher (
    id    INT AUTO_INCREMENT PRIMARY KEY,
    name  VARCHAR(100) NOT NULL,
    email VARCHAR(100)
);

-- author_id tham chiếu tới publisher (đề bài không có bảng Author)
-- price được thêm vào để đáp ứng yêu cầu tìm kiếm theo giá
CREATE TABLE book (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    title       VARCHAR(200) NOT NULL,
    author_id   INT,
    category_id INT,
    quantity    INT NOT NULL DEFAULT 0,
    price       DECIMAL(12,2) NOT NULL DEFAULT 0,
    CONSTRAINT fk_book_publisher FOREIGN KEY (author_id)   REFERENCES publisher(id) ON DELETE SET NULL,
    CONSTRAINT fk_book_category  FOREIGN KEY (category_id) REFERENCES category(id)  ON DELETE SET NULL
);

INSERT INTO category (name, description) VALUES
('Lập trình', 'Sách về công nghệ thông tin, lập trình'),
('Văn học', 'Tiểu thuyết, truyện ngắn'),
('Kinh tế', 'Sách kinh doanh, tài chính');

INSERT INTO publisher (name, email) VALUES
('NXB Trẻ', 'contact@nxbtre.vn'),
('NXB Kim Đồng', 'info@kimdong.vn'),
('NXB Giáo Dục', 'lienhe@nxbgd.vn');

INSERT INTO book (title, author_id, category_id, quantity, price) VALUES
('Java cơ bản', 3, 1, 20, 120000),
('Spring Boot thực chiến', 3, 1, 15, 250000),
('Dế Mèn phiêu lưu ký', 2, 2, 50, 65000),
('Mắt biếc', 1, 2, 30, 90000),
('Cha giàu cha nghèo', 1, 3, 25, 110000);
