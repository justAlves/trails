import { CommonModule } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../../core/services/auth';
import { Router, RouterLink } from '@angular/router';
import { LoginRequest } from '../../../shared/models/user.models';
import { LucideAngularModule } from 'lucide-angular';
import { toast } from 'ngx-sonner';

@Component({
  selector: 'app-login',
  imports: [CommonModule, ReactiveFormsModule, LucideAngularModule, RouterLink],
  templateUrl: './login.html',
  styleUrl: './login.scss',
  standalone: true,
})
export class LoginComponent {
  private fb = inject(FormBuilder)
  private authService = inject(AuthService);
  private router = inject(Router);

  isSending = signal(false)
  
  form = this.fb.group({
    email: ['', [Validators.email, Validators.required]],
    password: ['', Validators.required]
  })

  handleSubmit(){
    if(this.form.invalid) return

    this.isSending.set(true)

    const { email, password } = this.form.value as LoginRequest

    this.authService.login({
      email,
      password
    }).subscribe({
      next: ({ token }) => {
        this.authService.saveToken(token)
        this.isSending.set(false)
        this.router.navigate(['/dashboard'])
      },
      error: (data) => {
        toast.error(data.error.message)
        this.isSending.set(false)
      },
    })

  }
}
