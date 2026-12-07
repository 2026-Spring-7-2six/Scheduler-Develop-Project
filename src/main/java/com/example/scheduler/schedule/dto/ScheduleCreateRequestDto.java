package com.example.scheduler.schedule.dto;

import com.example.scheduler.schedule.entity.Schedule;
import com.example.scheduler.user.entity.User;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ScheduleCreateRequestDto(
    @NotNull(message = "유저 ID는 필수입니다.")
    Integer userId,

    @NotBlank(message = "제목은 필수입니다.")
    @Size(max = 100, message = "제목은 100자 이내여야 합니다.")
    String title,

    @NotBlank(message = "내용은 필수입니다.")
    @Size(max = 10000, message = "내용은 10,000자 이내로 작성해 주세요.")
    String content
) {
    public Schedule toEntity(User user) {
        return new Schedule(user, title, content);
    }
}