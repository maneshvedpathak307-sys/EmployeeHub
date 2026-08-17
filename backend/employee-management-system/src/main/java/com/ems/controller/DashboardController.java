package com.ems.controller;

import com.ems.dto.EmployeeDashboardResponse;
import com.ems.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<EmployeeDashboardResponse> employeeDashboard(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                dashboardService.getEmployeeDashboard(employeeId));
    }
}