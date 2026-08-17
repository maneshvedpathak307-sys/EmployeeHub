package com.ems.controller;

import com.ems.dto.DashboardResponse;
import com.ems.repository.DepartmentRepository;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.LeaveRequestRepository;
import com.ems.repository.PayrollRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final PayrollRepository payrollRepository;

    @GetMapping("/admin")
    public DashboardResponse dashboard() {

        DashboardResponse response = new DashboardResponse();

        response.setTotalEmployees(
                employeeRepository.count()
        );

        response.setTotalDepartments(
                departmentRepository.count()
        );

        response.setPendingLeaves(
                leaveRequestRepository.count()
        );

        response.setTotalPayroll(
                payrollRepository.count()
        );

        return response;
    }
}