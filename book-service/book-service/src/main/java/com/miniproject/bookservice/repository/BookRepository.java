package com.miniproject.bookservice.repository;

import com.miniproject.bookservice.dto.AuthorBookCount;
import com.miniproject.bookservice.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
    @Query(value = "SELECT * FROM books WHERE is_available = true", nativeQuery = true)
    List<Book> findAvailableBooks();
    
    @Query(value = "SELECT author, COUNT(id) as totalBooks FROM books GROUP BY author", nativeQuery = true)
    List<AuthorBookCount> countBooksByAuthor();
}