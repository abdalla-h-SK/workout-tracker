package com.tracker.workout_tracker.log.dto;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
public class WorkoutLogRequest {
    private LocalDateTime completedAt;
    private String notes;
    private List<LogEntryRequest> entries;
}