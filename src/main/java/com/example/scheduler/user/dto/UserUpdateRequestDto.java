package com.example.scheduler.user.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record UserUpdateRequestDto (
    @Size(max = 50, message = "유저명은 50자 이내여야 합니다.")
    String name,
    @Email(message = "올바른 이메일 형식이 아닙니다.")
    @Size(max = 100, message = "이메일은 100자 이내여야 합니다.")
    String email
) {
    @AssertTrue(message = "유저명 또는 이메일 중 하나는 입력해야 합니다.")
    public boolean isNameOrEmailProvided() {
        boolean hasName = name != null && !name.isBlank();
        boolean hasEmail = email != null && !email.isBlank();
        return hasName || hasEmail;
    }
}