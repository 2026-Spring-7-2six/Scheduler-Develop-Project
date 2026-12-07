package com.example.scheduler.schedule.dto;

import java.time.LocalDateTime;

import com.example.scheduler.schedule.entity.Schedule;

public record SchedulePageResponseDto(
        Integer id,
        String title,
        String content,
        int commentCount,
        String userName,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static SchedulePageResponseDto from(Schedule schedule, int commentCount) {
        return new SchedulePageResponseDto(
                schedule.getId(),
                schedule.getTitle(),
                schedule.getContent(),
                commentCount,
                schedule.getUser().getName(),
                schedule.getCreatedAt(),
                schedule.getUpdatedAt()
        );
    }
}