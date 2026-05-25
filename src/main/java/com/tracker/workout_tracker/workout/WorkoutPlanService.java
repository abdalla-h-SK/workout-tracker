package com.tracker.workout_tracker.workout;

import com.tracker.workout_tracker.exercise.Exercise;
import com.tracker.workout_tracker.exercise.ExerciseRepository;
import com.tracker.workout_tracker.workout.dto.WorkoutExerciseRequest;
import com.tracker.workout_tracker.workout.dto.WorkoutExerciseResponse;
import com.tracker.workout_tracker.workout.dto.WorkoutPlanRequest;
import com.tracker.workout_tracker.workout.dto.WorkoutPlanResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkoutPlanService {

    private final WorkoutPlanRepository workoutPlanRepository;
    private final ExerciseRepository exerciseRepository;

    public WorkoutPlanResponse createWorkoutPlan(WorkoutPlanRequest request, String currentUserEmail) {
        WorkoutPlan plan = WorkoutPlan.builder()
                .name(request.getName())
                .description(request.getDescription())
                .comments(request.getComments())
                .scheduledAt(request.getScheduledAt())
                .status(WorkoutStatus.PENDING)
                .build();

        List<WorkoutExercise> exercises = buildWorkoutExercises(request.getExercises(), plan);
        plan.setWorkoutExercises(exercises);

        WorkoutPlan saved = workoutPlanRepository.save(plan);
        return toResponse(saved);
    }

    public Page<WorkoutPlanResponse> getWorkoutPlans(WorkoutStatus status, Pageable pageable, String currentUserEmail) {
        Page<WorkoutPlan> plans = (status != null)
                ? workoutPlanRepository.findByCreatedByAndStatus(currentUserEmail, status, pageable)
                : workoutPlanRepository.findByCreatedBy(currentUserEmail, pageable);

        return plans.map(this::toResponse);
    }

    public WorkoutPlanResponse getWorkoutPlanById(Integer id, String currentUserEmail) {
        WorkoutPlan plan = findOwnedPlanOrThrow(id, currentUserEmail);
        return toResponse(plan);
    }

    public WorkoutPlanResponse updateWorkoutPlan(Integer id, WorkoutPlanRequest request, String currentUserEmail) {
        WorkoutPlan plan = findOwnedPlanOrThrow(id, currentUserEmail);

        plan.setName(request.getName());
        plan.setDescription(request.getDescription());
        plan.setComments(request.getComments());
        plan.setScheduledAt(request.getScheduledAt());

        plan.getWorkoutExercises().clear();
        List<WorkoutExercise> updatedExercises = buildWorkoutExercises(request.getExercises(), plan);
        plan.getWorkoutExercises().addAll(updatedExercises);

        WorkoutPlan saved = workoutPlanRepository.save(plan);
        return toResponse(saved);
    }

    public WorkoutPlanResponse updateWorkoutStatus(Integer id, WorkoutStatus status, String currentUserEmail) {
        WorkoutPlan plan = findOwnedPlanOrThrow(id, currentUserEmail);
        plan.setStatus(status);
        return toResponse(workoutPlanRepository.save(plan));
    }

    public void deleteWorkoutPlan(Integer id, String currentUserEmail) {
        WorkoutPlan plan = findOwnedPlanOrThrow(id, currentUserEmail);
        workoutPlanRepository.delete(plan);
    }

    // --- helpers ---

    private WorkoutPlan findOwnedPlanOrThrow(Integer id, String currentUserEmail) {
        return workoutPlanRepository.findByIdAndCreatedBy(id, currentUserEmail)
                .orElseThrow(() -> new EntityNotFoundException("Workout plan not found with id: " + id));
    }

    private List<WorkoutExercise> buildWorkoutExercises(List<WorkoutExerciseRequest> requests, WorkoutPlan plan) {
        return requests.stream().map(req -> {
            Exercise exercise = exerciseRepository.findById(req.getExerciseId())
                    .orElseThrow(() -> new EntityNotFoundException("Exercise not found with id: " + req.getExerciseId()));
            return WorkoutExercise.builder()
                    .workoutPlan(plan)
                    .exercise(exercise)
                    .sets(req.getSets())
                    .reps(req.getReps())
                    .weightKg(req.getWeightKg())
                    .orderIndex(req.getOrderIndex())
                    .build();
        }).toList();
    }

    private WorkoutExerciseResponse toExerciseResponse(WorkoutExercise we) {
        return WorkoutExerciseResponse.builder()
                .id(we.getId())
                .exerciseId(we.getExercise().getId())
                .exerciseName(we.getExercise().getName())
                .muscleGroup(we.getExercise().getMuscleGroup())
                .sets(we.getSets())
                .reps(we.getReps())
                .weightKg(we.getWeightKg())
                .orderIndex(we.getOrderIndex())
                .build();
    }

    private WorkoutPlanResponse toResponse(WorkoutPlan plan) {
        return WorkoutPlanResponse.builder()
                .id(plan.getId())
                .name(plan.getName())
                .description(plan.getDescription())
                .comments(plan.getComments())
                .status(plan.getStatus())
                .scheduledAt(plan.getScheduledAt())
                .createdAt(plan.getCreatedAt())
                .updatedAt(plan.getUpdatedAt())
                .exercises(plan.getWorkoutExercises().stream()
                        .sorted(Comparator.comparingInt(WorkoutExercise::getOrderIndex))
                        .map(this::toExerciseResponse)
                        .toList())
                .build();
    }
}