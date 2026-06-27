import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { UserResponse } from '../../shared/models/user.models';

@Injectable({
  providedIn: 'root',
})
export class UserService {
  constructor(private http: HttpClient){}

  getMe(){
    return this.http.get<UserResponse>("/users/me")
  }
  
}
