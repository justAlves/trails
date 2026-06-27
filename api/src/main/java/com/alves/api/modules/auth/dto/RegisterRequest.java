package com.alves.api.modules.auth.dto;

import com.alves.api.modules.user.Role;
import com.alves.api.modules.user.User;
import com.alves.api.shared.util.StrongPassword;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(
        @NotBlank String name,
        @NotBlank @Email String email,
        @StrongPassword String password
) {
    public User toEntity(String hashPassword){
        User user = new User();
        user.setName(this.name());
        user.setEmail(this.email());
        user.setPassword(hashPassword);
        user.setRole(Role.USER);
        return user;
    }
}
