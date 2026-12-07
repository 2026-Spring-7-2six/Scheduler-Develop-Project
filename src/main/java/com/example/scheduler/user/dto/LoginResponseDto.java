package com.example.scheduler.user.dto;

import com.example.scheduler.user.entity.User;

public record LoginResponseDto (
    Integer id
) {
    public LoginResponseDto(User user) {
        this(
            user.getId()
        );
    }
}