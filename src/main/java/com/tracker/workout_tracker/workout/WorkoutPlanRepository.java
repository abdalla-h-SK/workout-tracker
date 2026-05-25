package com.tracker.workout_tracker.workout;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkoutPlanRepository extends JpaRepository<WorkoutPlan, Integer> {

    Page<WorkoutPlan> findByCreatedByAndStatus(String createdBy, WorkoutStatus status, Pageable pageable);

    Page<WorkoutPlan> findByCreatedBy(String createdBy, Pageable pageable);

    Optional<WorkoutPlan> findByIdAndCreatedBy(Integer id, String createdBy);
}