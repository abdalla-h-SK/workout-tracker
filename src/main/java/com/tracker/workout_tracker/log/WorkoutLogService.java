package com.tracker.workout_tracker.log;

import com.tracker.workout_tracker.exercise.Exercise;
import com.tracker.workout_tracker.exercise.ExerciseRepository;
import com.tracker.workout_tracker.log.dto.LogEntryRequest;
import com.tracker.workout_tracker.log.dto.LogEntryResponse;
import com.tracker.workout_tracker.log.dto.WorkoutLogRequest;
import com.tracker.workout_tracker.log.dto.WorkoutLogResponse;
import com.tracker.workout_tracker.workout.WorkoutPlan;
import com.tracker.workout_tracker.workout.WorkoutPlanRepository;
import com.tracker.workout_tracker.workout.WorkoutStatus;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkoutLogService {

    private final WorkoutLogRepository workoutLogRepository;
    private final WorkoutPlanRepository workoutPlanRepository;
    private final ExerciseRepository exerciseRepository;

    public WorkoutLogResponse logWorkout(Integer workoutPlanId, WorkoutLogRequest request, String currentUserEmail) {
        WorkoutPlan plan = workoutPlanRepository.findByIdAndCreatedBy(workoutPlanId, currentUserEmail)
                .orElseThrow(() -> new EntityNotFoundException("Workout plan not found with id: " + workoutPlanId));

        WorkoutLog log = WorkoutLog.builder()
                .workoutPlan(plan)
                .completedAt(request.getCompletedAt())
                .notes(request.getNotes())
                .build();

        List<LogEntry> entries = buildLogEntries(request.getEntries(), log);
        log.setLogEntries(entries);

        plan.setStatus(WorkoutStatus.COMPLETED);
        workoutPlanRepository.save(plan);

        WorkoutLog saved = workoutLogRepository.save(log);
        return toResponse(saved);
    }

    public List<WorkoutLogResponse> getLogsForPlan(Integer workoutPlanId, String currentUserEmail) {
        workoutPlanRepository.findByIdAndCreatedBy(workoutPlanId, currentUserEmail)
                .orElseThrow(() -> new EntityNotFoundException("Workout plan not found with id: " + workoutPlanId));

        return workoutLogRepository
                .findByWorkoutPlanIdAndCreatedBy(workoutPlanId, currentUserEmail)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public Page<WorkoutLogResponse> getAllLogs(Pageable pageable, String currentUserEmail) {
        return workoutLogRepository
                .findByCreatedBy(currentUserEmail, pageable)
                .map(this::toResponse);
    }

    // --- helpers ---

    private List<LogEntry> buildLogEntries(List<LogEntryRequest> requests, WorkoutLog log) {
        return requests.stream().map(req -> {
            Exercise exercise = exerciseRepository.findById(req.getExerciseId())
                    .orElseThrow(() -> new EntityNotFoundException("Exercise not found with id: " + req.getExerciseId()));
            return LogEntry.builder()
                    .workoutLog(log)
                    .exercise(exercise)
                    .setsDone(req.getSetsDone())
                    .repsDone(req.getRepsDone())
                    .weightKg(req.getWeightKg())
                    .notes(req.getNotes())
                    .build();
        }).toList();
    }

    private LogEntryResponse toEntryResponse(LogEntry entry) {
        return LogEntryResponse.builder()
                .id(entry.getId())
                .exerciseId(entry.getExercise().getId())
                .exerciseName(entry.getExercise().getName())
                .muscleGroup(entry.getExercise().getMuscleGroup())
                .setsDone(entry.getSetsDone())
                .repsDone(entry.getRepsDone())
                .weightKg(entry.getWeightKg())
                .notes(entry.getNotes())
                .build();
    }

    private WorkoutLogResponse toResponse(WorkoutLog log) {
        return WorkoutLogResponse.builder()
                .id(log.getId())
                .workoutPlanId(log.getWorkoutPlan().getId())
                .workoutPlanName(log.getWorkoutPlan().getName())
                .completedAt(log.getCompletedAt())
                .notes(log.getNotes())
                .createdAt(log.getCreatedAt())
                .entries(log.getLogEntries().stream()
                        .map(this::toEntryResponse)
                        .toList())
                .build();
    }
}