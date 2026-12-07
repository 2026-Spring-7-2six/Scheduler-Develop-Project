package com.example.scheduler.comment.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.scheduler.comment.dto.CommentCreateRequestDto;
import com.example.scheduler.comment.dto.CommentResponseDto;
import com.example.scheduler.comment.entity.Comment;
import com.example.scheduler.comment.exception.MaxCommentLimitException;
import com.example.scheduler.comment.repository.CommentRepository;
import com.example.scheduler.schedule.entity.Schedule;
import com.example.scheduler.schedule.exception.ScheduleNotFoundException;
import com.example.scheduler.schedule.repository.ScheduleRepository;
import com.example.scheduler.user.entity.User;
import com.example.scheduler.user.exception.UserNotFoundException;
import com.example.scheduler.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class CommentService {
    private final CommentRepository commentRepository;
    private final ScheduleRepository scheduleRepository;
    private final UserRepository userRepository;

    @Transactional 
    public CommentResponseDto createComment(Integer loginUserId, Integer scheduleId, CommentCreateRequestDto requestDto) {
        User user = userRepository.findById(loginUserId)
            .orElseThrow(() -> new UserNotFoundException("해당 유저가 존재하지 않습니다. ID: " + loginUserId));
        Schedule schedule = scheduleRepository.findById(scheduleId)
            .orElseThrow(() -> new ScheduleNotFoundException("해당 일정이 존재하지 않습니다. ID: " + scheduleId));
        if(commentRepository.countByScheduleId(scheduleId) >= 10) {
            throw new MaxCommentLimitException("댓글은 최대 10개까지만 작성할 수 있습니다.");
        }
        
        Comment comment = requestDto.toEntity(user, schedule);
        return new CommentResponseDto(commentRepository.save(comment));
    }

    @Transactional(readOnly = true)
    public List<CommentResponseDto> getComments(Integer scheduleId) {
        if (!scheduleRepository.existsById(scheduleId)) {
            throw new ScheduleNotFoundException("해당 일정이 존재하지 않습니다. ID: " + scheduleId);
        }
        return commentRepository.findByScheduleIdOrderByUpdatedAtDesc(scheduleId).stream()
            .map(CommentResponseDto::new)
            .toList();
    }
}
