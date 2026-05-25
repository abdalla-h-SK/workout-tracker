package com.tracker.workout_tracker.workout.dto;

import com.tracker.workout_tracker.workout.WorkoutStatus;
import lombok.Getter;

@Getter
public class WorkoutStatusRequest {
    private WorkoutStatus status;
}
