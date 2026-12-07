package com.example.scheduler.comment.dto;

import java.time.LocalDateTime;

import com.example.scheduler.comment.entity.Comment;

public record CommentResponseDto (
    Integer id,
    Integer scheduleId,
    String author,
    String content,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    public CommentResponseDto(Comment comment) {
        this(
            comment.getId(),
            comment.getSchedule().getId(),
            comment.getUser().getName(),
            comment.getContent(),
            comment.getCreatedAt(),
            comment.getUpdatedAt()
        );
    }
}