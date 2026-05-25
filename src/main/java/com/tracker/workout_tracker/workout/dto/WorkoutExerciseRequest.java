package com.tracker.workout_tracker.workout.dto;

import lombok.Getter;

@Getter
public class WorkoutExerciseRequest {
    private Integer exerciseId;
    private Integer sets;
    private Integer reps;
    private Double weightKg;
    private Integer orderIndex;
}