package com.tracker.workout_tracker.exception;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Builder
public class ErrorResponse {
    private int status;
    private String error;
    private Map<String, String> details; // only populated for validation errors
    private LocalDateTime timestamp;
}