package com.tracker.workout_tracker.report.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SummaryReportResponse {
    private Integer totalWorkouts;
    private Double totalVolumeKg;
    private String mostFrequentExercise;
    private Integer currentStreak;
}