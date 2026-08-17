package com.ems.controller;

import com.ems.dto.EmployeeDashboardDTO;
import com.ems.entity.Attendance;
import com.ems.entity.Employee;
import com.ems.entity.Payroll;
import com.ems.entity.User;

import com.ems.repository.AttendanceRepository;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.LeaveRequestRepository;
import com.ems.repository.NotificationRepository;
import com.ems.repository.PayrollRepository;
import com.ems.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Optional;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class EmployeeDashboardController {

    private final UserRepository userRepository;
    private final EmployeeRepository employeeRepository;
    private final AttendanceRepository attendanceRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final PayrollRepository payrollRepository;
    private final NotificationRepository notificationRepository;


    // =====================================================
    // EMPLOYEE DASHBOARD
    // =====================================================

    @GetMapping("/dashboard")
    public EmployeeDashboardDTO getDashboard(
            Authentication authentication) {


        // =================================================
        // GET LOGGED-IN USERNAME
        // =================================================

        String username =
                authentication.getName();


        // =================================================
        // FIND USER
        // =================================================

        User user =
                userRepository
                        .findByUsername(username)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User Not Found"
                                )
                        );


        // =================================================
        // FIND EMPLOYEE
        // =================================================

        Employee employee =
                employeeRepository
                        .findByUserId(user.getId())
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Employee Not Found"
                                )
                        );


        // =================================================
        // CREATE DASHBOARD DTO
        // =================================================

        EmployeeDashboardDTO dto =
                new EmployeeDashboardDTO();


        // =================================================
        // EMPLOYEE NAME
        // =================================================

        dto.setEmployeeName(
                employee.getFirstName()
                        + " "
                        + employee.getLastName()
        );


        // =================================================
        // TODAY'S ATTENDANCE
        // =================================================

        Optional<Attendance> attendance =
                attendanceRepository
                        .findByEmployeeIdAndAttendanceDate(
                                employee.getId(),
                                LocalDate.now()
                        );


        dto.setAttendanceStatus(
                attendance
                        .map(Attendance::getStatus)
                        .orElse("Absent")
        );


        // =================================================
        // LEAVE BALANCE
        // =================================================

        dto.setLeaveBalance(
                (int) leaveRequestRepository
                        .countByEmployeeId(
                                employee.getId()
                        )
        );


        // =================================================
        // LATEST SALARY
        // =================================================

        Optional<Payroll> payroll =
                payrollRepository
                        .findTopByEmployeeIdOrderByIdDesc(
                                employee.getId()
                        );


        dto.setLatestSalary(
                payroll
                        .map(Payroll::getNetSalary)
                        .orElse(0.0)
        );


        // =================================================
        // UNREAD NOTIFICATIONS
        // =================================================

        dto.setUnreadNotifications(
                notificationRepository
                        .countUnreadNotifications(
                                employee.getId()
                        )
        );


        return dto;
    }
}