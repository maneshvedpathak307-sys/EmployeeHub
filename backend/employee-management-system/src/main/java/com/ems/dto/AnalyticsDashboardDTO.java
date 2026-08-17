package com.ems.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AnalyticsDashboardDTO {

    private long totalEmployees;
    private long totalDepartments;
    private long totalDesignations;
    private long totalAttendance;
    private long totalLeaves;
    private long totalPayrolls;

}