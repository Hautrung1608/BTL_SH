# Quản lý sách – Spring Boot + MySQL

CRUD 3 bảng **Category**, **Publisher**, **Book**; hiển thị toàn bộ sách; tìm sách theo tiêu đề và khoảng giá.

## Công nghệ
Java 17, Spring Boot 3.3 (Web, Data JPA, Thymeleaf, Validation), MySQL/MariaDB (XAMPP), Bootstrap 5.

## Cơ sở dữ liệu
Script: `database/book_store_sh.sql` tạo database `book_store_sh` + dữ liệu mẫu.

```
C:\xampp\mysql\bin\mysql.exe -uroot --port=3308 --default-character-set=utf8mb4 < database\book_store_sh.sql
```

- `book.author_id` → khoá ngoại tới `publisher.id` (đề bài không có bảng Author).
- Bảng `book` có thêm cột `price` để tìm kiếm theo giá.
- Đổi thông tin kết nối trong `src/main/resources/application.properties`.

## Chạy
Cần cài JDK 17+ và Maven (hoặc mở bằng IntelliJ / VS Code + Extension Pack for Java).

```
mvn spring-boot:run
```

Mở http://localhost:8080

| URL | Chức năng |
|-----|-----------|
| `/books` | Toàn bộ sách + tìm kiếm (`?title=java&minPrice=100000&maxPrice=300000`) |
| `/books/new`, `/books/{id}/edit` | Thêm / sửa sách |
| `/categories` | CRUD thể loại |
| `/publishers` | CRUD nhà xuất bản |

## Cấu trúc
```
entity/      Category, Publisher, Book (JPA)
repository/  Spring Data JPA (BookRepository.search: tiêu đề + giá)
service/     Xử lý nghiệp vụ
controller/  MVC controller
templates/   Giao diện Thymeleaf
```
