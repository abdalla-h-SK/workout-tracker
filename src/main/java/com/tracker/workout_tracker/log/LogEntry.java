package com.tracker.workout_tracker.log;

import com.tracker.workout_tracker.exercise.Exercise;
import lombok.*;
import jakarta.persistence.*;

@Getter @Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "log_entry")
public class LogEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workout_log_id", nullable = false)
    private WorkoutLog workoutLog;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exercise_id", nullable = false)
    private Exercise exercise;

    @Column(nullable = false)
    private Integer setsDone;

    @Column(nullable = false)
    private Integer repsDone;

    private Double weightKg;

    @Column(columnDefinition = "TEXT")
    private String notes;
}