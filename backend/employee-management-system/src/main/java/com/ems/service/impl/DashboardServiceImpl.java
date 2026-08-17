package com.ems.service.impl;

import com.ems.dto.DashboardResponse;
import com.ems.dto.EmployeeDashboardResponse;
import com.ems.entity.Employee;
import com.ems.entity.Payroll;
import com.ems.repository.*;
import com.ems.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final DesignationRepository designationRepository;
    private final LeaveRequestRepository leaveRepository;
    private final AttendanceRepository attendanceRepository;
    private final PayrollRepository payrollRepository;

    @Override
    public DashboardResponse getAdminDashboard() {

        DashboardResponse response = new DashboardResponse();

        response.setTotalEmployees(employeeRepository.count());

        response.setActiveEmployees(
                employeeRepository.countByStatus("ACTIVE"));

        response.setTotalDepartments(
                departmentRepository.count());

        response.setTotalDesignations(
                designationRepository.count());

        response.setPendingLeaves(
                leaveRepository.countByStatus("PENDING"));

        response.setTotalAttendance(
                attendanceRepository.count());

        response.setTotalPayroll(
                payrollRepository.count());

        return response;
    }

    @Override
    public EmployeeDashboardResponse getEmployeeDashboard(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Payroll payroll = payrollRepository
                .findTopByEmployeeIdOrderByIdDesc(employeeId).orElse(null);

        return new EmployeeDashboardResponse(
                employee,
                attendanceRepository.countByEmployeeId(employeeId),
                leaveRepository.countByEmployeeId(employeeId),
                payroll
        );
    }
}