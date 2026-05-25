package com.tracker.workout_tracker.log;

import com.tracker.workout_tracker.log.dto.WorkoutLogRequest;
import com.tracker.workout_tracker.log.dto.WorkoutLogResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workouts")
@RequiredArgsConstructor
public class WorkoutLogController {

    private final WorkoutLogService workoutLogService;

    @PostMapping("/{workoutPlanId}/log")
    public ResponseEntity<WorkoutLogResponse> logWorkout(
            @PathVariable Integer workoutPlanId,
            @RequestBody @Valid WorkoutLogRequest request,

            Authentication authentication
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(workoutLogService.logWorkout(workoutPlanId, request, authentication.getName()));
    }

    @GetMapping("/{workoutPlanId}/logs")
    public ResponseEntity<List<WorkoutLogResponse>> getLogsForPlan(
            @PathVariable Integer workoutPlanId,
            Authentication authentication
    ) {
        return ResponseEntity.ok(
                workoutLogService.getLogsForPlan(workoutPlanId, authentication.getName())
        );
    }

    @GetMapping("/logs")
    public ResponseEntity<Page<WorkoutLogResponse>> getAllLogs(
            @PageableDefault(size = 10, sort = "completedAt") Pageable pageable,
            Authentication authentication
    ) {
        return ResponseEntity.ok(
                workoutLogService.getAllLogs(pageable, authentication.getName())
        );
    }
}