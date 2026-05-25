package com.tracker.workout_tracker.report;

import com.tracker.workout_tracker.report.dto.ProgressReportResponse;
import com.tracker.workout_tracker.report.dto.SummaryReportResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/progress")
    public ResponseEntity<ProgressReportResponse> getProgressReport(
            @RequestParam Integer exerciseId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to,
            Authentication authentication
    ) {
        return ResponseEntity.ok(
                reportService.getProgressReport(exerciseId, from, to, authentication.getName())
        );
    }

    @GetMapping("/summary")
    public ResponseEntity<SummaryReportResponse> getSummaryReport(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to,
            Authentication authentication
    ) {
        return ResponseEntity.ok(
                reportService.getSummaryReport(from, to, authentication.getName())
        );
    }
}