package com.tracker.workout_tracker.log.dto;

import com.tracker.workout_tracker.exercise.MuscleGroup;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class LogEntryResponse {
    private Integer id;
    private Integer exerciseId;
    private String exerciseName;
    private MuscleGroup muscleGroup;
    private Integer setsDone;
    private Integer repsDone;
    private Double weightKg;
    private String notes;
}