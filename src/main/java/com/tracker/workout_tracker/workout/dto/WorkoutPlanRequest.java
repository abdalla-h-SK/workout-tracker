package com.tracker.workout_tracker.workout.dto;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
public class WorkoutPlanRequest {
    private String name;
    private String description;
    private String comments;
    private LocalDateTime scheduledAt;
    private List<WorkoutExerciseRequest> exercises;
}
