package com.tracker.workout_tracker.exercise.dto;

import com.tracker.workout_tracker.exercise.ExerciseCategory;
import com.tracker.workout_tracker.exercise.MuscleGroup;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ExerciseResponse {
    private Integer id;
    private String name;
    private String description;
    private ExerciseCategory category;
    private MuscleGroup muscleGroup;
}