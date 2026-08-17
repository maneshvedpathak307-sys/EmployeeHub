package com.ems.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportSummaryDTO {

    private long totalEmployees;
    private long totalDepartments;
    private long totalDesignations;
    private long totalAttendance;
    private long totalLeaveRequests;
    private long totalPayrolls;
}