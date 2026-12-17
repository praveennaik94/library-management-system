import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { UserService } from '../../services/user.service';
import { User } from '../../models/user.model';
import { Router } from '@angular/router';

@Component({
  selector: 'app-user-selection',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './user-selection.html',
  styleUrl: './user-selection.css'
})
export class UserSelection implements OnInit {

  users: User[] = [];
  selectedUser: User | null = null;

  constructor(
    private userService: UserService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loadUsers();
  }

  loadUsers(): void {
    this.userService.getAllUsers().subscribe({
      next: (data) => {
        this.users = data;
      },
      error: (error) => {
        console.error('Error loading users:', error);
      }
    });
  }

  selectUser(user: User): void {
    localStorage.setItem('selectedUser', JSON.stringify(user));

    if (user.role === 'MEMBER') {
      this.router.navigate(['/member']);
    } else {
      this.router.navigate(['/librarian']);
    }
  }

  logout(): void {
    this.selectedUser = null;
  }
}
