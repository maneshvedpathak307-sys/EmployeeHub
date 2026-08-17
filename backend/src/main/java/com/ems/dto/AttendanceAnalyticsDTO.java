package com.ems.dto;

public class AttendanceAnalyticsDTO {

    private Integer month;
    private Long attendanceCount;

    public AttendanceAnalyticsDTO(Integer month, Long attendanceCount) {
        this.month = month;
        this.attendanceCount = attendanceCount;
    }

    public Integer getMonth() {
        return month;
    }

    public Long getAttendanceCount() {
        return attendanceCount;
    }
}