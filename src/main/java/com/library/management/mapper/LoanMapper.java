package com.library.management.mapper;

import com.library.management.dto.LoanResponse;
import com.library.management.entity.Loan;
import com.library.management.enums.LoanStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class LoanMapper {

    public LoanResponse toResponse(Loan loan) {

        boolean overdue =
                loan.getStatus() == LoanStatus.ACTIVE &&
                        loan.getDueDate().isBefore(LocalDate.now());

        return new LoanResponse(

                loan.getId(),

                loan.getUser().getId(),

                loan.getUser().getName(),

                loan.getBook().getId(),

                loan.getBook().getTitle(),

                loan.getBorrowDate(),

                loan.getDueDate(),

                loan.getReturnDate(),

                loan.getStatus(),

                overdue
        );
    }
}