package com.example.scheduler.user.dto;

import java.time.LocalDateTime;

import com.example.scheduler.user.entity.User;

public record UserResponseDto(
    Integer id,
    String name,
    String email,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    public UserResponseDto(User user) {
        this(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getCreatedAt(),
            user.getUpdatedAt()
        );
    }    
}