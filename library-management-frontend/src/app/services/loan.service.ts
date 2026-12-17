import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ApiService } from './api.service';
import { Loan } from '../models/loan.model';

@Injectable({
  providedIn: 'root'
})
export class LoanService {

  constructor(private api: ApiService) {}

  borrowBook(userId: number, bookId: number): Observable<Loan> {
    return this.api.post<Loan>('/loans/borrow', {
      userId,
      bookId
    });
  }

  getMyLoans(userId: number): Observable<Loan[]> {
    return this.api.get<Loan[]>(`/loans/my/${userId}`);
  }

  getAllActiveLoans(librarianId: number): Observable<Loan[]> {
    return this.api.get<Loan[]>(
      `/loans/active?userId=${librarianId}`
    );
  }

  returnBook(loanId: number, userId: number): Observable<Loan> {
    return this.api.put<Loan>(`/loans/${loanId}/return`, {
      userId
    });
  }
}
