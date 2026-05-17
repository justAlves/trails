package com.alves.api.modules.user.dto;

import com.alves.api.modules.user.User;

import java.time.LocalDateTime;

public record UserResponse(String id, String name, String email, LocalDateTime createdAt) {
    public static UserResponse from (User user){
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCreatedAt()
        );
    }
}
