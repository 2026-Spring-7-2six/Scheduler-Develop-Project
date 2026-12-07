package com.example.scheduler.comment.dto;

import com.example.scheduler.comment.entity.Comment;
import com.example.scheduler.schedule.entity.Schedule;
import com.example.scheduler.user.entity.User;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CommentCreateRequestDto(
    @NotBlank(message = "내용은 필수입니다.")
    @Size(max = 10000, message = "내용은 10,000자 이내로 작성해 주세요.")
    String content
) {
    public Comment toEntity(User user, Schedule schedule) {
        return new Comment(content, user, schedule);
    } 
}
