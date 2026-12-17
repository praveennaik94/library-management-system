package com.library.management.repository;

import com.library.management.entity.Loan;
import com.library.management.enums.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    // Count active loans belonging to a member
    long countByUser_IdAndStatus(Long userId, LoanStatus status);

    // Find loans belonging to a particular member
    List<Loan> findByUser_IdAndStatusOrderByDueDateAsc(
            Long userId,
            LoanStatus status
    );

    // Find all loans with a particular status
    List<Loan> findByStatusOrderByDueDateAsc(LoanStatus status);

    // Find active loans for a particular book
    long countByBook_IdAndStatus(Long bookId, LoanStatus status);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT l FROM Loan l WHERE l.id = :id")
    Optional<Loan> findByIdForUpdate(@Param("id") Long id);

}