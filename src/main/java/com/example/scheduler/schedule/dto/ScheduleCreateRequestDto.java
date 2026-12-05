package com.example.scheduler.schedule.dto;

import com.example.scheduler.schedule.entity.Schedule;

public record ScheduleCreateRequestDto(
    String author,
    String title,
    String content
) {
    public Schedule toEntity() {
        return new Schedule(author, title, content);
    }
}