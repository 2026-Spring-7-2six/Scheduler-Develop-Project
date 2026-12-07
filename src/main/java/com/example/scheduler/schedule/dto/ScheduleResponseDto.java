package com.example.scheduler.schedule.dto;

import java.time.LocalDateTime;

import com.example.scheduler.schedule.entity.Schedule;

public record ScheduleResponseDto (
    Integer id,
    String author,
    String title,
    String content,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {    
    public ScheduleResponseDto(Schedule schedule) {
        this(
            schedule.getId(),
            schedule.getUser().getName(),
            schedule.getTitle(),
            schedule.getContent(),
            schedule.getCreatedAt(),
            schedule.getUpdatedAt()
        );
    }
}