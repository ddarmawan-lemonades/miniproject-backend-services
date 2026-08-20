package com.miniproject.bookservice.service;

import com.miniproject.bookservice.dto.AuthorBookCount;
import com.miniproject.bookservice.dto.BookDTO;
import com.miniproject.bookservice.model.Book;
import com.miniproject.bookservice.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public List<BookDTO> getAvailableBooksFormatted() {
        List<Book> availableBooks = bookRepository.findAvailableBooks();

        // Manipulasi Java Stream: Ubah judul menjadi UPPERCASE dan map ke DTO
        return availableBooks.stream()
                .map(book -> new BookDTO(
                        book.getTitle().toUpperCase(), // Manipulasi data
                        book.getAuthor(),
                        "AVAILABLE"
                ))
                .collect(Collectors.toList());
    }
    
    public List<AuthorBookCount> getBookCountByAuthor() {
        return bookRepository.countBooksByAuthor();
    }
}