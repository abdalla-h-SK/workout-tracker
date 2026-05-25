package com.tracker.workout_tracker.workout.dto;

import com.tracker.workout_tracker.workout.WorkoutStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
public class WorkoutPlanResponse {
    private Integer id;
    private String name;
    private String description;
    private String comments;
    private WorkoutStatus status;
    private LocalDateTime scheduledAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<WorkoutExerciseResponse> exercises;
}