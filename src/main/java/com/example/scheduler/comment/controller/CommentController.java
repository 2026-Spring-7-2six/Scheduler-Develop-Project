package com.example.scheduler.comment.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.scheduler.comment.dto.CommentCreateRequestDto;
import com.example.scheduler.comment.dto.CommentResponseDto;
import com.example.scheduler.comment.service.CommentService;
import com.example.scheduler.common.SessionUtil;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping("/schedules/{scheduleId}/comments")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @PostMapping
    public ResponseEntity<CommentResponseDto> createComment(@PathVariable Integer scheduleId, @Valid @RequestBody CommentCreateRequestDto requestDto, HttpSession session) {
        Integer loginUserId = SessionUtil.getLoginUserId(session);
        CommentResponseDto responseDto = commentService.createComment(loginUserId, scheduleId, requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @GetMapping
    public ResponseEntity<List<CommentResponseDto>> getComments(@PathVariable Integer scheduleId) {
        List<CommentResponseDto> responses = commentService.getComments(scheduleId);
        return ResponseEntity.ok(responses);
    }
}
