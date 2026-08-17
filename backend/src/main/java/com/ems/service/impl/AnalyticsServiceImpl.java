package com.ems.service.impl;

import com.ems.dto.AnalyticsDashboardDTO;
import com.ems.dto.DepartmentAnalyticsDTO;
import com.ems.dto.LeaveAnalyticsDTO;
import com.ems.dto.PayrollAnalyticsDTO;
import com.ems.repository.AttendanceRepository;
import com.ems.repository.DepartmentRepository;
import com.ems.repository.DesignationRepository;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.LeaveRequestRepository;
import com.ems.repository.PayrollRepository;
import com.ems.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import com.ems.dto.AttendanceAnalyticsDTO;

import java.util.List;

import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AnalyticsServiceImpl implements AnalyticsService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final DesignationRepository designationRepository;
    private final AttendanceRepository attendanceRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final PayrollRepository payrollRepository;

    @Override
    public AnalyticsDashboardDTO getDashboardAnalytics() {

        AnalyticsDashboardDTO dto = new AnalyticsDashboardDTO();

        dto.setTotalEmployees(employeeRepository.count());
        dto.setTotalDepartments(departmentRepository.count());
        dto.setTotalDesignations(designationRepository.count());
        dto.setTotalAttendance(attendanceRepository.count());
        dto.setTotalLeaves(leaveRequestRepository.count());
        dto.setTotalPayrolls(payrollRepository.count());

        return dto;
    }
    
    @Override
    public List<DepartmentAnalyticsDTO> getDepartmentAnalytics() {

        return employeeRepository.getDepartmentAnalytics();

    }
    
    @Override
    public List<LeaveAnalyticsDTO> getLeaveAnalytics() {

        return leaveRequestRepository.getLeaveAnalytics();

    }
    
    @Override
    public List<PayrollAnalyticsDTO> getPayrollAnalytics() {

        return payrollRepository.getPayrollAnalytics();

    }
    

    @Override
    public List<AttendanceAnalyticsDTO> getAttendanceAnalytics() {

        return attendanceRepository.getAttendanceAnalytics();

    }
}