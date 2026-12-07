package com.example.scheduler.comment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.scheduler.comment.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Integer> {
    int countByScheduleId(Integer scheduleId);
    List<Comment> findByScheduleIdOrderByUpdatedAtDesc(Integer scheduleId);
}