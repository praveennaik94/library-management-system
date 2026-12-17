package com.library.management.controller;

import com.library.management.dto.BookResponse;
import com.library.management.mapper.BookMapper;
import com.library.management.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;
    private final BookMapper bookMapper;

    // Get all books
    @GetMapping
    public List<BookResponse> getAllBooks() {

        return bookService.getAllBooks()
                .stream()
                .map(bookMapper::toResponse)
                .toList();
    }

    // Get book by ID
    @GetMapping("/{id}")
    public BookResponse getBookById(@PathVariable Long id) {

        return bookMapper.toResponse(
                bookService.getBookById(id)
        );
    }

    // Search books by title or author
    @GetMapping("/search")
    public List<BookResponse> searchBooks(
            @RequestParam String keyword
    ) {

        return bookService.searchBooks(keyword)
                .stream()
                .map(bookMapper::toResponse)
                .toList();
    }

    // Get available books
    @GetMapping("/available")
    public List<BookResponse> getAvailableBooks() {

        return bookService.getAvailableBooks()
                .stream()
                .map(bookMapper::toResponse)
                .toList();
    }
}