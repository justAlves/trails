import { Component, inject, OnInit, signal } from '@angular/core';
import { UserService } from '../../core/services/user';
import { UserResponse } from '../../shared/models/user.models';
import { AuthService } from '../../core/services/auth';
import { Router } from '@angular/router';

@Component({
  selector: 'app-dashboard',
  imports: [],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.scss',
})
export class DashboardComponent implements OnInit{

  private userService = inject(UserService)
  private authService = inject(AuthService)
  private router = inject(Router)
  user = signal<UserResponse | null>(null)
  isLoading = signal<boolean>(false)

  ngOnInit(): void {
    this.isLoading.set(true)
    this.userService.getMe().subscribe({
      next: (data) => {
        this.user.set(data)
        this.isLoading.set(false)
      },
      error: (err) => {
        console.log(err)
      }
    })
  }

  handleLogout(){
    this.authService.logout()
    this.router.navigate(['/login'])
  }
}
