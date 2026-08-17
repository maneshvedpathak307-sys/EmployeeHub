package com.ems.service;

import com.ems.dto.DashboardResponse;
import com.ems.dto.EmployeeDashboardResponse;

public interface DashboardService {

    DashboardResponse getAdminDashboard();

    EmployeeDashboardResponse getEmployeeDashboard(Long employeeId);

}