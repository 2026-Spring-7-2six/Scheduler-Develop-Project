package com.example.scheduler.comment.exception;

public class MaxCommentLimitException extends RuntimeException {
    public MaxCommentLimitException(String message) {
        super(message);
    }
}