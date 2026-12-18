package com.example.bookstore.controller;

import com.example.bookstore.entity.Publisher;
import com.example.bookstore.service.PublisherService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/publishers")
public class PublisherController {

    private final PublisherService publisherService;

    public PublisherController(PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("publishers", publisherService.findAll());
        return "publisher/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("publisher", new Publisher());
        return "publisher/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Integer id, Model model) {
        model.addAttribute("publisher", publisherService.findById(id));
        return "publisher/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("publisher") Publisher publisher,
                       BindingResult result, RedirectAttributes ra) {
        if (result.hasErrors()) {
            return "publisher/form";
        }
        publisherService.save(publisher);
        ra.addFlashAttribute("message", "Đã lưu nhà xuất bản \"" + publisher.getName() + "\"");
        return "redirect:/publishers";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        publisherService.deleteById(id);
        ra.addFlashAttribute("message", "Đã xoá nhà xuất bản id = " + id);
        return "redirect:/publishers";
    }
}
