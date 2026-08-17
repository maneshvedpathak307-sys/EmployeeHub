package com.ems.service;

import com.ems.entity.Attendance;

import java.util.List;

public interface AttendanceService {

    Attendance checkIn(Long employeeId);

    Attendance checkOut(Long employeeId);

    Attendance getTodayAttendance(Long employeeId);

    List<Attendance> getAttendanceHistory(Long employeeId);

    List<Attendance> getAllAttendance();
}