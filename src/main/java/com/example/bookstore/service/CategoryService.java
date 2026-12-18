package com.example.bookstore.service;

import com.example.bookstore.entity.Category;
import com.example.bookstore.repository.BookRepository;
import com.example.bookstore.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final BookRepository bookRepository;

    public CategoryService(CategoryRepository categoryRepository, BookRepository bookRepository) {
        this.categoryRepository = categoryRepository;
        this.bookRepository = bookRepository;
    }

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Category findById(Integer id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy thể loại id = " + id));
    }

    public Category save(Category category) {
        return categoryRepository.save(category);
    }

    /** Xoá thể loại; các sách thuộc thể loại này được gỡ liên kết (category_id = NULL). */
    @Transactional
    public void deleteById(Integer id) {
        bookRepository.clearCategory(id);
        categoryRepository.deleteById(id);
    }
}
