package com.miniproject.bookservice.controller;

import com.miniproject.bookservice.dto.AuthorBookCount;
import com.miniproject.bookservice.dto.BookDTO;
import com.miniproject.bookservice.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/available")
    public List<BookDTO> getAvailableBooks() {
        return bookService.getAvailableBooksFormatted();
    }
    
    @GetMapping("/author-summary")
    public List<AuthorBookCount> getAuthorSummary() {
        return bookService.getBookCountByAuthor();
    }
}