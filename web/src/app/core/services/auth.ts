import { HttpClient } from '@angular/common/http';
import { computed, Injectable, signal } from '@angular/core';
import { AuthResponse, LoginRequest, RegisterRequest } from '../../shared/models/user.models';

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  constructor(
    private http: HttpClient
  ){}

  private token = signal<string | null>(localStorage.getItem("@trails/token"))

  isAuthenticated = computed(() => !!this.token())
  
  login(data: LoginRequest){
    return this.http.post<AuthResponse>("/auth/login", data)
  }

  register(data: RegisterRequest){
    return this.http.post<AuthResponse>("/auth/register", data)
  }

  saveToken(token: string){
    this.token.set(token)
    localStorage.setItem("@trails/token", token)
  }

  getToken(){
    return this.token() ?? localStorage.getItem("@trails/token")
  }

  logout(){
    this.token.set(null)
    localStorage.removeItem("@trails/token")
  }
}
