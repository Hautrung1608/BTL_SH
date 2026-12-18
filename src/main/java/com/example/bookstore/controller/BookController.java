package com.example.bookstore.controller;

import com.example.bookstore.entity.Book;
import com.example.bookstore.entity.Category;
import com.example.bookstore.entity.Publisher;
import com.example.bookstore.service.BookService;
import com.example.bookstore.service.CategoryService;
import com.example.bookstore.service.PublisherService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final CategoryService categoryService;
    private final PublisherService publisherService;

    public BookController(BookService bookService,
                          CategoryService categoryService,
                          PublisherService publisherService) {
        this.bookService = bookService;
        this.categoryService = categoryService;
        this.publisherService = publisherService;
    }

    /** Hiển thị toàn bộ sách, hoặc kết quả tìm kiếm theo tiêu đề / giá. */
    @GetMapping
    public String list(@RequestParam(required = false) String title,
                       @RequestParam(required = false) BigDecimal minPrice,
                       @RequestParam(required = false) BigDecimal maxPrice,
                       Model model) {
        boolean searching = (title != null && !title.isBlank()) || minPrice != null || maxPrice != null;
        model.addAttribute("books", searching
                ? bookService.search(title, minPrice, maxPrice)
                : bookService.findAll());
        model.addAttribute("title", title);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);
        model.addAttribute("searching", searching);
        return "book/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        Book book = new Book();
        book.setQuantity(0);
        book.setPrice(BigDecimal.ZERO);
        return showForm(book, model);
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Integer id, Model model) {
        return showForm(bookService.findById(id), model);
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("book") Book book,
                       BindingResult result, Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            return showForm(book, model);
        }
        bookService.save(book);
        ra.addFlashAttribute("message", "Đã lưu sách \"" + book.getTitle() + "\"");
        return "redirect:/books";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        bookService.deleteById(id);
        ra.addFlashAttribute("message", "Đã xoá sách id = " + id);
        return "redirect:/books";
    }

    private String showForm(Book book, Model model) {
        // Form bind vào category.id / publisher.id nên cần object rỗng thay vì null
        if (book.getCategory() == null) book.setCategory(new Category());
        if (book.getPublisher() == null) book.setPublisher(new Publisher());
        model.addAttribute("book", book);
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("publishers", publisherService.findAll());
        return "book/form";
    }
}
