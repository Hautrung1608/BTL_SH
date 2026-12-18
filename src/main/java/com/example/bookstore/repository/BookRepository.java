package com.example.bookstore.repository;

import com.example.bookstore.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Integer> {

    /** Tìm theo tiêu đề (chứa chuỗi, không phân biệt hoa thường). */
    List<Book> findByTitleContainingIgnoreCase(String title);

    /** Tìm theo khoảng giá. */
    List<Book> findByPriceBetween(BigDecimal min, BigDecimal max);

    /** Tìm kết hợp: tham số nào null thì bỏ qua điều kiện đó. */
    @Query("""
            SELECT b FROM Book b
            WHERE (:title IS NULL OR LOWER(b.title) LIKE LOWER(CONCAT('%', :title, '%')))
              AND (:minPrice IS NULL OR b.price >= :minPrice)
              AND (:maxPrice IS NULL OR b.price <= :maxPrice)
            ORDER BY b.id
            """)
    List<Book> search(@Param("title") String title,
                      @Param("minPrice") BigDecimal minPrice,
                      @Param("maxPrice") BigDecimal maxPrice);

    @Modifying
    @Query("UPDATE Book b SET b.category = null WHERE b.category.id = :id")
    void clearCategory(@Param("id") Integer categoryId);

    @Modifying
    @Query("UPDATE Book b SET b.publisher = null WHERE b.publisher.id = :id")
    void clearPublisher(@Param("id") Integer publisherId);
}
