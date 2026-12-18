package com.example.bookstore.service;

import com.example.bookstore.entity.Book;
import com.example.bookstore.repository.BookRepository;
import com.example.bookstore.repository.CategoryRepository;
import com.example.bookstore.repository.PublisherRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;
    private final PublisherRepository publisherRepository;

    public BookService(BookRepository bookRepository,
                       CategoryRepository categoryRepository,
                       PublisherRepository publisherRepository) {
        this.bookRepository = bookRepository;
        this.categoryRepository = categoryRepository;
        this.publisherRepository = publisherRepository;
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public Book findById(Integer id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy sách id = " + id));
    }

    /** Tìm sách theo tiêu đề và/hoặc khoảng giá. Bỏ trống = không lọc theo tiêu chí đó. */
    public List<Book> search(String title, BigDecimal minPrice, BigDecimal maxPrice) {
        String t = StringUtils.hasText(title) ? title.trim() : null;
        return bookRepository.search(t, minPrice, maxPrice);
    }

    /**
     * Lưu sách. Form chỉ gửi lên id của category/publisher,
     * nên ở đây nạp lại entity thật từ DB (hoặc null nếu không chọn).
     */
    public Book save(Book book) {
        Integer categoryId = book.getCategory() != null ? book.getCategory().getId() : null;
        Integer publisherId = book.getPublisher() != null ? book.getPublisher().getId() : null;
        book.setCategory(categoryId == null ? null : categoryRepository.findById(categoryId).orElse(null));
        book.setPublisher(publisherId == null ? null : publisherRepository.findById(publisherId).orElse(null));
        return bookRepository.save(book);
    }

    public void deleteById(Integer id) {
        bookRepository.deleteById(id);
    }
}
