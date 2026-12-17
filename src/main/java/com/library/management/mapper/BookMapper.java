package com.library.management.mapper;

import com.library.management.dto.BookResponse;
import com.library.management.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public BookResponse toResponse(Book book) {

        return new BookResponse(

                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getTotalCopies(),
                book.getAvailableCopies()

        );
    }
}