package com.library.management.controller;

import com.library.management.dto.BorrowRequest;
import com.library.management.dto.LoanResponse;
import com.library.management.dto.ReturnRequest;
import com.library.management.mapper.LoanMapper;
import com.library.management.service.LoanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;
    private final LoanMapper loanMapper;

    // Borrow a book
    @PostMapping("/borrow")
    public LoanResponse borrowBook(
            @Valid @RequestBody BorrowRequest request
    ) {

        return loanMapper.toResponse(
                loanService.borrowBook(
                        request.userId(),
                        request.bookId()
                )
        );
    }

    // Get member's active loans
    @GetMapping("/my/{userId}")
    public List<LoanResponse> getMyActiveLoans(
            @PathVariable Long userId
    ) {

        return loanService.getMyActiveLoans(userId)
                .stream()
                .map(loanMapper::toResponse)
                .toList();
    }

    // Get all active loans (librarian)
    @GetMapping("/active")
    public List<LoanResponse> getAllActiveLoans(
            @RequestParam Long userId) {

        return loanService.getAllActiveLoans(userId)
                .stream()
                .map(loanMapper::toResponse)
                .toList();
    }

    // Return a book
    @PutMapping("/{loanId}/return")
    public LoanResponse returnBook(
            @PathVariable Long loanId,
            @Valid @RequestBody ReturnRequest request
    ) {

        return loanMapper.toResponse(
                loanService.returnBook(
                        loanId,
                        request.userId()
                )
        );
    }
}