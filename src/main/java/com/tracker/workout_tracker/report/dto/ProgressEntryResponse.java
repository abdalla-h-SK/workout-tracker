package com.tracker.workout_tracker.report.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@Builder
public class ProgressEntryResponse {
    private LocalDate date;
    private Double maxWeightKg;
    private Integer totalVolume;
}