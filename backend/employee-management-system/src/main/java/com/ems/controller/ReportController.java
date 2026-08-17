package com.ems.controller;

import com.ems.dto.ReportSummaryDTO;
import com.ems.service.ReportService;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/reports")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/summary")
    public ResponseEntity<ReportSummaryDTO> getSummaryReport() {

        return ResponseEntity.ok(reportService.getSummaryReport());

    }
    
    @GetMapping("/summary/pdf")
    public void downloadSummaryPdf(HttpServletResponse response) {

        reportService.generateSummaryPdf(response);

    }
}