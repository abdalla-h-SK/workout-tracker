package com.tracker.workout_tracker.report.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ProgressReportResponse {
    private Integer exerciseId;
    private String exerciseName;
    private List<ProgressEntryResponse> entries;
}
