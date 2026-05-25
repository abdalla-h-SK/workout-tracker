package com.tracker.workout_tracker.log.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
public class WorkoutLogResponse {
    private Integer id;
    private Integer workoutPlanId;
    private String workoutPlanName;
    private LocalDateTime completedAt;
    private String notes;
    private LocalDateTime createdAt;
    private List<LogEntryResponse> entries;
}