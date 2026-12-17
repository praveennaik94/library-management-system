export interface Loan {
  id: number;
  userId: number;
  memberName: string;
  bookId: number;
  bookTitle: string;
  borrowDate: string;
  dueDate: string;
  returnDate: string | null;
  status: 'ACTIVE' | 'RETURNED';
  overdue: boolean;
}
