package com.example.scheduler.user.exception;

public class UserHasSchedulesException extends RuntimeException {
    public UserHasSchedulesException(String message) {
        super(message);
    }
}