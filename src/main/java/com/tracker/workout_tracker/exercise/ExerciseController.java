package com.tracker.workout_tracker.exercise;

import com.tracker.workout_tracker.exercise.dto.ExerciseResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exercises")
@RequiredArgsConstructor
public class ExerciseController {

    private final ExerciseService exerciseService;

    @GetMapping
    public ResponseEntity<List<ExerciseResponse>> getAllExercises(
            @RequestParam(required = false) ExerciseCategory category,
            @RequestParam(required = false) MuscleGroup muscleGroup
    ) {
        return ResponseEntity.ok(exerciseService.getAllExercises(category, muscleGroup));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExerciseResponse> getExerciseById(@PathVariable Integer id) {
        return ResponseEntity.ok(exerciseService.getExerciseById(id));
    }
}