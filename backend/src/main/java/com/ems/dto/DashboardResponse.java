package com.ems.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardResponse {

    private long totalEmployees;
    private long activeEmployees;
    private long totalDepartments;
    private long totalDesignations;
    private long pendingLeaves;
    private long totalAttendance;
    private long totalPayroll;

}