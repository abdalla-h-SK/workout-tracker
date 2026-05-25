package com.tracker.workout_tracker.exercise;

import com.tracker.workout_tracker.exercise.dto.ExerciseResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;

    public List<ExerciseResponse> getAllExercises(ExerciseCategory category, MuscleGroup muscleGroup) {
        List<Exercise> exercises;

        if (category != null && muscleGroup != null) {
            exercises = exerciseRepository.findByCategoryAndMuscleGroup(category, muscleGroup);
        } else if (category != null) {
            exercises = exerciseRepository.findByCategory(category);
        } else if (muscleGroup != null) {
            exercises = exerciseRepository.findByMuscleGroup(muscleGroup);
        } else {
            exercises = exerciseRepository.findAll();
        }

        return exercises.stream()
                .map(this::toResponse)
                .toList();
    }

    public ExerciseResponse getExerciseById(Integer id) {
        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Exercise not found with id: " + id));
        return toResponse(exercise);
    }

    private ExerciseResponse toResponse(Exercise exercise) {
        return ExerciseResponse.builder()
                .id(exercise.getId())
                .name(exercise.getName())
                .description(exercise.getDescription())
                .category(exercise.getCategory())
                .muscleGroup(exercise.getMuscleGroup())
                .build();
    }
}