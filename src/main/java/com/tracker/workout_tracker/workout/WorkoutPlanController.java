package com.tracker.workout_tracker.workout;

import com.tracker.workout_tracker.workout.dto.WorkoutPlanRequest;
import com.tracker.workout_tracker.workout.dto.WorkoutPlanResponse;
import com.tracker.workout_tracker.workout.dto.WorkoutStatusRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/workouts")
@RequiredArgsConstructor
public class WorkoutPlanController {

    private final WorkoutPlanService workoutPlanService;

    @PostMapping
    public ResponseEntity<WorkoutPlanResponse> createWorkoutPlan(
            @RequestBody @Valid WorkoutPlanRequest request,
            Authentication authentication
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(workoutPlanService.createWorkoutPlan(request, authentication.getName()));
    }

    @GetMapping
    public ResponseEntity<Page<WorkoutPlanResponse>> getWorkoutPlans(
            @RequestParam(required = false) WorkoutStatus status,
            @PageableDefault(size = 10, sort = "scheduledAt") Pageable pageable,
            Authentication authentication
    ) {
        return ResponseEntity.ok(
                workoutPlanService.getWorkoutPlans(status, pageable, authentication.getName())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkoutPlanResponse> getWorkoutPlanById(
            @PathVariable Integer id,
            Authentication authentication
    ) {
        return ResponseEntity.ok(
                workoutPlanService.getWorkoutPlanById(id, authentication.getName())
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkoutPlanResponse> updateWorkoutPlan(
            @PathVariable Integer id,
            @RequestBody @Valid WorkoutPlanRequest request,
            Authentication authentication
    ) {
        return ResponseEntity.ok(
                workoutPlanService.updateWorkoutPlan(id, request, authentication.getName())
        );
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<WorkoutPlanResponse> updateWorkoutStatus(
            @PathVariable Integer id,
            @RequestBody @Valid WorkoutStatusRequest request,
            Authentication authentication
    ) {
        return ResponseEntity.ok(
                workoutPlanService.updateWorkoutStatus(id, request.getStatus(), authentication.getName())
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkoutPlan(
            @PathVariable Integer id,
            Authentication authentication
    ) {
        workoutPlanService.deleteWorkoutPlan(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}