package com.ems.service;

import com.ems.dto.AnalyticsDashboardDTO;
import java.util.List;
import com.ems.dto.DepartmentAnalyticsDTO;
import com.ems.dto.LeaveAnalyticsDTO;
import com.ems.dto.PayrollAnalyticsDTO;
import com.ems.dto.AttendanceAnalyticsDTO;

public interface AnalyticsService {

    AnalyticsDashboardDTO getDashboardAnalytics();
    List<DepartmentAnalyticsDTO> getDepartmentAnalytics();
    List<LeaveAnalyticsDTO> getLeaveAnalytics();

    List<PayrollAnalyticsDTO> getPayrollAnalytics();

    List<AttendanceAnalyticsDTO> getAttendanceAnalytics();

}