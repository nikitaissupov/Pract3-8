package org.example.test1.controller;

import org.example.test1.entity.Report;
import org.example.test1.entity.ReposrtStatus;
import org.example.test1.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReportController {
    @Autowired
    private ReportService reportService;

    @PostMapping("/create/report")
    public ResponseEntity<Long> createReport() {
        Long reportId = reportService.createReport();
        reportService.generateReport(reportId);
        return ResponseEntity.ok(reportId);
    }

    @GetMapping("/content/report/{id}")
    public ResponseEntity<String> getReport(@PathVariable Long id) {
        String content = reportService.getReportContent(id);
        Report report = reportService
                .getReportRepository()
                .findById(id)
                .orElse(null);
        if (report == null)
            return ResponseEntity.notFound().build();
        if (report.getStatus() == ReposrtStatus.CREATED)
            return ResponseEntity.ok("Report is building.");
        else if (report.getStatus() == ReposrtStatus.ERROR)
            return ResponseEntity.ok("Error Report building.");
        return ResponseEntity.ok(content);
    }
}
