package com.tracker.workout_tracker.exercise;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExerciseRepository extends JpaRepository<Exercise, Integer> {

    List<Exercise> findByCategory(ExerciseCategory category);

    List<Exercise> findByMuscleGroup(MuscleGroup muscleGroup);

    List<Exercise> findByCategoryAndMuscleGroup(ExerciseCategory category, MuscleGroup muscleGroup);
}