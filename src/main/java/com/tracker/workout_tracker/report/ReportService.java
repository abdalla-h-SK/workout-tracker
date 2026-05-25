package com.tracker.workout_tracker.report;

import com.tracker.workout_tracker.exercise.Exercise;
import com.tracker.workout_tracker.exercise.ExerciseRepository;
import com.tracker.workout_tracker.log.LogEntry;
import com.tracker.workout_tracker.log.LogEntryRepository;
import com.tracker.workout_tracker.log.WorkoutLog;
import com.tracker.workout_tracker.log.WorkoutLogRepository;
import com.tracker.workout_tracker.report.dto.ProgressEntryResponse;
import com.tracker.workout_tracker.report.dto.ProgressReportResponse;
import com.tracker.workout_tracker.report.dto.SummaryReportResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final WorkoutLogRepository workoutLogRepository;
    private final LogEntryRepository logEntryRepository;
    private final ExerciseRepository exerciseRepository;

    public ProgressReportResponse getProgressReport(
            Integer exerciseId,
            LocalDateTime from,
            LocalDateTime to,
            String currentUserEmail
    ) {
        Exercise exercise = exerciseRepository.findById(exerciseId)
                .orElseThrow(() -> new EntityNotFoundException("Exercise not found with id: " + exerciseId));

        List<LogEntry> entries = logEntryRepository.findEntriesByExerciseAndUserAndDateRange(
                exerciseId, currentUserEmail, from, to
        );

        // group entries by date and compute max weight + total volume per day
        List<ProgressEntryResponse> progressEntries = entries.stream()
                .collect(Collectors.groupingBy(
                        e -> e.getWorkoutLog().getCompletedAt().toLocalDate()
                ))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(entry -> {
                    List<LogEntry> dayEntries = entry.getValue();

                    Double maxWeight = dayEntries.stream()
                            .map(LogEntry::getWeightKg)
                            .filter(Objects::nonNull)
                            .mapToDouble(Double::doubleValue)
                            .max()
                            .orElse(0.0);

                    Integer totalVolume = dayEntries.stream()
                            .mapToInt(e -> {
                                double weight = e.getWeightKg() != null ? e.getWeightKg() : 0.0;
                                return (int) (e.getSetsDone() * e.getRepsDone() * weight);
                            })
                            .sum();

                    return ProgressEntryResponse.builder()
                            .date(entry.getKey())
                            .maxWeightKg(maxWeight)
                            .totalVolume(totalVolume)
                            .build();
                })
                .toList();

        return ProgressReportResponse.builder()
                .exerciseId(exerciseId)
                .exerciseName(exercise.getName())
                .entries(progressEntries)
                .build();
    }

    public SummaryReportResponse getSummaryReport(
            LocalDateTime from,
            LocalDateTime to,
            String currentUserEmail
    ) {
        List<WorkoutLog> logs = workoutLogRepository.findByCreatedByAndCompletedAtBetween(
                currentUserEmail, from, to
        );

        int totalWorkouts = logs.size();

        double totalVolumeKg = logs.stream()
                .flatMap(log -> log.getLogEntries().stream())
                .mapToDouble(entry -> {
                    double weight = entry.getWeightKg() != null ? entry.getWeightKg() : 0.0;
                    return entry.getSetsDone() * entry.getRepsDone() * weight;
                })
                .sum();

        // find most frequent exercise across all log entries
        String mostFrequentExercise = logs.stream()
                .flatMap(log -> log.getLogEntries().stream())
                .collect(Collectors.groupingBy(
                        e -> e.getExercise().getName(),
                        Collectors.counting()
                ))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("N/A");

        int currentStreak = calculateStreak(logs);

        return SummaryReportResponse.builder()
                .totalWorkouts(totalWorkouts)
                .totalVolumeKg(totalVolumeKg)
                .mostFrequentExercise(mostFrequentExercise)
                .currentStreak(currentStreak)
                .build();
    }

    // --- helpers ---

    private int calculateStreak(List<WorkoutLog> logs) {
        if (logs.isEmpty()) return 0;

        // get distinct workout dates sorted descending
        List<LocalDate> workoutDates = logs.stream()
                .map(log -> log.getCompletedAt().toLocalDate())
                .distinct()
                .sorted(Comparator.reverseOrder())
                .toList();

        LocalDate today = LocalDate.now();
        int streak = 0;

        for (int i = 0; i < workoutDates.size(); i++) {
            LocalDate expected = today.minusDays(i);
            if (workoutDates.get(i).equals(expected)) {
                streak++;
            } else {
                break;
            }
        }

        return streak;
    }
}
