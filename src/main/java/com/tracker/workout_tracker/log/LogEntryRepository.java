package com.tracker.workout_tracker.log;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface LogEntryRepository extends JpaRepository<LogEntry, Integer> {

    @Query("""
            SELECT le FROM LogEntry le
            JOIN le.workoutLog wl
            WHERE le.exercise.id = :exerciseId
            AND wl.createdBy = :createdBy
            AND wl.completedAt BETWEEN :from AND :to
            ORDER BY wl.completedAt ASC
            """)
    List<LogEntry> findEntriesByExerciseAndUserAndDateRange(
            @Param("exerciseId") Integer exerciseId,
            @Param("createdBy") String createdBy,
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to
    );
}