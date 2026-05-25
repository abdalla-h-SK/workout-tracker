package com.tracker.workout_tracker.workout.dto;

import com.tracker.workout_tracker.exercise.MuscleGroup;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class WorkoutExerciseResponse {
    private Integer id;
    private Integer exerciseId;
    private String exerciseName;
    private MuscleGroup muscleGroup;
    private Integer sets;
    private Integer reps;
    private Double weightKg;
    private Integer orderIndex;
}