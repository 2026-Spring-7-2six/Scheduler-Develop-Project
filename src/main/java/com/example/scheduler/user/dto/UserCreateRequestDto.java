package com.example.scheduler.user.dto;

import com.example.scheduler.user.entity.User;

public record UserCreateRequestDto(    
    String name,
    String email
) {
    public User toEntity( ) {
        return new User(this.name, this.email);
    }
}