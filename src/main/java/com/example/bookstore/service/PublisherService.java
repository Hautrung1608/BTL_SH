package com.example.bookstore.service;

import com.example.bookstore.entity.Publisher;
import com.example.bookstore.repository.BookRepository;
import com.example.bookstore.repository.PublisherRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class PublisherService {

    private final PublisherRepository publisherRepository;
    private final BookRepository bookRepository;

    public PublisherService(PublisherRepository publisherRepository, BookRepository bookRepository) {
        this.publisherRepository = publisherRepository;
        this.bookRepository = bookRepository;
    }

    public List<Publisher> findAll() {
        return publisherRepository.findAll();
    }

    public Publisher findById(Integer id) {
        return publisherRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy nhà xuất bản id = " + id));
    }

    public Publisher save(Publisher publisher) {
        return publisherRepository.save(publisher);
    }

    /** Xoá NXB; các sách của NXB này được gỡ liên kết (author_id = NULL). */
    @Transactional
    public void deleteById(Integer id) {
        bookRepository.clearPublisher(id);
        publisherRepository.deleteById(id);
    }
}
