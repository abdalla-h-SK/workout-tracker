package com.tracker.workout_tracker.data;

import com.tracker.workout_tracker.exercise.Exercise;
import com.tracker.workout_tracker.exercise.ExerciseCategory;
import com.tracker.workout_tracker.exercise.ExerciseRepository;
import com.tracker.workout_tracker.exercise.MuscleGroup;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ExerciseDataLoader implements ApplicationListener<ContextRefreshedEvent> {

    private final ExerciseRepository exerciseRepository;
    private boolean alreadyLoaded = false;

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        if (alreadyLoaded || exerciseRepository.count() > 0) return;

        exerciseRepository.saveAll(List.of(
                // Chest
                Exercise.builder().name("Bench Press").description("Compound chest movement using a barbell").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.CHEST).build(),
                Exercise.builder().name("Incline Dumbbell Press").description("Upper chest focused dumbbell press").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.CHEST).build(),
                Exercise.builder().name("Cable Fly").description("Isolation movement for chest using cables").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.CHEST).build(),
                Exercise.builder().name("Push Up").description("Bodyweight chest and tricep exercise").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.CHEST).build(),

                // Back
                Exercise.builder().name("Deadlift").description("Full body compound pull movement").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.BACK).build(),
                Exercise.builder().name("Pull Up").description("Bodyweight vertical pulling movement").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.BACK).build(),
                Exercise.builder().name("Barbell Row").description("Horizontal pulling movement for back thickness").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.BACK).build(),
                Exercise.builder().name("Lat Pulldown").description("Cable vertical pull targeting the lats").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.BACK).build(),

                // Legs
                Exercise.builder().name("Squat").description("Fundamental lower body compound movement").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.LEGS).build(),
                Exercise.builder().name("Romanian Deadlift").description("Hip hinge movement targeting hamstrings").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.LEGS).build(),
                Exercise.builder().name("Leg Press").description("Machine based quad dominant movement").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.LEGS).build(),
                Exercise.builder().name("Walking Lunge").description("Unilateral leg movement for strength and balance").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.LEGS).build(),

                // Shoulders
                Exercise.builder().name("Overhead Press").description("Compound vertical push for shoulder development").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.SHOULDERS).build(),
                Exercise.builder().name("Lateral Raise").description("Isolation movement for side deltoids").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.SHOULDERS).build(),
                Exercise.builder().name("Face Pull").description("Rear delt and rotator cuff exercise using cable").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.SHOULDERS).build(),

                // Arms
                Exercise.builder().name("Barbell Curl").description("Compound bicep curl using a barbell").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.ARMS).build(),
                Exercise.builder().name("Tricep Dip").description("Bodyweight tricep exercise using parallel bars").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.ARMS).build(),
                Exercise.builder().name("Hammer Curl").description("Neutral grip curl targeting brachialis").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.ARMS).build(),
                Exercise.builder().name("Skull Crusher").description("Isolation tricep movement with a barbell").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.ARMS).build(),

                // Core
                Exercise.builder().name("Plank").description("Isometric core stability exercise").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.CORE).build(),
                Exercise.builder().name("Cable Crunch").description("Weighted core flexion using cable machine").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.CORE).build(),
                Exercise.builder().name("Hanging Leg Raise").description("Bodyweight lower ab movement").category(ExerciseCategory.STRENGTH).muscleGroup(MuscleGroup.CORE).build(),

                // Cardio
                Exercise.builder().name("Treadmill Run").description("Steady state or interval cardio on treadmill").category(ExerciseCategory.CARDIO).muscleGroup(MuscleGroup.FULL_BODY).build(),
                Exercise.builder().name("Rowing Machine").description("Full body cardio with rowing motion").category(ExerciseCategory.CARDIO).muscleGroup(MuscleGroup.FULL_BODY).build(),
                Exercise.builder().name("Jump Rope").description("High intensity cardio skipping exercise").category(ExerciseCategory.CARDIO).muscleGroup(MuscleGroup.FULL_BODY).build(),
                Exercise.builder().name("Cycling").description("Low impact steady state cardio on bike").category(ExerciseCategory.CARDIO).muscleGroup(MuscleGroup.FULL_BODY).build(),

                // Flexibility
                Exercise.builder().name("Hip Flexor Stretch").description("Static stretch targeting hip flexors").category(ExerciseCategory.FLEXIBILITY).muscleGroup(MuscleGroup.FULL_BODY).build(),
                Exercise.builder().name("Hamstring Stretch").description("Static stretch for posterior chain flexibility").category(ExerciseCategory.FLEXIBILITY).muscleGroup(MuscleGroup.LEGS).build(),
                Exercise.builder().name("Thoracic Rotation").description("Mobility drill for upper back rotation").category(ExerciseCategory.FLEXIBILITY).muscleGroup(MuscleGroup.BACK).build()
        ));

        alreadyLoaded = true;
    }
}