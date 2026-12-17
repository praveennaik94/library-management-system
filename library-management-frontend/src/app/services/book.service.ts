import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ApiService } from './api.service';
import { Book } from '../models/book.model';

@Injectable({
  providedIn: 'root'
})
export class BookService {

  constructor(private api: ApiService) {}

  getAllBooks(): Observable<Book[]> {
    return this.api.get<Book[]>('/books');
  }

  getAvailableBooks(): Observable<Book[]> {
    return this.api.get<Book[]>('/books/available');
  }

  searchBooks(keyword: string): Observable<Book[]> {
    return this.api.get<Book[]>(
      `/books/search?keyword=${encodeURIComponent(keyword)}`
    );
  }

  getBookById(id: number): Observable<Book> {
    return this.api.get<Book>(`/books/${id}`);
  }
}
