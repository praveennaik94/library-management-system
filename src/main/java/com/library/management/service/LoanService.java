package com.library.management.service;

import com.library.management.entity.Book;
import com.library.management.entity.Loan;
import com.library.management.entity.User;
import com.library.management.enums.LoanStatus;
import com.library.management.enums.Role;
import com.library.management.repository.BookRepository;
import com.library.management.repository.LoanRepository;
import com.library.management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanService {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final LoanRepository loanRepository;

    // Borrow a book
    @Transactional
    public Loan borrowBook(Long userId, Long bookId) {

        // 1. Lock and fetch user
        User user = userRepository.findByIdForUpdate(userId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "User not found"
                        ));

        // 2. Check user role
        if (user.getRole() != Role.MEMBER) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Only members can borrow books"
            );
        }

        // 3. Check borrowing limit
        long activeLoans = loanRepository
                .countByUser_IdAndStatus(userId, LoanStatus.ACTIVE);

        if (activeLoans >= 3) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Borrowing limit reached. Maximum 3 active loans allowed."
            );
        }

        // 4. Lock and fetch book
        Book book = bookRepository.findByIdForUpdate(bookId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Book not found"
                        ));

        // 5. Check availability
        if (book.getAvailableCopies() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Book is no longer available"
            );
        }

        // 6. Calculate dates
        LocalDate borrowDate = LocalDate.now();

        LocalDate dueDate = borrowDate.plusDays(14);

        // 7. Create loan
        Loan loan = Loan.builder()
                .user(user)
                .book(book)
                .borrowDate(borrowDate)
                .dueDate(dueDate)
                .status(LoanStatus.ACTIVE)
                .build();

        // 8. Decrease available copies
        book.setAvailableCopies(book.getAvailableCopies() - 1);

        // 9. Save book
        bookRepository.save(book);

        // 10. Save loan
        return loanRepository.save(loan);
    }

    // Return a book
    @Transactional
    public Loan returnBook(Long loanId, Long currentUserId) {

        // Fetch and lock user
        User user = userRepository.findByIdForUpdate(currentUserId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "User not found"
                        ));

        // Fetch loan
        Loan loan = loanRepository.findByIdForUpdate(loanId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Loan not found"
                        ));

        // Only members can return their own books
        if (user.getRole() == Role.MEMBER &&
                !loan.getUser().getId().equals(currentUserId)) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You can only return your own borrowed books"
            );
        }

        // Check loan status
        if (loan.getStatus() != LoanStatus.ACTIVE) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Book has already been returned"
            );
        }

        // Lock book
        Book book = bookRepository.findByIdForUpdate(
                loan.getBook().getId()
        ).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Book not found"
                ));

        // Update loan
        loan.setStatus(LoanStatus.RETURNED);
        loan.setReturnDate(LocalDate.now());

        // Increase availability
        book.setAvailableCopies(book.getAvailableCopies() + 1);

        bookRepository.save(book);

        return loanRepository.save(loan);
    }

    // Get member's active loans
    @Transactional(readOnly = true)
    public List<Loan> getMyActiveLoans(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        if (user.getRole() != Role.MEMBER) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Only members can view their borrowed books");
        }

        return loanRepository.findByUser_IdAndStatusOrderByDueDateAsc(
                userId, LoanStatus.ACTIVE);
    }

    // Get all active loans for librarian
    @Transactional(readOnly = true)
    public List<Loan> getAllActiveLoans(Long librarianId) {

        User user = userRepository.findById(librarianId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        if (user.getRole() != Role.LIBRARIAN) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Only librarians can view all active loans");
        }

        return loanRepository.findByStatusOrderByDueDateAsc(
                LoanStatus.ACTIVE);
    }


}