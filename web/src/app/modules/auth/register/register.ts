import { CommonModule } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { LucideAngularModule } from 'lucide-angular';
import { AuthService } from '../../../core/services/auth';
import { RegisterRequest } from '../../../shared/models/user.models';
import { toast } from 'ngx-sonner';

@Component({
  selector: 'app-register',
  imports: [CommonModule, ReactiveFormsModule, LucideAngularModule, RouterLink],
  templateUrl: './register.html',
  styleUrl: './register.scss',
})
export class RegisterComponent {
   private fb = inject(FormBuilder)
  private authService = inject(AuthService);
  private router = inject(Router);

  isSending = signal(false)
  
  form = this.fb.group({
    name: ['', Validators.required],
    email: ['', [Validators.email, Validators.required]],
    password: ['', Validators.required],
    confirmPassword: ['', Validators.required]
  })

  handleSubmit(){
    if(this.form.invalid) return

    if(this.form.value.confirmPassword !== this.form.value.password){
      toast.error('Passwords doesnt match!')
      return
    }

    this.isSending.set(true)

    const { email, password, name } = this.form.value as RegisterRequest

    this.authService.register({
      name,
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
