package com.tracker.workout_tracker.log;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface WorkoutLogRepository extends JpaRepository<WorkoutLog, Integer> {

    List<WorkoutLog> findByWorkoutPlanIdAndCreatedBy(Integer workoutPlanId, String createdBy);

    Page<WorkoutLog> findByCreatedBy(String createdBy, Pageable pageable);

    List<WorkoutLog> findByCreatedByAndCompletedAtBetween(
            String createdBy,
            LocalDateTime from,
            LocalDateTime to
    );

    Optional<WorkoutLog> findByIdAndCreatedBy(Integer id, String createdBy);
}