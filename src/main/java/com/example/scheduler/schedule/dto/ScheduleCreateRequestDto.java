package com.example.scheduler.schedule.dto;

import com.example.scheduler.schedule.entity.Schedule;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ScheduleCreateRequestDto(
    @NotBlank(message = "작성자명은 필수입니다.")
    @Size(max = 50, message = "작성자명은 50자 이내여야 합니다.")
    String author,

    @NotBlank(message = "제목은 필수입니다.")
    @Size(max = 100, message = "제목은 100자 이내여야 합니다.")
    String title,

    @NotBlank(message = "내용은 필수입니다.")
    @Size(max = 10000, message = "내용은 10,000자 이내로 작성해 주세요.")
    String content
) {
    public Schedule toEntity() {
        return new Schedule(author, title, content);
    }
}