package com.ems.controller;

import com.ems.dto.AnalyticsDashboardDTO;
import com.ems.dto.AttendanceAnalyticsDTO;
import com.ems.dto.DepartmentAnalyticsDTO;
import com.ems.dto.LeaveAnalyticsDTO;
import com.ems.dto.PayrollAnalyticsDTO;
import com.ems.service.AnalyticsService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/analytics")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping("/dashboard")
    public ResponseEntity<AnalyticsDashboardDTO> getDashboardAnalytics() {

        return ResponseEntity.ok(
                analyticsService.getDashboardAnalytics());

    }
    
    @GetMapping("/department")
    public ResponseEntity<List<DepartmentAnalyticsDTO>> getDepartmentAnalytics() {

        return ResponseEntity.ok(
                analyticsService.getDepartmentAnalytics());

    }
    
    @GetMapping("/leave")
    public ResponseEntity<List<LeaveAnalyticsDTO>> getLeaveAnalytics() {

        return ResponseEntity.ok(
                analyticsService.getLeaveAnalytics());

    }
    
    @GetMapping("/payroll")
    public ResponseEntity<List<PayrollAnalyticsDTO>> getPayrollAnalytics() {

        return ResponseEntity.ok(
                analyticsService.getPayrollAnalytics());

    }
    
    @GetMapping("/attendance")
    public ResponseEntity<List<AttendanceAnalyticsDTO>> getAttendanceAnalytics() {

        return ResponseEntity.ok(
                analyticsService.getAttendanceAnalytics());

    }
}