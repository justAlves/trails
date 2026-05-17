package com.alves.api.modules.user.dto;

import com.alves.api.modules.user.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record CreateUserRequest(@NotNull String name,@NotNull @Email String email) {
    public User toEntity(){
        User user = new User();
        user.setName(this.name());
        user.setEmail(this.email());
        return user;
    }
}
