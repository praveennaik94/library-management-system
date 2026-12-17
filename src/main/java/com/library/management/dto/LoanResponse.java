package com.library.management.dto;

import com.library.management.enums.LoanStatus;

import java.time.LocalDate;

public record LoanResponse(

        Long id,

        Long userId,

        String memberName,

        Long bookId,

        String bookTitle,

        LocalDate borrowDate,

        LocalDate dueDate,

        LocalDate returnDate,

        LoanStatus status,

        boolean overdue

) {
}