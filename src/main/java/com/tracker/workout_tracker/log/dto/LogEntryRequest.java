package com.tracker.workout_tracker.log.dto;

import lombok.Getter;

@Getter
public class LogEntryRequest {
    private Integer exerciseId;
    private Integer setsDone;
    private Integer repsDone;
    private Double weightKg;
    private String notes;
}