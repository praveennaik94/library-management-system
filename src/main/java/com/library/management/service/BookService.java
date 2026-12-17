package com.library.management.service;

import com.library.management.entity.Book;
import com.library.management.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    // Get all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Get book by ID
    public Book getBookById(Long id) {

        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found with ID: " + id)
                );
    }

    // Search books by title or author
    public List<Book> searchBooks(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return getAllBooks();
        }

        return bookRepository
                .findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
                        keyword,
                        keyword
                );
    }

    // Get available books
    public List<Book> getAvailableBooks() {

        return bookRepository.findByAvailableCopiesGreaterThan(0);
    }
}